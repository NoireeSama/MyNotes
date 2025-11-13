package com.example.mynotes

import java.io.Serializable

data class Note(
    val id: Int,
    val title: String,
    val priority: Int
): Serializable