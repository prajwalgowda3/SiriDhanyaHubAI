package com.prajwal.siridhanyahub.data.model

import com.prajwal.siridhanyahub.R

object ProductData {

    val products = listOf(

        Product(
            id = 1,
            name = "Ragi",
            price = "₹120/kg",
            image = R.drawable.ragi,
            description = "Rich in calcium and fiber.",
            benefits = listOf(
                "Diabetes Friendly",
                "High Calcium"
            )
        ),

        Product(
            id = 2,
            name = "Foxtail Millet",
            price = "₹180/kg",
            image = R.drawable.foxtail,
            description = "Perfect for healthy meals.",
            benefits = listOf(
                "High Protein",
                "Weight Loss"
            )
        ),

        Product(
            id = 3,
            name = "Jowar",
            price = "₹90/kg",
            image = R.drawable.jowar,
            description = "Good for digestion.",
            benefits = listOf(
                "Gluten Free",
                "Fiber Rich"
            )
        ),

        Product(
            id = 4,
            name = "Bajra",
            price = "₹110/kg",
            image = R.drawable.bajra,
            description = "Keeps body warm.",
            benefits = listOf(
                "Iron Rich",
                "Heart Healthy"
            )
        )
    )
}