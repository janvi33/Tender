package com.simple.practice.data.model


import com.google.gson.annotations.SerializedName

data class TenderModel(
    @SerializedName("data")
    val `data`: List<DataModel>? = listOf(),
    @SerializedName("page_count")
    val pageCount: Int? = 0,
    @SerializedName("page_number")
    val pageNumber: Int? = 0,
    @SerializedName("page_size")
    val pageSize: Int? = 0,
    @SerializedName("total")
    val total: Int? = 0
)