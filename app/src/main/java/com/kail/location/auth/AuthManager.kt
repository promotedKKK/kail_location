package com.kail.location.auth

import android.content.Context
import androidx.compose.runtime.mutableStateOf

object AuthManager {

    val isLoggedIn: Boolean get() = true
    val email: String get() = "local@local"
    val isSubscribed: Boolean get() = true
    val isLoggedInState = mutableStateOf(true)
    val emailState = mutableStateOf("local@local")
    val isSubscribedState = mutableStateOf(true)

    var token: String? = "local-dummy-token"
    var userId: String? = "local-user"

    fun init(context: Context) {}
    fun saveAuth(token: String, email: String, userId: String) {}
    fun updateSubscription(subscribed: Boolean, expiresAt: String = "") {}
    fun isSubscriptionActive(): Boolean = true
    fun clearAuth() {}
}
