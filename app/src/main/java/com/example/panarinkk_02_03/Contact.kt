package com.example.panarinkk_02_03

data class Contact(
    val id: Int,
    val name: String,
    val message: String,
    val unreadCount: Int,
    val avatarRes: Int,
    val phone: String,
    val role: String,
    val vehicle: String
)
