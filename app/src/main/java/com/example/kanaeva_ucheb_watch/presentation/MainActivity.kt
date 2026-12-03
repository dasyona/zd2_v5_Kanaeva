package com.example.kanaeva_ucheb_watch.presentation

import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import com.example.kanaeva_ucheb_watch.R
import com.example.kanaeva_ucheb_watch.presentation.fragments.LoginFragment
import com.example.kanaeva_ucheb_watch.presentation.fragments.MenuFragment
import com.example.kanaeva_ucheb_watch.presentation.fragments.TripsFragment
import com.example.kanaeva_ucheb_watch.presentation.fragments.WeatherFragment

class MainActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            val name = prefs().getString("name", "")
            if (name.isNullOrEmpty()) showLogin() else showMenu()
        }
    }

    fun prefs() = getSharedPreferences("travel_prefs", MODE_PRIVATE)

    fun showLogin() = open(LoginFragment())
    fun showMenu() = open(MenuFragment())
    fun showWeather() = open(WeatherFragment())
    fun showTrips() = open(TripsFragment())

    fun logout() {
        prefs().edit().clear().apply()
        showLogin()
    }

    private fun open(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        when (supportFragmentManager.findFragmentById(R.id.container)) {
            is WeatherFragment, is TripsFragment -> showMenu()
            else -> super.onBackPressed()
        }
    }
}
