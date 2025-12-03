package com.example.taboolaassignment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class ItemAdapter(private val items: List<Item?>) : RecyclerView.Adapter<ItemAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cell, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        if (item != null) {
            holder.name.visibility = View.VISIBLE
            holder.description.visibility = View.VISIBLE
            holder.thumbnail.visibility = View.VISIBLE
            holder.emptyText.visibility = View.GONE

            holder.name.text = item.name
            holder.description.text = item.description
            Glide.with(holder.itemView.context).load(item.thumbnail).into(holder.thumbnail)
        } else {
            holder.name.visibility = View.GONE
            holder.description.visibility = View.GONE
            holder.thumbnail.visibility = View.GONE
            holder.emptyText.visibility = View.VISIBLE
        }
    }

    override fun getItemCount() = items.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.name)
        val description: TextView = itemView.findViewById(R.id.description)
        val thumbnail: ImageView = itemView.findViewById(R.id.thumbnail)
        val emptyText: TextView = itemView.findViewById(R.id.empty_text)
    }
}