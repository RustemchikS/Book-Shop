package com.example.book_shop.bd


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.book_shop.R
import com.example.book_shop.entities.Book

class BookListAdapter: RecyclerView.Adapter<BookListAdapter.BookListViewHolder> (){

    var bookList = listOf<Book>()
    set(value) {
        field = value
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BookListViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.book_list_item, parent, false)
        return BookListViewHolder(view)
    }

    override fun onBindViewHolder(
        viewHolder: BookListViewHolder,
        position: Int
    ) {
        val shopBook = bookList[position]
        viewHolder.imgBook.setImageResource(R.drawable.prosto_kuhna)
        viewHolder.tvName.text = shopBook.name
        viewHolder.tvAuthor.text = shopBook.author
        viewHolder.tvPrice.text = shopBook.price.toString()

        viewHolder.view.setOnLongClickListener {
            true
        }
    }

    override fun getItemCount(): Int {
        return bookList.size
    }

    class BookListViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        val imgBook = view.findViewById<ImageView>(R.id.imgBook)
        val tvName = view.findViewById<TextView>(R.id.tvName)
        val tvAuthor = view.findViewById<TextView>(R.id.tvAuthor)
        val tvPrice = view.findViewById<TextView>(R.id.tvPrice)
    }
}