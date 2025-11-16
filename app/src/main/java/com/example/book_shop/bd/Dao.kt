package com.example.book_shop.bd

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.book_shop.entities.Basket
import com.example.book_shop.entities.Book
import com.example.book_shop.entities.Favourites
import kotlinx.coroutines.flow.Flow

@Dao
interface Dao {
    @Query("Select * From book")
    fun getAllBooks(): Flow<List<Book>>

    @Query("Select * From book")
    fun getBookItems(): Flow<MutableList<Book>>

    @Query("Select * From book")
    suspend fun getAllBooksItems(): List<Book>

    @Query("Select * From basket")
    fun getAllBasket(): Flow<List<Basket>>

    @Query("Select * From favourites")
    fun getAllFavourites(): Flow<List<Favourites>>

    @Query ("SELECT * FROM book WHERE id LIKE :listId")
    suspend fun getBookItemId(listId: Int): List<Book>

    @Query("SELECT * FROM book WHERE id = :id")
    suspend fun isRowIsBook(id : Int): List<Book>

    @Query("SELECT * FROM basket WHERE book_id = :bookId")
    suspend fun isRowIsBasket(bookId : Int): List<Basket>

    @Query("SELECT * FROM favourites WHERE book_id = :bookId")
    suspend fun isRowIsFavourite(bookId : Int): List<Favourites>

    @Query ("DELETE FROM basket WHERE id LIKE :id")
    suspend fun deleteBasket(id: Int)

    @Query ("DELETE FROM favourites WHERE book_id LIKE :id")
    suspend fun deleteFavourite(id: Int)

    @Query ("DELETE FROM favourites")
    suspend fun clearFavourite()

    @Query ("DELETE FROM basket")
    suspend fun clearBasket()


    @Insert
    suspend fun insertBook(book: Book)

    @Insert
    suspend fun insertListBook(book: List<Book>)

    @Insert
    suspend fun insertBasket(basket: Basket)

    @Insert
    suspend fun insertFavorite(favourites: Favourites)

    @Update
    suspend fun updateBook(book: Book)


}