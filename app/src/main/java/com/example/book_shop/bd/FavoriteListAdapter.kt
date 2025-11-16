package com.example.book_shop.bd

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.book_shop.R
import com.example.book_shop.bd.BookAdapter.BookViewHolder
import com.example.book_shop.bd.BookAdapter.Listener
import com.example.book_shop.databinding.BookListItemBinding
import com.example.book_shop.databinding.FavoriteListItemBinding
import com.example.book_shop.entities.Basket
import com.example.book_shop.entities.Book
import com.example.book_shop.entities.Favourites

class FavoriteListAdapter(private val listener: Listener): ListAdapter<Favourites, FavoriteListAdapter.FavouriteViewHolder>(ItemComparator()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FavouriteViewHolder {
        return FavouriteViewHolder.create(parent)
    }

    override fun onBindViewHolder(
        holder: FavouriteViewHolder,
        position: Int
    ) {
        holder.setData(getItem(position), listener)
    }

    class FavouriteViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
        private val binding = FavoriteListItemBinding.bind(view)

        fun setData(favourite: Favourites, listener: Listener) = with(binding){
            when(favourite.image){
                "prostoKuhna"->
                    imgFavorite.setImageResource(R.drawable.prosto_kuhna)
                "amanda"->
                    imgFavorite.setImageResource(R.drawable.amanda)
                "verhum"->
                    imgFavorite.setImageResource(R.drawable.verhum)
                "vselenaya"->
                    imgFavorite.setImageResource(R.drawable.vselenaya)
                "zhilbil"->
                    imgFavorite.setImageResource(R.drawable.zhilbil)
            }
            tvNameFavorite.text = favourite.name
            tvAuthorFavorite.text = favourite.author
            tvPriceFavorite.text = favourite.price.toString() + " ₽"
            btnFavoriteYeas.setOnClickListener {
                listener.deleteFavourite(favourite, favourite.bookId)
            }

        }
        companion object{
            fun create(parent: ViewGroup): FavouriteViewHolder{
                return FavouriteViewHolder(
                    LayoutInflater.from(parent.context).
                    inflate(R.layout.favorite_list_item, parent, false))
            }
        }
    }

    interface Listener{
        fun deleteFavourite(favourite: Favourites, id: Int)

    }
    class ItemComparator : DiffUtil.ItemCallback<Favourites>(){
        override fun areItemsTheSame(
            oldItem: Favourites,
            newItem: Favourites
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: Favourites,
            newItem: Favourites
        ): Boolean {
            return oldItem.id == newItem.id
        }
    }
}




