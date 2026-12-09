package com.example.panarinkk_02_03

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class ContactAdapter(
    context: Context,
    private val contacts: List<Contact>
) : ArrayAdapter<Contact>(context, 0, contacts) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_chat, parent, false)
        val contact = contacts[position]

        val ivAvatar = view.findViewById<ImageView>(R.id.ivAvatar)
        val tvName = view.findViewById<TextView>(R.id.tvContactName)
        val tvMessage = view.findViewById<TextView>(R.id.tvContactMessage)
        val tvUnread = view.findViewById<TextView>(R.id.tvUnreadBadge)

        ivAvatar.setImageResource(contact.avatarRes)
        tvName.text = contact.name
        tvMessage.text = contact.message

        if (contact.unreadCount > 0) {
            tvUnread.visibility = View.VISIBLE
            tvUnread.text = contact.unreadCount.toString()
        } else {
            tvUnread.visibility = View.GONE
        }

        return view
    }
}
