package com.simple.practice.data.model


import com.google.gson.annotations.SerializedName

data class SupplierModel(
    @SerializedName("id")
    val id: Int? = 0,
    @SerializedName("name")
    val name: String? = "",
    @SerializedName("slug")
    val slug: String? = ""
)