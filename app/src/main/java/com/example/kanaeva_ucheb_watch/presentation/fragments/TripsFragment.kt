package com.example.kanaeva_ucheb_watch.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.kanaeva_ucheb_watch.R
import com.example.kanaeva_ucheb_watch.data.AppDatabase
import com.example.kanaeva_ucheb_watch.data.Trip
import com.example.kanaeva_ucheb_watch.presentation.TripAdapter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TripsFragment : Fragment() {

    private lateinit var adapter: TripAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_trips, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val dao = AppDatabase.get(requireContext()).tripDao()
        val etNewCity = view.findViewById<EditText>(R.id.etNewCity)

        adapter = TripAdapter { trip ->
            lifecycleScope.launch {
                withContext(Dispatchers.IO) { dao.delete(trip) }
                loadTrips()
            }
        }

        val recycler = view.findViewById<RecyclerView>(R.id.rvTrips)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        view.findViewById<Button>(R.id.btnAdd).setOnClickListener {
            val city = etNewCity.text.toString().trim()
            if (city.isEmpty()) {
                Toast.makeText(requireContext(), "Введите город", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            lifecycleScope.launch {
                withContext(Dispatchers.IO) {
                    dao.insert(Trip(city = city, temp = ""))
                }
                etNewCity.setText("")
                loadTrips()
            }
        }

        loadTrips()
    }

    private fun loadTrips() {
        val dao = AppDatabase.get(requireContext()).tripDao()
        lifecycleScope.launch {
            val trips = withContext(Dispatchers.IO) { dao.getAll() }
            adapter.setData(trips)
        }
    }
}
