package com.example.panarinkk_02_03

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment

class ContactDetailFragment : Fragment() {

    private lateinit var ivAvatar: ImageView
    private lateinit var tvName: TextView
    private lateinit var tvRole: TextView
    private lateinit var tvPhone: TextView
    private lateinit var tvMessage: TextView
    private lateinit var tvUnread: TextView
    private lateinit var tvVehicle: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_contact_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<ImageButton>(R.id.btnDetailBack)
        val btnBackToChats = view.findViewById<AppCompatButton>(R.id.btnBackToChats)

        ivAvatar = view.findViewById(R.id.ivDetailAvatar)
        tvName = view.findViewById(R.id.tvDetailName)
        tvRole = view.findViewById(R.id.tvDetailRole)
        tvPhone = view.findViewById(R.id.tvDetailPhone)
        tvMessage = view.findViewById(R.id.tvDetailMessage)
        tvUnread = view.findViewById(R.id.tvDetailUnread)
        tvVehicle = view.findViewById(R.id.tvDetailVehicle)

        btnBack.setOnClickListener {
            returnToChats()
        }

        btnBackToChats.setOnClickListener {
            returnToChats()
        }
    }

    fun displayContact(contact: Contact) {
        ivAvatar.setImageResource(contact.avatarRes)
        tvName.text = contact.name
        tvRole.text = contact.role
        tvPhone.text = contact.phone
        tvMessage.text = contact.message
        tvUnread.text = contact.unreadCount.toString()
        tvVehicle.text = contact.vehicle
    }

    private fun returnToChats() {
        val mainActivity = activity as? MainActivity
        if (mainActivity != null) {
            mainActivity.showChats()
        }
    }
}
