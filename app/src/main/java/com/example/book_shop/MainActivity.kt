package com.example.book_shop

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.book_shop.bd.BookAdapter
import com.example.book_shop.bd.MainViewModel
import com.example.book_shop.entities.Basket
import com.example.book_shop.entities.Book
import com.example.book_shop.entities.Favourites

class MainActivity : AppCompatActivity(), BookAdapter.Listener {

    private lateinit var mainViewModel: MainViewModel

    private lateinit var adapter: BookAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        supportActionBar?.title = "Главная"
        mainViewModel = ViewModelProvider(this)[MainViewModel::class.java]
        setupRecyclerView()



    }

    private fun setupRecyclerView() {
        val rvBook = findViewById<RecyclerView>(R.id.rvBook)
        adapter = BookAdapter(this)
        rvBook.layoutManager = GridLayoutManager(this@MainActivity, 2, LinearLayoutManager.VERTICAL, false)
        rvBook.adapter = adapter
        mainViewModel.allBooks.observe(this){
            adapter.submitList(it)
            Log.d("allBooks", it.toString())
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.basket_item -> {
                startActivity(Intent(this, BasketActivity::class.java))
            }
            R.id.favorite_item -> {
                startActivity(Intent(this, FavoriteActivity::class.java))
            }
        }
        return super.onOptionsItemSelected(item)
    }

    override fun openBookActivity(book: Book) {
        startActivity(Intent(this, BookActivity::class.java).apply {
            putExtra("bookItem", book)
        })
    }

    override fun addBasket(basket: Basket) {
        mainViewModel.insertBasket(basket)
    }

    override fun addFavourite(favourites: Favourites, book: Book) {

        mainViewModel.insertFavourite(favourites, book)


    }

}