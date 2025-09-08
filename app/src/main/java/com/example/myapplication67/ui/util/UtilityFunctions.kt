package com.example.myapplication67.ui.util

import android.Manifest
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.widget.SearchView
import androidx.annotation.RequiresPermission
import androidx.fragment.app.Fragment
import com.example.myapplication67.data.localdatabase.room.entity.ForecastEntity
import com.example.myapplication67.data.model.WeatherApiResponse
import com.example.myapplication67.data.model.Wind
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
fun isNetworkAvailable(context: Context): Boolean {
    val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    val network = connectivityManager.activeNetwork ?: return false
    val activeNetwork = connectivityManager.getNetworkCapabilities(network) ?: return false

    return when {
        activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
        activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
        activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
        else -> false
    }
}

fun Double.kelvinToCelsius(): String = String.format("%.1f°C", this - 273.15)
fun Double.mpsToKmh(): String = String.format("%.1f km/h", this * 3.6)

fun Long.toReadableDate(): String {
    val date = Date(this * 1000) // API gives seconds, Date expects millis
    val format = SimpleDateFormat("MMM dd", Locale.getDefault()) // Example: May 20
    return format.format(date)
}
fun Long.toDayOfWeek(): String {
    val date = Date(this * 1000) // Convert seconds → milliseconds
    val format = SimpleDateFormat("EEEE", Locale.getDefault()) // Full day name
    return format.format(date)
}

fun Long.toHourTime(): String {
    val date = Date(this * 1000) // Convert seconds → milliseconds
    val format = SimpleDateFormat("h a", Locale.getDefault()) // Example: "10 AM"
    return format.format(date)
}


fun WeatherApiResponse.toForecastEntity(): List<ForecastEntity>{
   return list.map {weatherData ->
       ForecastEntity(
           id = 0,
           time = weatherData.date.toHourTime(),
           date = weatherData.date.toReadableDate(),
           day = weatherData.date.toDayOfWeek(),
           temperature = weatherData.main.temperature.kelvinToCelsius(),
           feelsLike = weatherData.main.feelsLike.kelvinToCelsius(),
           pressure = weatherData.main.pressure,
           humidity = weatherData.main.humidity,
           windSpeed = weatherData.wind.speed.mpsToKmh(),
           icon = weatherData.weather[0].icon,
           city = city.name,
           weatherDescription = weatherData.weather[0].description ?:"",
       )

    }
}

fun Fragment.showSnackbar(message: String, duration: Int = Snackbar.LENGTH_SHORT) {
    view?.let { Snackbar.make(it, message, duration).show() }
}


fun SearchView.getQueryTextChangeStateFlow(): Flow<String> {
    return callbackFlow {
        val listener = object : SearchView.OnQueryTextListener {
            override fun onQueryTextChange(newText: String?): Boolean {
                trySend(newText.orEmpty())
                return true
            }
            override fun onQueryTextSubmit(query: String?): Boolean {
                trySend(query.orEmpty())
                clearFocus() // hide keyboard on submit
                return true
            }
        }
        setOnQueryTextListener(listener)
        awaitClose { setOnQueryTextListener(null) }
    }
}
