package com.example.a220988_yong_nelson_project2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a220988_yong_nelson_project2.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApiJobsScreen(viewModel: JobViewModel, onBack: () -> Unit) {
    val remoteJobs by viewModel.remoteJobs.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchLiveApiData()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Live Data from Internet (API)") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(24.dp)) {
            Text("External REST API Feed", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Dynamic data fetched from internet server.", color = Color.Gray, fontSize = 12.sp)
            Spacer(Modifier.height(16.dp))

            if (remoteJobs.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color(0xFF00897B))
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(remoteJobs) { job ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(Modifier.padding(16.dp)) {
                                Text(job.title, fontWeight = FontWeight.Bold, color = Color(0xFF004D40), style = MaterialTheme.typography.titleMedium)
                                Text(job.company, color = Color(0xFF00796B), style = MaterialTheme.typography.bodyMedium)
                                Spacer(Modifier.height(4.dp))
                                Text("Type: ${job.type}", fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}