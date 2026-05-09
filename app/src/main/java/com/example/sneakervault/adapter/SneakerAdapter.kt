package com.example.sneakervault.adapter

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.sneakervault.R
import com.example.sneakervault.model.Sneaker

class SneakerAdapter(private val lista: List<Sneaker>) :
    RecyclerView.Adapter<SneakerAdapter.SneakerViewHolder>() {

    class SneakerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val brandStrip: View = itemView.findViewById(R.id.brand_strip)
        val tvInicial: TextView = itemView.findViewById(R.id.tv_inicial)
        val tvModelo: TextView = itemView.findViewById(R.id.tv_modelo)
        val tvMarca: TextView = itemView.findViewById(R.id.tv_marca)
        val tvPreco: TextView = itemView.findViewById(R.id.tv_preco)
        val tvTamanho: TextView = itemView.findViewById(R.id.tv_tamanho)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SneakerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_sneaker, parent, false)
        return SneakerViewHolder(view)
    }

    override fun onBindViewHolder(holder: SneakerViewHolder, position: Int) {
        val sneaker = lista[position]
        val brandColor = getBrandColor(sneaker.marca)

        holder.brandStrip.setBackgroundColor(brandColor)

        val circleDrawable = GradientDrawable()
        circleDrawable.shape = GradientDrawable.OVAL
        circleDrawable.setColor(brandColor)
        holder.tvInicial.background = circleDrawable
        holder.tvInicial.text = sneaker.marca.first().uppercase()

        val badgeDrawable = GradientDrawable()
        badgeDrawable.shape = GradientDrawable.RECTANGLE
        badgeDrawable.cornerRadius = 40f
        badgeDrawable.setColor(brandColor)
        holder.tvTamanho.background = badgeDrawable

        holder.tvModelo.text = sneaker.modelo
        holder.tvMarca.text = sneaker.marca
        holder.tvPreco.text = "R$ ${String.format("%.2f", sneaker.preco)}"
        holder.tvTamanho.text = "Tam ${sneaker.tamanho}"
    }

    override fun getItemCount(): Int = lista.size

    private fun getBrandColor(marca: String): Int = when (marca.lowercase()) {
        "nike"        -> Color.parseColor("#E53935")
        "adidas"      -> Color.parseColor("#1565C0")
        "new balance" -> Color.parseColor("#388E3C")
        "converse"    -> Color.parseColor("#FF8F00")
        "vans"        -> Color.parseColor("#6A1B9A")
        "reebok"      -> Color.parseColor("#00838F")
        "puma"        -> Color.parseColor("#EF6C00")
        else          -> Color.parseColor("#424242")
    }
}
