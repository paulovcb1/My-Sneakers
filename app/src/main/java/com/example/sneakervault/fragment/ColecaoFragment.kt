package com.example.sneakervault.fragment

import android.os.Bundle
import android.util.Log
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

class ColecaoFragment : Fragment() {

    companion object {
        private const val TAG = "ColecaoFragment"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate chamado")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "onCreateView chamado")
        return inflater.inflate(R.layout.fragment_colecao, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sneakers = listOf(
            Sneaker(1, "Air Force 1", "Nike", 699.90, "42"),
            Sneaker(2, "Ultraboost 22", "Adidas", 899.90, "41"),
            Sneaker(3, "574 Classic", "New Balance", 599.90, "43"),
            Sneaker(4, "Chuck Taylor", "Converse", 349.90, "40"),
            Sneaker(5, "Old Skool", "Vans", 419.90, "42"),
            Sneaker(6, "Classic Leather", "Reebok", 489.90, "41")
        )

        view.findViewById<TextView>(R.id.tv_contagem).text = "${sneakers.size} tênis"
        view.findViewById<TextView>(R.id.tv_badge).text = "${sneakers.size}"

        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_colecao)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = SneakerAdapter(sneakers)
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart chamado")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume chamado")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause chamado")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop chamado")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d(TAG, "onDestroyView chamado")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy chamado")
    }
}
