package com.prajwal.siridhanyahub.data.model

data class Product(

    val id: Int,

    val name: String,

    val price: String,

    val image: Int,

    val description: String,

    val benefits: List<String>
)