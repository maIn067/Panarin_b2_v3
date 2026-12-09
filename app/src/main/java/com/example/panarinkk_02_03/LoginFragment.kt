package com.example.panarinkk_02_03

import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment

class LoginFragment : Fragment() {

    private lateinit var etLogin: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: AppCompatButton
    private lateinit var btnTogglePassword: ImageButton
    private var isPasswordVisible = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etLogin = view.findViewById(R.id.etLogin)
        etPassword = view.findViewById(R.id.etPassword)
        btnLogin = view.findViewById(R.id.btnLogin)
        btnTogglePassword = view.findViewById(R.id.btnTogglePassword)

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateLoginButtonState()
            }

            override fun afterTextChanged(s: Editable?) {
            }
        }

        etLogin.addTextChangedListener(watcher)
        etPassword.addTextChangedListener(watcher)

        btnTogglePassword.setOnClickListener {
            togglePasswordVisibility()
        }

        btnLogin.setOnClickListener {
            handleLoginClick()
        }

        updateLoginButtonState()
    }

    fun clearFields() {
        etLogin.text.clear()
        etPassword.text.clear()
        updateLoginButtonState()
    }

    private fun updateLoginButtonState() {
        val hasInput = etLogin.text.toString().trim().isNotEmpty() &&
            etPassword.text.toString().trim().isNotEmpty()

        if (hasInput) {
            btnLogin.setBackgroundResource(R.drawable.bg_button_blue)
        } else {
            btnLogin.setBackgroundResource(R.drawable.bg_button_gray)
        }
    }

    private fun togglePasswordVisibility() {
        isPasswordVisible = !isPasswordVisible
        if (isPasswordVisible) {
            etPassword.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            btnTogglePassword.setImageResource(R.drawable.ic_eye_on)
        } else {
            etPassword.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            btnTogglePassword.setImageResource(R.drawable.ic_eye_off)
        }
        etPassword.setSelection(etPassword.text.length)
    }

    private fun handleLoginClick() {
        val login = etLogin.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (login.isEmpty() || password.isEmpty()) {
            showAlert("Введите логин и пароль")
            return
        }

        val prefs = requireContext().getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
        val savedLogin = prefs.getString("saved_login", null)
        val savedPassword = prefs.getString("saved_password", null)

        if (savedLogin == null || savedPassword == null) {
            prefs.edit()
                .putString("saved_login", login)
                .putString("saved_password", password)
                .apply()
            openChatsScreen()
        } else {
            if (login == savedLogin && password == savedPassword) {
                openChatsScreen()
            } else {
                showAlert("Неверный логин или пароль")
            }
        }
    }

    private fun openChatsScreen() {
        val mainActivity = activity as? MainActivity
        if (mainActivity != null) {
            mainActivity.showChats()
        }
    }

    private fun showAlert(message: String) {
        AlertDialog.Builder(requireContext())
            .setMessage(message)
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }
}
