package com.prajwal.siridhanyahub.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.prajwal.siridhanyahub.ui.theme.BorderColor
import com.prajwal.siridhanyahub.ui.theme.CardBackground
import com.prajwal.siridhanyahub.ui.theme.SecondaryText

@Composable
fun SearchBar(
    value: MutableState<String>,
    placeholder: String
) {

    OutlinedTextField(
        value = value.value,

        onValueChange = {
            value.value = it
        },

        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp)
            .background(
                CardBackground,
                RoundedCornerShape(30.dp)
            ),

        placeholder = {
            Text(placeholder)
        },

        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null
            )
        },

        shape = RoundedCornerShape(30.dp),

        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = BorderColor,
            focusedBorderColor = BorderColor,
            unfocusedContainerColor = CardBackground,
            focusedContainerColor = CardBackground,
            unfocusedTextColor = SecondaryText,
            focusedTextColor = SecondaryText
        )
    )
}