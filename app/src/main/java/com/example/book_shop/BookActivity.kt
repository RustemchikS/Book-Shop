package com.example.book_shop

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.book_shop.bd.MainViewModel
import com.example.book_shop.databinding.ActivityBookBinding
import com.example.book_shop.entities.Book
import com.example.book_shop.entities.Basket
import com.example.book_shop.entities.Favourites

class BookActivity : AppCompatActivity() {
    private  lateinit var binding: ActivityBookBinding
    private lateinit var mainViewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val bookItem = intent.getSerializableExtra("bookItem") as Book
        supportActionBar?.title = bookItem.name
        mainViewModel = ViewModelProvider(this)[MainViewModel::class.java]
        binding.apply {
            when(bookItem.image){
                "prostoKuhna"->
                    tvImageBook.setImageResource(R.drawable.prosto_kuhna)
                "amanda"->
                    tvImageBook.setImageResource(R.drawable.amanda)
                "verhum"->
                    tvImageBook.setImageResource(R.drawable.verhum)
                "vselenaya"->
                    tvImageBook.setImageResource(R.drawable.vselenaya)
                "zhilbil"->
                    tvImageBook.setImageResource(R.drawable.zhilbil)
            }
            tvNameBook.text = bookItem.name
            tvAuthorBook.text = bookItem.author
            tvPriceBook.text = bookItem.price.toString()
            tvYearReleaseBook.text = bookItem.yearOfRelease.toString()
            tvTypeCover.text = bookItem.typeOfCover
            tvPublish.text = bookItem.publishing
            tvDesc.text = bookItem.description
            btnBookBasket.setOnClickListener {
                mainViewModel.insertBasket(Basket(null, bookItem.id!!, bookItem.image, bookItem.name, bookItem.author, bookItem.price))
            }
            btnBookFavourite.setOnClickListener {
                mainViewModel.insertFavourite(Favourites(null, bookItem.id!!, bookItem.image, bookItem.name, bookItem.author, bookItem.price, bookItem.yearOfRelease, bookItem.typeOfCover, bookItem.publishing, bookItem.description, bookItem.isFavourite), bookItem)
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return super.onCreateOptionsMenu(menu)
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
}
