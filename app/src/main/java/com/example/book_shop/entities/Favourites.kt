package com.example.book_shop.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "favourites")
data class Favourites(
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

    @ColumnInfo(name = "year_of_release")
    val yearOfRelease: Int,

    @ColumnInfo(name = "type_of_cover")
    val typeOfCover: String,

    @ColumnInfo(name = "publishing")
    val publishing: String,

    @ColumnInfo(name = "description")
    val description: String,

    @ColumnInfo(name = "is_favourite")
    val isFavourite: Int
): Serializable
