package com.example.a23012011020_assignment_1

import kotlinx.coroutines.delay
import java.io.Serializable

data class ScanResult(
    val isSafe: Boolean,
    val confidence: Int,
    val threats: List<String>,
    val recommendations: List<String>,
    val riskLevel: RiskLevel
) : Serializable

enum class RiskLevel : Serializable {
    LOW, MEDIUM, HIGH, CRITICAL
}

class UrlValidator {

    private val knownPhishingPatterns = listOf(
        "paypal-security",
        "apple-verify",
        "google-security",
        "facebook-login",
        "amazon-account",
        "netflix-billing",
        "banking-update",
        "account-verification",
        "secure-login",
        "password-reset"
    )

    suspend fun analyzeUrl(url: String): ScanResult {
        // Simulate analysis delay
        delay(2000)

        val threats = mutableListOf<String>()
        var confidence = 100
        var riskLevel = RiskLevel.LOW

        // Check URL length
        if (url.length > 100) {
            threats.add("URL is unusually long (common phishing tactic)")
            confidence -= 15
            riskLevel = RiskLevel.MEDIUM
        }

        // Check for IP address
        if (url.contains(Regex("\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}"))) {
            threats.add("URL contains IP address instead of domain name")
            confidence -= 20
            riskLevel = RiskLevel.MEDIUM
        }

        // Check for @ symbol
        if (url.contains("@")) {
            threats.add("URL contains '@' symbol (can be used to deceive)")
            confidence -= 25
            riskLevel = RiskLevel.HIGH
        }

        // Check for known phishing patterns
        knownPhishingPatterns.forEach { pattern ->
            if (url.contains(pattern, ignoreCase = true)) {
                threats.add("Contains suspicious pattern: '$pattern'")
                confidence -= 10
                riskLevel = RiskLevel.MEDIUM
            }
        }

        // Check for HTTPS
        if (!url.startsWith("https://")) {
            threats.add("Connection is not secure (missing HTTPS)")
            confidence -= 30
            riskLevel = RiskLevel.HIGH
        }

        // Check domain age (simulated)
        if (isNewDomain(url)) {
            threats.add("Domain appears to be recently created")
            confidence -= 15
            riskLevel = RiskLevel.MEDIUM
        }

        // Generate recommendations
        val recommendations = generateRecommendations(threats, riskLevel)

        // Final safety determination
        val isSafe = confidence >= 70 && riskLevel != RiskLevel.CRITICAL

        return ScanResult(
            isSafe = isSafe,
            confidence = confidence.coerceIn(0, 100),
            threats = threats,
            recommendations = recommendations,
            riskLevel = riskLevel
        )
    }

    private fun isNewDomain(url: String): Boolean {
        // Simulated domain age check
        return url.contains(Regex("new-|verify-|secure-|update-"), ignoreCase = true)
    }

    private fun generateRecommendations(threats: List<String>, riskLevel: RiskLevel): List<String> {
        val recommendations = mutableListOf<String>()

        if (riskLevel == RiskLevel.HIGH || riskLevel == RiskLevel.CRITICAL) {
            recommendations.add("⚠ DO NOT enter any personal information")
            recommendations.add("⚠ Avoid clicking links from unknown sources")
        }

        if (threats.any { it.contains("HTTPS") }) {
            recommendations.add("🔒 Always check for HTTPS in the address bar")
        }

        if (threats.any { it.contains("pattern") }) {
            recommendations.add("🔍 Verify the website's legitimacy through official channels")
        }

        recommendations.add("📧 Report suspicious emails to your email provider")
        recommendations.add("🔐 Use two-factor authentication for important accounts")

        return recommendations
    }
}