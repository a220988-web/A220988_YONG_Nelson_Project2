package com.example.a220988_yong_nelson_project2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a220988_yong_nelson_project2.model.JobPost

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobDetailsScreen(job: JobPost?, onBack: () -> Unit, onApply: () -> Unit) {
    val scrollState = rememberScrollState()
    Scaffold(topBar = { TopAppBar(title = { Text("Job Details") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }) }) { padding ->
        job?.let {
            Column(Modifier.padding(padding).fillMaxSize().padding(horizontal = 24.dp).verticalScroll(scrollState)) {
                Spacer(Modifier.height(16.dp))
                Text(it.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text(it.company, color = Color(0xFF6200EE), style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(24.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, null, tint = Color(0xFF2E7D32), modifier = Modifier.size(24.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Salary: ${it.salary}", fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32), fontSize = 20.sp)
                }
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, null, tint = Color.Gray, modifier = Modifier.size(24.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Location: ${it.location}", style = MaterialTheme.typography.bodyLarge)
                }
                Divider(Modifier.padding(vertical = 24.dp))
                Text("About the Role", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text(it.fullDescription, style = MaterialTheme.typography.bodyLarge, color = Color.DarkGray)
                Spacer(Modifier.height(32.dp))
                Button(onClick = onApply, Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(12.dp)) { Text("Apply Now", fontSize = 18.sp, fontWeight = FontWeight.Bold) }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}