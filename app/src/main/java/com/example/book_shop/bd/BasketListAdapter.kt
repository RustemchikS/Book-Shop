package com.example.book_shop.bd

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.book_shop.R
import com.example.book_shop.bd.BookAdapter.BookViewHolder
import com.example.book_shop.bd.BookAdapter.Listener
import com.example.book_shop.databinding.BasketListItem1Binding
import com.example.book_shop.databinding.BasketListItemBinding
import com.example.book_shop.databinding.BookListItemBinding
import com.example.book_shop.entities.Basket
import com.example.book_shop.entities.Book
import com.example.book_shop.entities.Favourites

class BasketListAdapter(private val listener: Listener): ListAdapter<Basket, BasketListAdapter.BasketViewHolder>(ItemComparator()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BasketViewHolder {
        return BasketViewHolder.create(parent)
    }

    override fun onBindViewHolder(
        holder: BasketViewHolder,
        position: Int
    ) {
        holder.setData(getItem(position), listener)
    }

    class BasketViewHolder(val view: View) : RecyclerView.ViewHolder(view) {

        private val binding = BasketListItem1Binding.bind(view)

        fun setData(basket: Basket, listener: Listener) = with(binding){when(basket.image){
            "prostoKuhna"->
                imgBasket.setImageResource(R.drawable.prosto_kuhna)
            "amanda"->
                imgBasket.setImageResource(R.drawable.amanda)
            "verhum"->
                imgBasket.setImageResource(R.drawable.verhum)
            "vselenaya"->
                imgBasket.setImageResource(R.drawable.vselenaya)
            "zhilbil"->
                imgBasket.setImageResource(R.drawable.zhilbil)
        }


            tvNameBasket.text = basket.name
            tvAuthorBasket.text = basket.author
            tvPriceBasket.text = basket.price.toString() + " ₽"
            btnDel.setOnClickListener {
                listener.deleteBasket(basket.id!!)
            }

        }
        companion object{
            fun create(parent: ViewGroup): BasketViewHolder{
                return BasketViewHolder(
                    LayoutInflater.from(parent.context).
                    inflate(R.layout.basket_list_item1, parent, false))
            }
        }

    }
    interface Listener{
        fun deleteBasket(id: Int)
    }
    class ItemComparator : DiffUtil.ItemCallback<Basket>(){
        override fun areItemsTheSame(
            oldItem: Basket,
            newItem: Basket
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: Basket,
            newItem: Basket
        ): Boolean {
            return oldItem.id == newItem.id
        }


    }
}
