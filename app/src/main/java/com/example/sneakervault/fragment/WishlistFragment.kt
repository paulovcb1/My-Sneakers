package com.example.sneakervault.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.sneakervault.R
import com.example.sneakervault.adapter.SneakerAdapter
import com.example.sneakervault.model.Sneaker

class WishlistFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_wishlist, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val wishlist = listOf(
            Sneaker(7,  "Yeezy 350 V2",      "Adidas",      2499.90, "42", naWishlist = true),
            Sneaker(8,  "Jordan 1 Retro High","Nike",        1899.90, "41", naWishlist = true),
            Sneaker(9,  "990v5",              "New Balance", 1299.90, "43", naWishlist = true),
            Sneaker(10, "Suede Classic",      "Puma",         449.90, "40", naWishlist = true),
            Sneaker(11, "Forum Low",          "Adidas",       599.90, "42", naWishlist = true)
        )

        view.findViewById<TextView>(R.id.tv_contagem).text = "${wishlist.size} tênis na lista"
        view.findViewById<TextView>(R.id.tv_badge).text = "${wishlist.size}"

        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_wishlist)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = SneakerAdapter(wishlist)
    }
}
