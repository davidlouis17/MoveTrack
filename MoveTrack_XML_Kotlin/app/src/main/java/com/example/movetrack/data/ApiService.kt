package com.example.movetrack.data

import retrofit2.http.*

interface ApiService {
    @FormUrlEncoded
    @POST("api.php?action=login")
    suspend fun login(
        @Field("username") username: String,
        @Field("password") password: String
    ): ApiResponse

    @GET("api.php?action=list")
    suspend fun getActivities(): ActivityListResponse

    @GET("api.php?action=detail")
    suspend fun getActivity(@Query("id") id: Int): ActivityDetailResponse

    @FormUrlEncoded
    @POST("api.php?action=create")
    suspend fun createActivity(
        @Field("title") title: String,
        @Field("category") category: String,
        @Field("duration_minutes") durationMinutes: Int,
        @Field("calories") calories: Int,
        @Field("activity_date") activityDate: String,
        @Field("notes") notes: String
    ): ApiResponse

    @FormUrlEncoded
    @POST("api.php?action=update")
    suspend fun updateActivity(
        @Field("id") id: Int,
        @Field("title") title: String,
        @Field("category") category: String,
        @Field("duration_minutes") durationMinutes: Int,
        @Field("calories") calories: Int,
        @Field("activity_date") activityDate: String,
        @Field("notes") notes: String
    ): ApiResponse

    @FormUrlEncoded
    @POST("api.php?action=delete")
    suspend fun deleteActivity(@Field("id") id: Int): ApiResponse
}
