package com.example.swiftdine.data.repository

import com.example.swiftdine.data.local.dao.CartDao
import com.example.swiftdine.data.local.dao.OrderDao
import com.example.swiftdine.data.local.dao.RestaurantDao
import com.example.swiftdine.data.model.CartItem
import com.example.swiftdine.data.model.Order
import com.example.swiftdine.data.model.Restaurant
import com.example.swiftdine.data.model.User
import com.example.swiftdine.data.remote.SupabaseClient
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AppRepository @Inject constructor(
    private val restaurantDao: RestaurantDao,
    private val cartDao: CartDao,
    private val orderDao: OrderDao,
    private val supabaseClient: SupabaseClient
) {
    fun getRestaurants(): Flow<List<Restaurant>> = restaurantDao.getAllRestaurants()

    suspend fun signIn(email: String, password: String): AuthResponse {
        return supabaseClient.signIn(SignInRequest(email, password))
    }

    suspend fun signUp(name: String, email: String, password: String): AuthResponse {
        return supabaseClient.signUp(SignUpRequest(name, email, password))
    }

    suspend fun verifyEmail(email: String, code: String): AuthResponse {
        return supabaseClient.verifyEmail(VerificationRequest(email, code))
    }

    suspend fun recoverPassword(email: String) {
        supabaseClient.recoverPassword(RecoverRequest(email))
    }

    suspend fun resetPassword(token: String, password: String) {
        supabaseClient.resetPassword(ResetPasswordRequest(token, password))
    }

    suspend fun syncRestaurants() {
        val restaurants = supabaseClient.getRestaurants()
        restaurantDao.insertAll(restaurants)
    }

    suspend fun getMenuItems(restaurantId: String): List<MenuItem> {
        return supabaseClient.getMenuItems(restaurantId)
    }

    fun getCartItems(restaurantId: String): Flow<List<CartItem>> =
        cartDao.getCartItems(restaurantId)

    suspend fun addToCart(item: CartItem) = cartDao.insert(item)

    suspend fun updateCartItem(item: CartItem) = cartDao.update(item)

    suspend fun removeFromCart(item: CartItem) = cartDao.delete(item)

    suspend fun clearCart() = cartDao.clearCart()

    fun getOrdersByStatus(status: String): Flow<List<Order>> =
        orderDao.getOrdersByStatus(status)

    suspend fun placeOrder(order: Order) {
        orderDao.insert(order)
        supabaseClient.placeOrder(order)
    }

    suspend fun getUser(userId: String): User = supabaseClient.getUser(userId)
}