package com.bignerdranch.android.zd3_1_siver

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ChannelAdapter(
    private val context: Context,
    private val channels: List<Channel>
) : RecyclerView.Adapter<ChannelAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.image_quests)
        val title: TextView = itemView.findViewById(R.id.title_quests)
        val descr: TextView = itemView.findViewById(R.id.descr)
        val btDetails: TextView = itemView.findViewById(R.id.bt_details)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.quests_adapter, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val channel = channels[position]
        holder.title.text = channel.title
        holder.descr.text = "Genre: ${channel.genreKeyword}"
        holder.imageView.setImageResource(android.R.color.transparent)
        holder.btDetails.text = "Open"

        holder.itemView.setOnClickListener {
            val intent = Intent(context, MoviesActivity::class.java).apply {
                putExtra("genre", channel.genreKeyword)
                putExtra("title", channel.title)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = channels.size
}