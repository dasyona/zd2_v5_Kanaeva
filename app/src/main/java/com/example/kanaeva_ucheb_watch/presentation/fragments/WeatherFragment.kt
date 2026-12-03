package com.example.kanaeva_ucheb_watch.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.kanaeva_ucheb_watch.BuildConfig
import com.example.kanaeva_ucheb_watch.R
import com.example.kanaeva_ucheb_watch.data.AppDatabase
import com.example.kanaeva_ucheb_watch.data.Trip
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

class WeatherFragment : Fragment() {

    private var lastCity = ""
    private var lastTemp = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_weather, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etCity = view.findViewById<EditText>(R.id.etCity)
        val tvResult = view.findViewById<TextView>(R.id.tvResult)
        val btnSave = view.findViewById<Button>(R.id.btnSave)

        view.findViewById<Button>(R.id.btnWeather).setOnClickListener {
            val city = etCity.text.toString().trim()
            if (city.isEmpty()) {
                Toast.makeText(requireContext(), "Введите город", Toast.LENGTH_SHORT).show()
            } else {
                loadWeather(city, tvResult, btnSave)
            }
        }

        btnSave.setOnClickListener {
            if (lastCity.isEmpty()) return@setOnClickListener

            val dao = AppDatabase.get(requireContext()).tripDao()
            lifecycleScope.launch {
                withContext(Dispatchers.IO) {
                    dao.insert(Trip(city = lastCity, temp = lastTemp))
                }
                Toast.makeText(requireContext(), "Сохранено", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadWeather(city: String, tvResult: TextView, btnSave: Button) {
        tvResult.text = "Загрузка..."
        btnSave.isEnabled = false

        Thread {
            try {
                val query = URLEncoder.encode(city, "UTF-8")
                val url = URL(
                    "https://api.openweathermap.org/data/2.5/weather?q=$query" +
                        "&appid=${BuildConfig.WEATHER_API_KEY}&units=metric&lang=ru"
                )
                val connection = url.openConnection() as HttpURLConnection
                connection.connectTimeout = 10000
                connection.readTimeout = 10000

                val response = connection.inputStream.bufferedReader().use { it.readText() }
                connection.disconnect()

                val json = JSONObject(response)
                val name = json.getString("name")
                val temp = json.getJSONObject("main").getDouble("temp").toInt()
                val description = json.getJSONArray("weather").getJSONObject(0)
                    .getString("description")

                lastCity = name
                lastTemp = "$temp°C"

                activity?.runOnUiThread {
                    tvResult.text = "$name\n$temp°C, $description"
                    btnSave.isEnabled = true
                }
            } catch (e: Exception) {
                activity?.runOnUiThread {
                    tvResult.text = "Не удалось получить погоду.\nПроверьте город и интернет."
                    btnSave.isEnabled = false
                }
            }
        }.start()
    }
}
