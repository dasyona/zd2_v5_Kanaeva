package com.example.kanaeva_ucheb_watch.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.kanaeva_ucheb_watch.R
import com.example.kanaeva_ucheb_watch.presentation.MainActivity

class MenuFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_menu, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<View>(R.id.btnWeather).setOnClickListener {
            (activity as MainActivity).showWeather()
        }
        view.findViewById<View>(R.id.btnTrips).setOnClickListener {
            (activity as MainActivity).showTrips()
        }
        view.findViewById<View>(R.id.btnLogout).setOnClickListener {
            (activity as MainActivity).logout()
        }
    }
}
