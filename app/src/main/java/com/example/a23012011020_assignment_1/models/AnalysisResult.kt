package com.example.a23012011020_assignment_1.models

data class AnalysisResult(
    val url: String,
    val isPhishing: Boolean,
    val riskScore: Int,
    val riskLevel: String,
    val features: PhishingFeatures,
    val reasons: List<String>,
    val timestamp: Long = System.currentTimeMillis()
)