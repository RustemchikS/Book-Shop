package com.example.book_shop.bd

import android.app.Application
import android.util.Log
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.application
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.book_shop.entities.Basket
import com.example.book_shop.entities.Book
import com.example.book_shop.entities.Favourites
import kotlinx.coroutines.launch
import java.lang.IllegalArgumentException

class MainViewModel(application: Application) : AndroidViewModel(application){
    private val db:MainDataBase = MainDataBase.getDataBase(application)
    val dao = db.getDao()
    val allBooItems = MutableLiveData<List<Book>>()
    val allBooks: LiveData<List<Book>> = dao.getAllBooks().asLiveData()

    val allBasket: LiveData<List<Basket>> = dao.getAllBasket().asLiveData()

    fun getAllBookItems(): LiveData<MutableList<Book>> {
        return dao.getBookItems().asLiveData()
    }

    val allFavourites: LiveData<List<Favourites>> = dao.getAllFavourites().asLiveData()

    init {
        viewModelScope.launch {
            if(!isBookItemExists(1)){
                dao.insertBook(
                    Book(
                        null,
                        "prostoKuhna",
                        "ПроСТО кухня",
                        "Белькович Александр",
                        2100,
                        2001,
                        "Мелованная матовая",
                        "ХлебСоль",
                        "Перед вами девятое издание коллекции «Просто кухня» — новая книга, полная идей для завтраков, салатов и закусок, горячих блюд, паст, супов и десертов.",
                        0
                    )

                )
                dao.insertBook(
                    Book(
                        null,
                        "verhum",
                        "Верхум",
                        "Васильев Георгий",
                        722,
                        2025,
                        "Офсетная",
                        "ACT",
                        "«Верхум» — это книга, которая меняет привычный взгляд на общество. Георгий Васильев, человек с редким сочетанием научного склада ума и творческого видения, предлагает оригинальную интерпретацию социума как живой и мыслящей системы. Основываясь на данных науки, он увлекательно рассказывает о сложных вещах: от устройства человеческого мышления до влияния информационных технологий на повседневную жизнь. ",
                        0
                    )

                )
                dao.insertBook(
                    Book(
                        null,
                        "vselenaya",
                        "Вселенная нелюдей",
                        "Райбер Влад",
                        499,
                        2024,
                        "Твердый переплет",
                        "Эксмо",
                        " Книга перенесёт вас в небольшой городок, в котором самые пугающие истории внезапно оказываются реальностью. На каждой улице есть своя зловещая легенда. Недалеко от центра стоит старый ларёк, приманивающий людей ностальгическими товарами. ",
                        0
                    )

                )
                dao.insertBook(
                    Book(
                        null,
                        "amanda",
                        "Аманда Блэк",
                        "Гомес-Хурадо",
                        450,
                        2025,
                        "Офсетная",
                        "АСТ",
                        " В свой тринадцатый день рождения Аманда Блэк получает загадочное письмо. Оно меняет её жизнь навсегда: вместе с тётей Паулой девочка переезжает в хранящий древние тайны особняк семьи Блэк.",
                        0
                    )

                )
                dao.insertBook(
                    Book(
                        null,
                        "zhilbil",
                        "Жил-был мальчик",
                        "Датешидзе Аглая",
                        667,
                        2025,
                        "Офсетная",
                        "Бомбора",
                        " Эта книга задумана для того, чтобы дарить ее друзьям или передавать по цепочке. Однако не воспринимайте ее слишком серьезно. Она поможет вам выразить свои чувства, если вы злы, грустны, напуганы или обижены. Если вы расстались с кем-то или переживаете предательство. ",
                        0
                    )

                )
            }
        }
    }



    fun insertBook(book: Book) = viewModelScope.launch {
        dao.insertBook(book)
    }

    fun getBook(bookId : Int) = viewModelScope.launch {
        dao.getBookItemId(bookId)
    }


    fun insertBasket(basket: Basket) = viewModelScope.launch {
        if (!isBasketItemExists(bookId = basket.bookId)){
            dao.insertBasket(basket)
        }
        else{
            Toast.makeText(application, "Книга уже добавлена в корзину", Toast.LENGTH_LONG).show()
        }

    }

    fun insertFavourite(favourites: Favourites, book: Book) = viewModelScope.launch {
        if (!isFavouriteItemExists(bookId = favourites.bookId)){
            dao.insertFavorite(favourites)
            dao.updateBook(book.copy(isFavourite = 1))
            Toast.makeText(application,"Книга добавлена в избранное", Toast.LENGTH_SHORT).show()
            Log.d("booking", book.copy(isFavourite = 1).toString())
        }
        else{
            dao.deleteFavourite(favourites.bookId)
            dao.updateBook(book.copy(isFavourite = 0))
            Toast.makeText(application,"Книга удалена из избранного", Toast.LENGTH_SHORT).show()
            Log.d("booking", book.copy(isFavourite = 0).toString())
        }
    }


    fun deleteBasketItem(id: Int) = viewModelScope.launch {
        dao.deleteBasket(id)
    }

    fun deleteFavourite(id: Int) = viewModelScope.launch {
        dao.deleteFavourite(id)
    }

    fun clearFavourite() = viewModelScope.launch {
        dao.clearFavourite()
    }

    fun clearBasket(code: Int) = viewModelScope.launch {
        if (code == 101){
            dao.clearBasket()
            Toast.makeText(application,"Книги заказаны", Toast.LENGTH_SHORT).show()

        }else{
            dao.clearBasket()
            Toast.makeText(application,"Корзина очищена", Toast.LENGTH_SHORT).show()
        }
    }
    private suspend fun isBookItemExists(id: Int): Boolean{
        return dao.isRowIsBook(id).isNotEmpty()
    }

    private suspend fun isBasketItemExists(bookId: Int): Boolean{
        return dao.isRowIsBasket(bookId).isNotEmpty()
    }

    fun updateBook(book: Book) = viewModelScope.launch {
        dao.updateBook(book)
    }

    private suspend fun isFavouriteItemExists(bookId: Int): Boolean{
        return dao.isRowIsFavourite(bookId).isNotEmpty()
    }



}