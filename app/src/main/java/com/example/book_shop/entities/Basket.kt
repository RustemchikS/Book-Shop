package com.example.book_shop.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "basket")
data class Basket(
    @PrimaryKey(autoGenerate = true)
    val id: Int?,

    @ColumnInfo(name = "book_id")
    val bookId: Int,

    @ColumnInfo(name = "image")
    val image: String,

    @ColumnInfo(name = "name")
    val name: String,

    @ColumnInfo(name = "author")
    val author: String,

    @ColumnInfo(name = "price")
    val price: Int,
): Serializable
