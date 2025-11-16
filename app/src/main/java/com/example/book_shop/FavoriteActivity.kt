package com.example.book_shop

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.book_shop.bd.BookAdapter
import com.example.book_shop.bd.FavoriteListAdapter
import com.example.book_shop.bd.MainViewModel
import com.example.book_shop.entities.Book
import com.example.book_shop.entities.Favourites

class FavoriteActivity : AppCompatActivity(), FavoriteListAdapter.Listener {
    private lateinit var mainViewModel: MainViewModel

    private lateinit var adapter: FavoriteListAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_favorite)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnClearFovourite = findViewById<Button>(R.id.btnClearFovourite)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Избранное"
        mainViewModel = ViewModelProvider(this)[MainViewModel::class.java]
        setupRecyclerView()
        mainViewModel.allFavourites.observe(this){
            adapter.submitList(it)
            Log.d("allBooks", it.toString())
        }
        btnClearFovourite.setOnClickListener {
            mainViewModel.clearFavourite()
        }

    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.favorite_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    private fun setupRecyclerView() {
        val rvFavorite = findViewById<RecyclerView>(R.id.rvFavorite)
        adapter = FavoriteListAdapter(this)
        rvFavorite.layoutManager = GridLayoutManager(this@FavoriteActivity, 2, LinearLayoutManager.VERTICAL, false)
        rvFavorite.adapter = adapter
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            android.R.id.home -> {
                finish()
            }

            R.id.basket_item -> {
                startActivity(Intent(this, BasketActivity::class.java))
            }

            R.id.favorite_item -> {
                startActivity(Intent(this, FavoriteActivity::class.java))
            }

        }
        return super.onOptionsItemSelected(item)
    }

    override fun deleteFavourite(favourites: Favourites, id: Int) {
       val book = Book(id, favourites.image, favourites.name, favourites.author, favourites.price, favourites.yearOfRelease, favourites.typeOfCover, favourites.publishing, favourites.description, 1)
        mainViewModel.insertFavourite(favourites, book = book)
    }
}