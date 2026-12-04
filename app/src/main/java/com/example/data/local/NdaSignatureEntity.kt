package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "nda_signatures")
data class NdaSignatureEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val ideaId: Long,
    val signerName: String,
    val signerEmail: String,
    val signatureText: String,
    val viewerId: String, // e.g. "INV-48391"
    val signedAtTimestamp: Long = System.currentTimeMillis(),
    val verificationHash: String
)
