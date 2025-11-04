package com.simple.practice.data.model


import com.google.gson.annotations.SerializedName

data class OffersCountDataModel(
    @SerializedName("1")
    val x1: X1Model? = X1Model(),
    @SerializedName("13")
    val x13: X1Model? = X1Model(),
    @SerializedName("2")
    val x2: X1Model? = X1Model(),
    @SerializedName("3")
    val x3: X1Model? = X1Model(),
    @SerializedName("4")
    val x4: X1Model? = X1Model(),
    @SerializedName("5")
    val x5: X1Model? = X1Model(),
    @SerializedName("6")
    val x6: X1Model? = X1Model(),
    @SerializedName("7")
    val x7: X1Model? = X1Model(),
    @SerializedName("8")
    val x8: X1Model? = X1Model()
)