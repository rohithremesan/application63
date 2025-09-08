package com.example.myapplication67.ui.util

import android.widget.ImageView
import androidx.databinding.BindingAdapter
import com.bumptech.glide.Glide


@BindingAdapter("weatherIcon")
fun ImageView.setWeatherIcon(iconCode: String?) {
    iconCode?.let {
        val url = "https://openweathermap.org/img/wn/${it}@2x.png"
        Glide.with(this.context)
            .load(url)
            .into(this)
    }
}