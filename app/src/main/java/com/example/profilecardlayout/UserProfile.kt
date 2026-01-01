package com.example.profilecardlayout

import android.graphics.drawable.Drawable

data class UserProfile constructor
    (
    val id: Int,
    val name: String,
    val status: Boolean,
    val drawableID: Int
)
val userProfileList = arrayListOf<UserProfile>(
    UserProfile(id = 0, name = "Aisha", status = true, R.drawable.winnie),
    UserProfile(id = 1, name = "Abdul Rafi", status = true, R.drawable.snorlax),
    UserProfile(id = 2, name = "Watermelon", status = true, R.drawable.winnie),
    UserProfile(id = 3, name = "Dallu", status = true, R.drawable.snorlax),
    UserProfile(id = 4, name = "Pottalu", status = true, R.drawable.winnie),
    UserProfile(id = 5, name = "Abdul Rafi", status = true, R.drawable.snorlax),
    UserProfile(id = 6, name = "Aisha", status = true, R.drawable.winnie),
    UserProfile(id = 7, name = "Abdul Rafi", status = true, R.drawable.snorlax),
    UserProfile(id = 8, name = "Aisha", status = true, R.drawable.winnie),
    UserProfile(id = 9, name = "Abdul Rafi", status = true, R.drawable.snorlax)

)