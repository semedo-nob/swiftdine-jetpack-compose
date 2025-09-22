package com.example.swiftdine.data.remote

import com.example.swiftdine.data.model.MenuItem
import com.example.swiftdine.data.model.Order
import com.example.swiftdine.data.model.Restaurant
import com.example.swiftdine.data.model.User
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface SupabaseClient {
    @GET("rest/v1/restaurants")
    suspend fun getRestaurants(): List<Restaurant>

    @GET("rest/v1/menu")
    suspend fun getMenuItems(@Query("restaurant_id") restaurantId: String): List<MenuItem>

    @GET("rest/v1/orders")
    suspend fun getOrders(@Query("user_id") userId: String): List<Order>

    @POST("rest/v1/orders")
    suspend fun placeOrder(order: Order)



    @GET("rest/v1/users")
    suspend fun getUser(@Query("id") userId: String): User
}