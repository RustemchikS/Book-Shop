package com.example.book_shop.bd

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class MainViewModelFactory(var application: Application): ViewModelProvider.Factory {



    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModelFactory::class.java)) {
            return MainViewModelFactory(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }


}