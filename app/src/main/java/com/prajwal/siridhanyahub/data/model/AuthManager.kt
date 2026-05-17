package com.prajwal.siridhanyahub.data.model

import androidx.compose.runtime.mutableStateOf

object AuthManager {

    var isLoggedIn =
        mutableStateOf(false)

    var currentUser =
        mutableStateOf<User?>(null)

    fun login(
        email: String,
        password: String
    ): Boolean {

        return if (
            email.isNotBlank() &&
            password.length >= 6
        ) {

            currentUser.value = User(
                name = "Prajwal",
                email = email
            )

            isLoggedIn.value = true

            true

        } else {

            false
        }
    }

    fun register(
        name: String,
        email: String,
        password: String
    ): Boolean {

        return if (

            name.isNotBlank() &&
            email.contains("@") &&
            password.length >= 6

        ) {

            currentUser.value = User(
                name = name,
                email = email
            )

            isLoggedIn.value = true

            true

        } else {

            false
        }
    }

    fun logout() {

        isLoggedIn.value = false
        currentUser.value = null
    }
}