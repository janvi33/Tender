package com.simple.practice.data.model


import com.google.gson.annotations.SerializedName

data class PurchaserModel(
    @SerializedName("id")
    val id: String? = "",
    @SerializedName("name")
    val name: String? = "",
    @SerializedName("sid")
    val sid: String? = ""
)