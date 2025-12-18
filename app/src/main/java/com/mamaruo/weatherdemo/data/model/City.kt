package com.mamaruo.weatherdemo.data.model

import com.google.gson.annotations.SerializedName

data class City(
    val id: String,
    @SerializedName("full_name") val fullName: String,
    @SerializedName("short_name") val shortName: String,
    val pinyin: String
) {
    fun getDisplayName(): String {
        return shortName.substringAfterLast("/")
    }
}
