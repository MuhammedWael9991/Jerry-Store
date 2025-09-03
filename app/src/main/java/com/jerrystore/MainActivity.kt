package com.jerrystore

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        val products: List<Product> = listOf(
            Product(
                title = "Sport Tom",
                price = 5,
                description = "He runs 1 meter... trips over his boot.\n",
                image = R.drawable.image,
                discount = 2
            ),
            Product(
                title = "Tom The Lover",
                price = 5,
                description = "He loves one-sidedly... and is beaten by the other side.",
                image = R.drawable.tom_the_lover,
                discount = 0
            ),
            Product(
                title = "Tom The Bomb",
                price = 5,
                description = "He blows himself up before Jerry can catch him.",
                image = R.drawable.tom_screm,
                discount = 0
            ),
            Product(
                title = "Spy Tom",
                price = 12,
                description = "Disguises itself as a table.\n",
                image = R.drawable.tom_cray,
                discount = 0
            ),
            Product(
                title = "Frozen Tom",
                price = 10,
                description = "He was chasing Jerry, he froze after the first look\n",
                image = R.drawable.tom_afraid,
                discount = 0
            ),
            Product(
                title = "Sleeping Tom",
                price = 10,
                description = "He doesn't chase anyone, he just snores in stereo.\n",
                image = R.drawable.tom_screm2,
                discount = 0
            ),
        )

        adapter = ProductAdapter(products)
        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.adapter = adapter

    }
}

data class Product(
    val image: Int,
    val title: String,
    val description: String,
    val price: Int,
    val discount: Int,
)