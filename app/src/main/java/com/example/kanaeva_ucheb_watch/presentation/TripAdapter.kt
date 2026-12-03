package com.example.kanaeva_ucheb_watch.presentation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.kanaeva_ucheb_watch.R
import com.example.kanaeva_ucheb_watch.data.Trip

class TripAdapter(
    private val onDelete: (Trip) -> Unit
) : RecyclerView.Adapter<TripAdapter.TripViewHolder>() {

    private var items: List<Trip> = emptyList()

    fun setData(newItems: List<Trip>) {
        items = newItems
        notifyDataSetChanged()
    }

    inner class TripViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TripViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_trip, parent, false)
        return TripViewHolder(view)
    }

    override fun onBindViewHolder(holder: TripViewHolder, position: Int) {
        val trip = items[position]
        val text = if (trip.temp.isBlank()) trip.city else "${trip.city} (${trip.temp})"

        holder.itemView.findViewById<TextView>(R.id.tvCity).text = text
        holder.itemView.findViewById<Button>(R.id.btnDelete).setOnClickListener {
            onDelete(trip)
        }
    }

    override fun getItemCount() = items.size
}
