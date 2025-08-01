package com.unit_testing.model

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity
data class Product(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val category: String = "",
)
