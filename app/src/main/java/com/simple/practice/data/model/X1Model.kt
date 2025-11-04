package com.simple.practice.data.model


import com.google.gson.annotations.SerializedName

data class X1Model(
    @SerializedName("count")
    val count: String? = "",
    @SerializedName("value")
    val value: String? = "",
    @SerializedName("value_eur")
    val valueEur: Double? = 0.0
)