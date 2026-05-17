package com.prajwal.siridhanyahub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.prajwal.siridhanyahub.ui.navigation.AppNavigation
import com.prajwal.siridhanyahub.ui.theme.SiriDhanyaHubTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            SiriDhanyaHubTheme {

                AppNavigation()
            }
        }
    }
}