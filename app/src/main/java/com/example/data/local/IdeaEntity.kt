package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ideas")
data class IdeaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val industry: String,
    val problemStatement: String,
    val fundingRequired: String,
    val expectedMarket: String,
    val shortSummary: String,
    // Stage 2 Secret / Protected Details
    val businessModel: String,
    val techArchitecture: String,
    val secretFeatures: String,
    val revenueStrategy: String,
    // Metadata & Proof
    val creatorName: String,
    val creatorEmail: String,
    val createdAtTimestamp: Long = System.currentTimeMillis(),
    val sha256Hash: String,
    val lookingForAdvisors: Boolean = true,
    val lookingForDevelopers: Boolean = true,
    val lookingForInfluencers: Boolean = true
)
