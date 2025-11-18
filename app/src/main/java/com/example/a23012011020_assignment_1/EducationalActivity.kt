package com.example.a23012011020_assignment_1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.a23012011106_assignment.databinding.ActivityEducationalBinding

class EducationalActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEducationalBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEducationalBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupEducationalContent()
    }

    private fun setupEducationalContent() {
        val tips = listOf(
            EducationalTip(
                "Check the URL carefully",
                "Phishing sites often use subtle misspellings of legitimate domains",
                R.drawable.ic_url_check
            ),
            EducationalTip(
                "Look for HTTPS",
                "Legitimate sites use HTTPS. Look for the lock icon in the address bar",
                R.drawable.ic_https
            ),
            EducationalTip(
                "Don't trust urgent messages",
                "Phishers often create false urgency to make you act without thinking",
                R.drawable.ic_urgent
            ),
            EducationalTip(
                "Verify sender email addresses",
                "Check the actual email address, not just the display name",
                R.drawable.ic_email
            ),
            EducationalTip(
                "Use two-factor authentication",
                "2FA provides an extra layer of security even if passwords are compromised",
                R.drawable.ic_2fa
            )
        )

        val adapter = EducationalTipsAdapter(tips)
        binding.rvEducationalTips.adapter = adapter
    }
}

data class EducationalTip(
    val title: String,
    val description: String,
    val iconRes: Int
)