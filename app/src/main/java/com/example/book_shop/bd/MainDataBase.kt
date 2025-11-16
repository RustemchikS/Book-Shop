package com.example.book_shop.bd

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.book_shop.entities.Basket
import com.example.book_shop.entities.Book
import com.example.book_shop.entities.Favourites

@Database(entities = [Book::class, Basket::class, Favourites::class], version = 1)
abstract class MainDataBase: RoomDatabase() {
    abstract fun getDao(): Dao
    companion object{
        private var INSTANCE: MainDataBase? = null
        fun getDataBase(context: Context): MainDataBase{
            if (INSTANCE == null){
                INSTANCE = Room.databaseBuilder(
                    context,
                    MainDataBase::class.java,
                    "shopping_book.db")
                    .build()
            }
            return INSTANCE as MainDataBase
        }
    }
}