package com.jerrystore

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(private val products: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProduct: ImageView = itemView.findViewById(R.id.product_image)
        val txtTitle: TextView = itemView.findViewById(R.id.title)
        val txtDescription: TextView = itemView.findViewById(R.id.description)
        val txtPrice: TextView = itemView.findViewById(R.id.price_text)
        val txtDiscount: TextView = itemView.findViewById(R.id.discount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.txtTitle.text = product.title
        holder.txtDescription.text = product.description
        holder.imgProduct.setImageResource(product.image)

        if (product.discount > 0) {
            val discounted = product.price - product.discount
            holder.txtDiscount.apply {
                text = " ${product.price} "
                paintFlags = paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                visibility = View.VISIBLE
            }
            holder.txtPrice.text = "$discounted"
        } else {
            holder.txtDiscount.visibility = View.GONE
            holder.txtPrice.text = "${product.price} "
        }
    }


    override fun getItemCount() = products.size
}
