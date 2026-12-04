package com.example.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.ui.graphics.vector.ImageVector

enum class UserRole(
    val displayName: String,
    val subtitle: String,
    val icon: ImageVector
) {
    FOUNDER(
        displayName = "Idea Maker",
        subtitle = "Share concepts & request funding",
        icon = Icons.Default.Lightbulb
    ),
    INVESTOR(
        displayName = "Investor",
        subtitle = "Evaluate vetted, protected proposals",
        icon = Icons.AutoMirrored.Filled.TrendingUp
    ),
    BUSINESS_ADVISOR(
        displayName = "Business Advisor",
        subtitle = "Provide strategic & financial guidance",
        icon = Icons.Default.BusinessCenter
    ),
    DEVELOPER(
        displayName = "Programmer & Developer",
        subtitle = "Build apps & join early technical teams",
        icon = Icons.Default.Code
    ),
    INFLUENCER(
        displayName = "Influencer & Marketer",
        subtitle = "Promote startups to global audiences",
        icon = Icons.Default.Campaign
    )
}
