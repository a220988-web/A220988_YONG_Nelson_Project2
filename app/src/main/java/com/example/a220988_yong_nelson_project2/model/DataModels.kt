package com.example.a220988_yong_nelson_project2.model

data class UserUiState(
    val userName: String = "",
    val matricNo: String = "A220988",
    val appliedJobIds: List<Int> = emptyList(),
    val scannedBarcode: String? = null
)

data class JobPost(
    val id: Int,
    val title: String,
    val company: String,
    val salary: String,
    val location: String,
    val category: String,
    val fullDescription: String,
    val responsibilities: List<String>,
    val requirements: List<String>
)

data class RemoteJobApiModel(
    val id: Int,
    val title: String,
    val type: String,
    val company: String
)