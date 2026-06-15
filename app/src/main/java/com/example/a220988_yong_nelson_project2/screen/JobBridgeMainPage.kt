package com.example.a220988_yong_nelson_project2.screen

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a220988_yong_nelson_project2.model.UserUiState
import com.example.a220988_yong_nelson_project2.model.JobPost

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobBridgeMainPage(
    uiState: UserUiState,
    jobs: List<JobPost>,
    onJobClick: (Int) -> Unit,
    onProfileClick: () -> Unit,
    onScannerClick: () -> Unit,
    onApiJobsClick: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCat by remember { mutableStateOf("All") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("JobBridge", fontWeight = FontWeight.Bold, color = Color(0xFF6200EE)) },
                actions = { IconButton(onClick = onProfileClick) { Icon(Icons.Default.AccountCircle, "Profile", tint = Color(0xFF6200EE)) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFFF3E5F5))
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(horizontal = 16.dp)) {
            Spacer(Modifier.height(8.dp))
            Text("Hello, ${uiState.userName}", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Matric No: ${uiState.matricNo}", color = Color(0xFF6200EE), fontSize = 12.sp)

            uiState.scannedBarcode?.let { barcode ->
                Spacer(Modifier.height(4.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))) {
                    Text("Sensor (QR/Barcode) Scanned Data: $barcode", modifier = Modifier.padding(8.dp), fontSize = 12.sp, color = Color(0xFF2E7D32))
                }
            }

            Spacer(Modifier.height(12.dp))
            OutlinedTextField(value = searchQuery, onValueChange = { searchQuery = it }, placeholder = { Text("Search jobs...") }, leadingIcon = { Icon(Icons.Default.Search, null) }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp))

            Spacer(Modifier.height(10.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = onScannerClick,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7B1FA2))
                ) {
                    // Changed from CameraAlt to Build (Core library safe)
                    Icon(Icons.Default.Build, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Use Sensor", fontSize = 13.sp)
                }
                Button(
                    onClick = onApiJobsClick,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00897B))
                ) {
                    // Changed from CloudDownload to Refresh (Core library safe)
                    Icon(Icons.Default.Refresh, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Fetch API", fontSize = 13.sp)
                }
            }

            Spacer(Modifier.height(12.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(listOf("All", "Design", "Dev", "Marketing")) { cat ->
                    FilterChip(selected = selectedCat == cat, onClick = { selectedCat = cat }, label = { Text(cat) }, colors = FilterChipDefaults.filterChipColors(selectedContainerColor = Color(0xFF6200EE), selectedLabelColor = Color.White))
                }
            }
            Spacer(Modifier.height(12.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), contentPadding = PaddingValues(bottom = 16.dp)) {
                val filtered = jobs.filter { (selectedCat == "All" || it.category == selectedCat) && it.title.contains(searchQuery, true) }
                items(filtered) { job -> JobCard(job) { onJobClick(job.id) } }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobCard(job: JobPost, onClick: () -> Unit) {
    val iconBackground = when (job.category) {
        "Dev" -> Color(0xFFE3F2FD)
        "Design" -> Color(0xFFFCE4EC)
        "Marketing" -> Color(0xFFFFF8E1)
        else -> Color(0xFFF3E5F5)
    }

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().animateContentSize(spring(Spring.DampingRatioLowBouncy)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(50.dp).clip(RoundedCornerShape(12.dp)).background(iconBackground), contentAlignment = Alignment.Center) {
                Text(job.company.take(1), fontWeight = FontWeight.Bold, color = Color(0xFF6200EE), fontSize = 20.sp)
            }
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(job.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(job.company, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                    Spacer(Modifier.width(8.dp))
                    Box(Modifier.clip(RoundedCornerShape(4.dp)).background(iconBackground.copy(alpha = 0.6f)).padding(horizontal = 6.dp, vertical = 2.dp)) {
                        Text(job.category, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6200EE))
                    }
                }
            }
            // Fixed typo from KeyboardRight to KeyboardArrowRight
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = Color.Gray)
        }
    }
}