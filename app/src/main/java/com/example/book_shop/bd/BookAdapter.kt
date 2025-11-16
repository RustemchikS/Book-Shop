package com.example.book_shop.bd


import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.book_shop.R
import com.example.book_shop.databinding.BookListItemBinding
import com.example.book_shop.entities.Basket
import com.example.book_shop.entities.Book
import com.example.book_shop.entities.Favourites

class BookAdapter(private val listener: Listener): ListAdapter<Book, BookAdapter.BookViewHolder>(ItemComparator()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BookViewHolder {
        return BookViewHolder.create(parent)
    }

    override fun onBindViewHolder(
        holder: BookViewHolder,
        position: Int
    ) {
        holder.setData(getItem(position), listener)
    }

    class BookViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        private val binding = BookListItemBinding.bind(view)

        fun setData(book: Book, listener: Listener) = with(binding){
            when(book.image){
                "prostoKuhna"->
                    imgBook.setImageResource(R.drawable.prosto_kuhna)
                "amanda"->
                    imgBook.setImageResource(R.drawable.amanda)
                "verhum"->
                    imgBook.setImageResource(R.drawable.verhum)
                "vselenaya"->
                    imgBook.setImageResource(R.drawable.vselenaya)
                "zhilbil"->
                    imgBook.setImageResource(R.drawable.zhilbil)
            }
            tvName.text = book.name
            tvAuthor.text = book.author
            tvPrice.text = book.price.toString() + " ₽"


            Log.d("boooks", book.toString())
            itemView.setOnClickListener {
                listener.openBookActivity(book)
            }
            btnBasket.setOnClickListener {
                listener.addBasket(Basket(null, book.id!!, book.image, book.name, book.author, book.price))
            }
            btnFavorite.setOnClickListener {

                Log.d("favor", book.isFavourite.toString())

                listener.addFavourite(Favourites(null, book.id!!, book.image, book.name, book.author, book.price, book.yearOfRelease, book.typeOfCover, book.publishing, book.description, book.isFavourite), book)
            }



        }
        companion object{
            fun create(parent: ViewGroup): BookViewHolder{
                return BookViewHolder(
                    LayoutInflater.from(parent.context).
                    inflate(R.layout.book_list_item, parent, false))
            }
        }
    }

    interface Listener{
        fun openBookActivity(book: Book)

        fun addBasket(basket: Basket)

        fun addFavourite(favourites: Favourites, book: Book)

    }

}

class ItemComparator : DiffUtil.ItemCallback<Book>(){
    override fun areItemsTheSame(
        oldItem: Book,
        newItem: Book
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: Book,
        newItem: Book
    ): Boolean {
        return oldItem.id == newItem.id
    }
}