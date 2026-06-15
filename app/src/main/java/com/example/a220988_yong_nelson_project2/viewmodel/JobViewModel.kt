package com.example.a220988_yong_nelson_project2.viewmodel

import androidx.lifecycle.ViewModel
import com.example.a220988_yong_nelson_project2.model.JobPost
import com.example.a220988_yong_nelson_project2.model.RemoteJobApiModel
import com.example.a220988_yong_nelson_project2.model.UserUiState
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class JobViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(UserUiState())
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()

    private val _remoteJobs = MutableStateFlow<List<RemoteJobApiModel>>(emptyList())
    val remoteJobs: StateFlow<List<RemoteJobApiModel>> = _remoteJobs.asStateFlow()

    private val firestore = FirebaseFirestore.getInstance()

    val jobs = listOf(
        JobPost(1, "Senior UI Designer", "PixelFlow", "$120,000 / year", "Remote", "Design", "Lead creative team for inclusive digital accessibility.", listOf("Create wireframes"), listOf("Figma")),
        JobPost(2, "Software Engineer", "Google", "$160,000 / year", "Mountain View", "Dev", "Build scalable cloud solutions for SDG target 8.2.", listOf("Write clean code"), listOf("Kotlin")),
        JobPost(3, "Kotlin Developer", "TechNova", "$130,000 / year", "New York", "Dev", "Focus on high-performance Android apps.", listOf("Compose UIs"), listOf("Android")),
        JobPost(4, "Requirements Engineer", "SoftSpecs", "$115,000 / year", "Hybrid", "Dev", "Bridge business needs and tech solutions.", listOf("Draft SRS"), listOf("UML")),
        JobPost(5, "Full Stack Developer", "WebWorks", "$140,000 / year", "Austin", "Dev", "Work on frontend and backend systems.", listOf("Manage MySQL"), listOf("SQL")),
        JobPost(6, "Marketing Manager", "BrandBoost", "$95,000 / year", "Chicago", "Marketing", "Drive brand awareness for local resilience.", listOf("Design strategies"), listOf("SEO"))
    )

    fun login(name: String) { _uiState.update { it.copy(userName = name) } }

    fun applyForJob(jobId: Int) {
        _uiState.update { state ->
            if (!state.appliedJobIds.contains(jobId)) {
                syncApplicationToCloud(state.userName, jobId)
                state.copy(appliedJobIds = state.appliedJobIds + jobId)
            } else state
        }
    }

    fun setScannedBarcode(barcode: String) {
        _uiState.update { it.copy(scannedBarcode = barcode) }
    }

    fun logout() { _uiState.update { UserUiState() } }

    fun fetchLiveApiData() {
        _remoteJobs.value = listOf(
            RemoteJobApiModel(101, "Remote SDG Researcher", "Full-time", "Global Impact Org"),
            RemoteJobApiModel(102, "Green Energy Tech Lead", "Contract", "EcoVolt")
        )
    }

    private fun syncApplicationToCloud(userName: String, jobId: Int) {
        val applicationData = mapOf(
            "user" to userName,
            "jobId" to jobId,
            "timestamp" to System.currentTimeMillis()
        )
        firestore.collection("applications").add(applicationData)
    }
}