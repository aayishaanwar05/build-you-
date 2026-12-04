package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Water
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun IpProtectionGuideScreen(modifier: Modifier = Modifier) {
    val guardrails = listOf(
        GuardrailItem(
            option = "Option 1: Two-Stage Idea Reveal",
            description = "Public Stage 1 reveals problem statement and market size. Secret Stage 2 reveals business model, technical algorithms, and secret features only after creator permission.",
            icon = Icons.Default.Lock
        ),
        GuardrailItem(
            option = "Option 2: Digital Bilateral NDA",
            description = "Investors sign a legally binding e-NDA before viewing complete proposal details, creating electronic accountability under digital signature regulations.",
            icon = Icons.Default.Gavel
        ),
        GuardrailItem(
            option = "Option 3: Blur Sensitive Sections",
            description = "Unapproved viewers see blurred placeholder overlays on revenue streams, technical stack, and secret features until unlocked.",
            icon = Icons.Default.VisibilityOff
        ),
        GuardrailItem(
            option = "Option 4: Dynamic Watermarking",
            description = "Every unlocked page dynamically overlays a translucent diagonal watermark with the viewer's email, timestamp, and unique Viewer ID (e.g. INV-48391).",
            icon = Icons.Default.Water
        ),
        GuardrailItem(
            option = "Option 5: In-App Only Confidential View",
            description = "Proposals remain inside the protected container. Downloads, raw copy/paste, and printing are disabled to raise the effort required for leak attempts.",
            icon = Icons.Default.Security
        ),
        GuardrailItem(
            option = "Option 6: Creator Access Approval",
            description = "Founders maintain full sovereignty. When an investor requests access, the creator can accept, reject, or request a preliminary meeting first.",
            icon = Icons.Default.Shield
        ),
        GuardrailItem(
            option = "Option 8: SHA-256 Proof of Ownership",
            description = "Every submission automatically generates an immutable cryptographic SHA-256 hash stamp and timestamp log establishing prior creation evidence.",
            icon = Icons.Default.VerifiedUser
        ),
        GuardrailItem(
            option = "Option 9: Private In-App Conversation",
            description = "Encourages trust building via direct secure chat prior to opening confidential technical specifications.",
            icon = Icons.Default.Chat
        )
    )

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier.fillMaxSize()
    ) {
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Security,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(28.dp)
                        )
                        Text(
                            text = " Platform IP Protection Architecture",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "How Build You enables investors to evaluate startup concepts without letting them steal ideas.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        items(guardrails) { item ->
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = item.option,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = MaterialTheme.typography.bodySmall.lineHeight * 1.15f
                        )
                    }
                }
            }
        }
    }
}

private data class GuardrailItem(
    val option: String,
    val description: String,
    val icon: ImageVector
)
