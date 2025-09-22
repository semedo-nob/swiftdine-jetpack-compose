package com.example.swiftdine.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.swiftdine.data.model.*
import com.example.swiftdine.data.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {
    private val _restaurants = MutableLiveData<List<Restaurant>>()
    val restaurants: LiveData<List<Restaurant>> get() = _restaurants

    private val _menuItems = MutableLiveData<List<MenuItem>>()
    val menuItems: LiveData<List<MenuItem>> get() = _menuItems

    private val _cartItems = MutableLiveData<List<CartItem>>()
    val cartItems: LiveData<List<CartItem>> get() = _cartItems

    private val _orders = MutableLiveData<List<Order>>()
    val orders: LiveData<List<Order>> get() = _orders

    private val _user = MutableLiveData<User>()
    val user: LiveData<User> get() = _user

    private val _currentRestaurantId = MutableLiveData<String?>()
    val currentRestaurantId: LiveData<String?> get() = _currentRestaurantId

    private val _authState = MutableLiveData<AuthState>()
    val authState: LiveData<AuthState> get() = _authState

    init {
        viewModelScope.launch {
            repository.getRestaurants().collect { restaurants ->
                _restaurants.postValue(restaurants)
            }
        }
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            try {
                val response = repository.signIn(email, password)
                _authState.postValue(AuthState.Success(response.userId))
                _user.postValue(repository.getUser(response.userId))
            } catch (e: Exception) {
                _authState.postValue(AuthState.Error(e.message ?: "Login failed"))
            }
        }
    }

    fun signUp(name: String, email: String, password: String) {
        viewModelScope.launch {
            try {
                val response = repository.signUp(name, email, password)
                _authState.postValue(AuthState.Success(response.userId))
            } catch (e: Exception) {
                _authState.postValue(AuthState.Error(e.message ?: "Signup failed"))
            }
        }
    }

    fun verifyEmail(email: String, code: String) {
        viewModelScope.launch {
            try {
                val response = repository.verifyEmail(email, code)
                _authState.postValue(AuthState.Success(response.userId))
                _user.postValue(repository.getUser(response.userId))
            } catch (e: Exception) {
                _authState.postValue(AuthState.Error(e.message ?: "Verification failed"))
            }
        }
    }

    fun recoverPassword(email: String) {
        viewModelScope.launch {
            try {
                repository.recoverPassword(email)
                _authState.postValue(AuthState.Success(""))
            } catch (e: Exception) {
                _authState.postValue(AuthState.Error(e.message ?: "Recovery failed"))
            }
        }
    }

    fun resetPassword(token: String, password: String) {
        viewModelScope.launch {
            try {
                repository.resetPassword(token, password)
                _authState.postValue(AuthState.Success(""))
            } catch (e: Exception) {
                _authState.postValue(AuthState.Error(e.message ?: "Reset failed"))
            }
        }
    }

    // Existing methods (syncRestaurants, fetchMenuItems, etc.) remain unchanged
    // ...

    sealed class AuthState {
        data class Success(val userId: String) : AuthState()
        data class Error(val message: String) : AuthState()
    }
}