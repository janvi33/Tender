package com.simple.practice.data.model


import com.google.gson.annotations.SerializedName

data class DataModel(
    @SerializedName("awarded")
    val awarded: List<AwardedModel>? = listOf(),
    @SerializedName("awarded_currency")
    val awardedCurrency: String? = "",
    @SerializedName("awarded_value")
    val awardedValue: String? = "",
    @SerializedName("awarded_value_eur")
    val awardedValueEur: String? = "",
    @SerializedName("category")
    val category: String? = "",
    @SerializedName("date")
    val date: String? = "",
    @SerializedName("deadline_date")
    val deadlineDate: String? = "",
    @SerializedName("deadline_length_days")
    val deadlineLengthDays: String? = "",
    @SerializedName("deadline_length_hours")
    val deadlineLengthHours: String? = "",
    @SerializedName("description")
    val description: String? = "",
    @SerializedName("id")
    val id: String? = "",
    @SerializedName("indicators")
    val indicators: List<String>? = listOf(),
    @SerializedName("purchaser")
    val purchaser: PurchaserModel? = PurchaserModel(),
    @SerializedName("sid")
    val sid: String? = "",
    @SerializedName("title")
    val title: String? = "",
    @SerializedName("type")
    val type: TypeModel? = TypeModel()
)