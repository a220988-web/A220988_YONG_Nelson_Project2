package com.example.a220988_yong_nelson_project2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SuccessScreen(onReturn: () -> Unit) {
    Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
        Icon(Icons.Default.CheckCircle, null, Modifier.size(100.dp), tint = Color(0xFF4CAF50))
        Spacer(Modifier.height(16.dp))
        Text("Success!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Your application has been sent.", color = Color.Gray)
        Spacer(Modifier.height(24.dp))
        Button(onClick = onReturn) { Text("Return Home") }
    }
}