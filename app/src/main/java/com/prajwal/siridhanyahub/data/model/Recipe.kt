package com.prajwal.siridhanyahub.data.model

data class Recipe(

    val id: Int,

    val title: String,

    val milletType: String,

    val image: Int,

    val duration: String,

    val ingredients: List<String>,

    val steps: List<String>
)