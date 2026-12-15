package com.example.movetrack.data

import com.google.gson.annotations.SerializedName

data class ActivityItem(
    @SerializedName("id") val id: Int = 0,
    @SerializedName("title") val title: String = "",
    @SerializedName("category") val category: String = "",
    @SerializedName("duration_minutes") val durationMinutes: Int = 0,
    @SerializedName("calories") val calories: Int = 0,
    @SerializedName("activity_date") val activityDate: String = "",
    @SerializedName("notes") val notes: String = ""
)

data class ApiResponse(
    @SerializedName("status") val status: String = "",
    @SerializedName("message") val message: String = ""
)

data class ActivityListResponse(
    @SerializedName("status") val status: String = "",
    @SerializedName("data") val data: List<ActivityItem> = emptyList()
)

data class ActivityDetailResponse(
    @SerializedName("status") val status: String = "",
    @SerializedName("data") val data: ActivityItem? = null
)
