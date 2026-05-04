package com.rendi.renditriyadi_produk_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigateToDashboard: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFF1976D2)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "📦 SALES APP",
            color = Color.White,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        LaunchedEffect(Unit) {
            delay(5000L) // 5 seconds
            onNavigateToDashboard()
        }
    }
}
