package com.example.cancertriage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.cancertriage.ui.theme.CancerTriageTheme
import com.example.cancertriage.ui.welcome.WelcomeScreen
import com.example.cancertriage.ui.welcome.WelcomeUiState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var welcomeState by remember { mutableStateOf(WelcomeUiState()) }
            CancerTriageTheme {
                WelcomeScreen(
                    uiState = welcomeState,
                    onRoleSelected = { role ->
                        welcomeState = welcomeState.copy(selectedRole = role)
                    },
                    onNoticeCheckedChange = { checked ->
                        welcomeState = welcomeState.copy(hasReadNotice = checked)
                    },
                    onStartTriage = {
                        // Screen 2 navigation goes here next
                    }
                )
            }
        }
    }
}