package com.example.a23012011020_assignment_1

import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.a23012011020_assignment_1.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val urlValidator = UrlValidator()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        setClickListeners()
    }

    private fun setupUI() {
        supportActionBar?.title = "Phishing Detector"
    }

    private fun setClickListeners() {
        binding.btnScanUrl.setOnClickListener {
            val url = binding.etUrlInput.text.toString().trim()
            if (url.isNotEmpty()) {
                scanUrl(url)
            } else {
                Toast.makeText(this, "Please enter a URL", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnEducational.setOnClickListener {
            startActivity(Intent(this, EducationalActivity::class.java))
        }

        binding.btnQuickScan.setOnClickListener {
            checkClipboardForPhishing()
        }
    }

    private fun scanUrl(url: String) {
        binding.progressBar.visibility = android.view.View.VISIBLE

        // Use lifecycleScope which is automatically managed by Android
        lifecycleScope.launch {
            val result = performUrlAnalysis(url)
            binding.progressBar.visibility = android.view.View.GONE

            val intent = Intent(this@MainActivity, ScanResultActivity::class.java).apply {
                putExtra("SCAN_RESULT", result)
                putExtra("SCANNED_URL", url)
            }
            startActivity(intent)
        }
    }

    private suspend fun performUrlAnalysis(url: String): ScanResult {
        return urlValidator.analyzeUrl(url)
    }

    private fun checkClipboardForPhishing() {
        try {
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clipData = clipboard.primaryClip
            clipData?.let {
                if (it.itemCount > 0) {
                    val text = it.getItemAt(0).text.toString()
                    if (text.contains("http") || text.contains("www")) {
                        binding.etUrlInput.setText(text)
                        Toast.makeText(this, "URL found in clipboard", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Cannot access clipboard", Toast.LENGTH_SHORT).show()
        }
    }

    // No need for onDestroy with lifecycleScope - it's automatically managed
}
