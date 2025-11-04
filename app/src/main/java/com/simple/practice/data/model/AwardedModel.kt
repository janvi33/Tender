package com.simple.practice.data.model


import com.google.gson.annotations.SerializedName

data class AwardedModel(
    @SerializedName("count")
    val count: String? = "",
    @SerializedName("date")
    val date: String? = "",
    @SerializedName("offers_count")
    val offersCount: List<Int>? = listOf(),
    @SerializedName("offers_count_data")
    val offersCountData: OffersCountDataModel? = OffersCountDataModel(),
    @SerializedName("offers_count_status")
    val offersCountStatus: String? = "",
    @SerializedName("offers_declined")
    val offersDeclined: List<Int>? = listOf(),
    @SerializedName("suppliers")
    val suppliers: List<SupplierModel>? = listOf(),
    @SerializedName("suppliers_id")
    val suppliersId: String? = "",
    @SerializedName("suppliers_name")
    val suppliersName: String? = "",
    @SerializedName("value")
    val value: String? = "",
    @SerializedName("value_estimated")
    val valueEstimated: String? = "",
    @SerializedName("value_eur")
    val valueEur: Double? = 0.0,
    @SerializedName("value_for_one")
    val valueForOne: Double? = 0.0,
    @SerializedName("value_for_one_eur")
    val valueForOneEur: Double? = 0.0,
    @SerializedName("value_for_three")
    val valueForThree: Double? = 0.0,
    @SerializedName("value_for_three_eur")
    val valueForThreeEur: Double? = 0.0,
    @SerializedName("value_for_two")
    val valueForTwo: Double? = 0.0,
    @SerializedName("value_for_two_eur")
    val valueForTwoEur: Double? = 0.0,
    @SerializedName("value_max")
    val valueMax: String? = "",
    @SerializedName("value_min")
    val valueMin: String? = ""
)