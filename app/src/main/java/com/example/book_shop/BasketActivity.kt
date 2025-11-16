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
import com.example.book_shop.bd.BasketListAdapter
import com.example.book_shop.bd.BookAdapter
import com.example.book_shop.bd.MainViewModel

class BasketActivity : AppCompatActivity(), BasketListAdapter.Listener {

    private lateinit var mainViewModel: MainViewModel

    private lateinit var adapter: BasketListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_basket)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnClear = findViewById<Button>(R.id.btnClearBasket)
        val btnZakaz = findViewById<Button>(R.id.btnZakaz)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Корзина"
        mainViewModel = ViewModelProvider(this)[MainViewModel::class.java]
        setupRecyclerView()
        mainViewModel.allBasket.observe(this){
            adapter.submitList(it)
            Log.d("allBooks", it.toString())
        }
        btnClear.setOnClickListener {
            mainViewModel.clearBasket(102)
        }

        btnZakaz.setOnClickListener {
            mainViewModel.clearBasket(101)
        }
    }

    private fun setupRecyclerView() {
        val rvBook = findViewById<RecyclerView>(R.id.rvBasket)
        adapter = BasketListAdapter(this)
        rvBook.layoutManager = LinearLayoutManager(this@BasketActivity)
        rvBook.adapter = adapter
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.basket_menu, menu)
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

    override fun deleteBasket(id: Int) {
        mainViewModel.deleteBasketItem(id)
    }
}