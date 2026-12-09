package com.example.panarinkk_02_03

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var loginContainer: View
    private lateinit var chatsContainer: View
    private lateinit var detailContainer: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        loginContainer = findViewById(R.id.loginContainer)
        chatsContainer = findViewById(R.id.chatsContainer)
        detailContainer = findViewById(R.id.detailContainer)

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (detailContainer.visibility == View.VISIBLE) {
                    showChats()
                } else if (chatsContainer.visibility == View.VISIBLE) {
                    showLogin()
                } else {
                    finish()
                }
            }
        })
    }

    fun showLogin() {
        loginContainer.visibility = View.VISIBLE
        chatsContainer.visibility = View.GONE
        detailContainer.visibility = View.GONE

        val loginFragment = supportFragmentManager.findFragmentById(R.id.loginContainer) as? LoginFragment
        if (loginFragment != null) {
            loginFragment.clearFields()
        }
    }

    fun showChats() {
        loginContainer.visibility = View.GONE
        chatsContainer.visibility = View.VISIBLE
        detailContainer.visibility = View.GONE
    }

    fun showContactDetail(contact: Contact) {
        val detailFragment = supportFragmentManager.findFragmentById(R.id.detailContainer) as? ContactDetailFragment
        if (detailFragment != null) {
            detailFragment.displayContact(contact)
        }

        loginContainer.visibility = View.GONE
        chatsContainer.visibility = View.GONE
        detailContainer.visibility = View.VISIBLE
    }
}
