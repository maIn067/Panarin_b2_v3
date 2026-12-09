package com.example.panarinkk_02_03

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ListView
import androidx.fragment.app.Fragment

class ChatsFragment : Fragment() {

    private val allContacts = listOf(
        Contact(
            id = 1,
            name = "John Joshua",
            message = "Thanks for your service",
            unreadCount = 1,
            avatarRes = R.drawable.avatar_1,
            phone = "+234 801 234 5671",
            role = "Delivery Driver",
            vehicle = "Toyota Corolla - ABC 412"
        ),
        Contact(
            id = 2,
            name = "Chinonso James",
            message = "Alright, I wll be waiting",
            unreadCount = 0,
            avatarRes = R.drawable.avatar_2,
            phone = "+234 802 345 6782",
            role = "Courier Driver",
            vehicle = "Honda Civic - KJA 890"
        ),
        Contact(
            id = 3,
            name = "Raph Ron",
            message = "Thanks for your service",
            unreadCount = 5,
            avatarRes = R.drawable.avatar_3,
            phone = "+234 803 456 7893",
            role = "Express Driver",
            vehicle = "Hyundai Elantra - LND 204"
        ),
        Contact(
            id = 4,
            name = "Joy Ezekiel",
            message = "Thanks for your service",
            unreadCount = 0,
            avatarRes = R.drawable.avatar_4,
            phone = "+234 804 567 8904",
            role = "Senior Driver",
            vehicle = "Kia Rio - FST 715"
        ),
        Contact(
            id = 5,
            name = "Joy Ezekiel",
            message = "Thanks for your service",
            unreadCount = 1,
            avatarRes = R.drawable.avatar_5,
            phone = "+234 805 678 9015",
            role = "City Driver",
            vehicle = "Nissan Almera - APP 331"
        )
    )

    private val filteredContacts = mutableListOf<Contact>()
    private lateinit var adapter: ContactAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_chats, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<ImageButton>(R.id.btnChatsBack)
        val etSearch = view.findViewById<EditText>(R.id.etSearch)
        val lvContacts = view.findViewById<ListView>(R.id.lvContacts)

        filteredContacts.clear()
        filteredContacts.addAll(allContacts)

        adapter = ContactAdapter(requireContext(), filteredContacts)
        lvContacts.adapter = adapter

        btnBack.setOnClickListener {
            etSearch.text.clear()
            val mainActivity = activity as? MainActivity
            if (mainActivity != null) {
                mainActivity.showLogin()
            }
        }

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterContacts(s?.toString() ?: "")
            }

            override fun afterTextChanged(s: Editable?) {
            }
        })

        lvContacts.setOnItemClickListener { _, _, position, _ ->
            val selected = filteredContacts[position]
            val mainActivity = activity as? MainActivity
            if (mainActivity != null) {
                mainActivity.showContactDetail(selected)
            }
        }
    }

    private fun filterContacts(query: String) {
        val text = query.trim().lowercase()
        filteredContacts.clear()
        if (text.isEmpty()) {
            filteredContacts.addAll(allContacts)
        } else {
            for (item in allContacts) {
                if (item.name.lowercase().contains(text) || item.message.lowercase().contains(text)) {
                    filteredContacts.add(item)
                }
            }
        }
        adapter.notifyDataSetChanged()
    }
}
