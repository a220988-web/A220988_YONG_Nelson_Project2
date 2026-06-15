package com.example.a220988_yong_nelson_project2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.a220988_yong_nelson_project2.model.UserUiState
import com.example.a220988_yong_nelson_project2.model.JobPost

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(uiState: UserUiState, allJobs: List<JobPost>, onBack: () -> Unit, onLogout: () -> Unit) {
    val appliedJobs = allJobs.filter { uiState.appliedJobIds.contains(it.id) }

    Scaffold(topBar = { TopAppBar(title = { Text("My Profile") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }) }) { padding ->
        Column(Modifier.padding(padding).fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.AccountCircle, null, Modifier.size(100.dp), tint = Color(0xFF6200EE))
            Text(uiState.userName, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("Matric: ${uiState.matricNo}", color = Color.Gray)

            Spacer(Modifier.height(24.dp))

            Text("Applied Jobs (${uiState.appliedJobIds.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.Start))

            Spacer(Modifier.height(12.dp))

            if (appliedJobs.isEmpty()) {
                Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5))) {
                    Text("No applications yet.", Modifier.padding(16.dp), color = Color.Gray)
                }
            } else {
                LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(appliedJobs) { job ->
                        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5))) {
                            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF4CAF50))
                                Spacer(Modifier.width(12.dp))
                                Column {
                                    Text(job.title, fontWeight = FontWeight.Bold)
                                    Text(job.company, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))
            Button(onClick = onLogout, colors = ButtonDefaults.buttonColors(containerColor = Color.Red), modifier = Modifier.fillMaxWidth().height(56.dp)) {
                Icon(Icons.AutoMirrored.Filled.ExitToApp, null); Spacer(Modifier.width(8.dp)); Text("Sign Out")
            }
        }
    }
}