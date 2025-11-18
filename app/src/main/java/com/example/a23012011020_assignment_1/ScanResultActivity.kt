package com.example.a23012011020_assignment_1

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.a23012011106_assignment.databinding.ActivityScanResultBinding

class ScanResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityScanResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScanResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val scanResult = intent.getSerializableExtra("SCAN_RESULT") as? ScanResult
        val scannedUrl = intent.getStringExtra("SCANNED_URL") ?: "Unknown URL"

        if (scanResult != null) {
            displayScanResult(scanResult, scannedUrl)
        } else {
            Toast.makeText(this, "Scan result not available", Toast.LENGTH_SHORT).show()
            finish()
        }

        setupClickListeners()
    }

    private fun displayScanResult(result: ScanResult, url: String) {
        binding.tvScannedUrl.text = url
        binding.tvConfidence.text = "${result.confidence}%"
        binding.tvRiskLevel.text = result.riskLevel.toString()

        // Set color based on risk level
        val color = when (result.riskLevel) {
            RiskLevel.LOW -> Color.GREEN
            RiskLevel.MEDIUM -> Color.YELLOW
            RiskLevel.HIGH -> Color.rgb(255, 165, 0) // Orange
            RiskLevel.CRITICAL -> Color.RED
        }
        binding.tvRiskLevel.setTextColor(color)

        // Set safety status
        if (result.isSafe) {
            binding.tvSafetyStatus.text = "SAFE"
            binding.tvSafetyStatus.setTextColor(Color.GREEN)
            binding.ivStatusIcon.setImageResource(R.drawable.ic_safe)
        } else {
            binding.tvSafetyStatus.text = "UNSAFE"
            binding.tvSafetyStatus.setTextColor(Color.RED)
            binding.ivStatusIcon.setImageResource(R.drawable.ic_unsafe)
        }

        // Display threats
        val threatsText = if (result.threats.isNotEmpty()) {
            result.threats.joinToString("\n• ", "• ")
        } else {
            "No specific threats detected"
        }
        binding.tvThreats.text = threatsText

        // Display recommendations
        val recommendationsText = result.recommendations.joinToString("\n• ", "• ")
        binding.tvRecommendations.text = recommendationsText
    }

    private fun setupClickListeners() {
        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnShareReport.setOnClickListener {
            shareScanReport()
        }
    }

    private fun shareScanReport() {
        val scanResult = intent.getSerializableExtra("SCAN_RESULT") as? ScanResult
        val scannedUrl = intent.getStringExtra("SCANNED_URL") ?: "Unknown URL"

        val shareText = buildString {
            append("Phishing Detection Report\n")
            append("URL: $scannedUrl\n")
            scanResult?.let {
                append("Safety Status: ${if (it.isSafe) "SAFE" else "UNSAFE"}\n")
                append("Confidence: ${it.confidence}%\n")
                append("Risk Level: ${it.riskLevel}\n")
                append("Threats Found:\n")
                it.threats.forEach { threat -> append("• $threat\n") }
            }
        }

        val shareIntent = Intent().apply {
            action = Intent.ACTION_SEND
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
            putExtra(Intent.EXTRA_SUBJECT, "Phishing Scan Report")
        }

        startActivity(Intent.createChooser(shareIntent, "Share Scan Report"))
    }
}