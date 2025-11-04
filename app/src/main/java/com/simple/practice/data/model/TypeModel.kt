package com.simple.practice.data.model


import com.google.gson.annotations.SerializedName

data class TypeModel(
    @SerializedName("id")
    val id: String? = "",
    @SerializedName("name")
    val name: String? = "",
    @SerializedName("slug")
    val slug: String? = ""
)