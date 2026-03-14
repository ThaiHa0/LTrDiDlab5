package com.example.woofapp.data

import com.example.woofapp.R

data class Dog(
    val imageResourceId: Int,
    val name: Int,
    val age: Int,
    val hobbies: Int
)

val dogs = listOf(
    Dog(R.drawable.koda, R.string.dog_name_1, 2, R.string.dog_hobby_1),
    Dog(R.drawable.lola, R.string.dog_name_2, 3, R.string.dog_hobby_2),
    Dog(R.drawable.frankie, R.string.dog_name_3, 4, R.string.dog_hobby_3),
    Dog(R.drawable.nox, R.string.dog_name_4, 5, R.string.dog_hobby_4),
    Dog(R.drawable.faye, R.string.dog_name_5, 1, R.string.dog_hobby_5),
    Dog(R.drawable.bella, R.string.dog_name_6, 4, R.string.dog_hobby_6),
    Dog(R.drawable.moana, R.string.dog_name_7, 6, R.string.dog_hobby_7),
    Dog(R.drawable.tzeitel, R.string.dog_name_8, 3, R.string.dog_hobby_8),
    Dog(R.drawable.leroy, R.string.dog_name_9, 2, R.string.dog_hobby_9)
)