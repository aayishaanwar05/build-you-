package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "access_requests")
data class AccessRequestEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val ideaId: Long,
    val requesterName: String,
    val requesterEmail: String,
    val requesterRole: String,
    val status: String, // PENDING, APPROVED, REJECTED, MEETING_REQUESTED
    val note: String,
    val requestedAt: Long = System.currentTimeMillis()
)
