package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

@Composable
fun CreateIdeaDialog(
    onDismiss: () -> Unit,
    onSubmit: (
        title: String,
        industry: String,
        problemStatement: String,
        fundingRequired: String,
        expectedMarket: String,
        shortSummary: String,
        businessModel: String,
        techArchitecture: String,
        secretFeatures: String,
        revenueStrategy: String,
        lookingForAdvisors: Boolean,
        lookingForDevelopers: Boolean,
        lookingForInfluencers: Boolean
    ) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var industry by remember { mutableStateOf("HealthTech & AI") }
    var problemStatement by remember { mutableStateOf("") }
    var fundingRequired by remember { mutableStateOf("$200,000") }
    var expectedMarket by remember { mutableStateOf("Global Suburban & Rural Clinics") }
    var shortSummary by remember { mutableStateOf("") }

    // Secret fields
    var businessModel by remember { mutableStateOf("") }
    var techArchitecture by remember { mutableStateOf("") }
    var secretFeatures by remember { mutableStateOf("") }
    var revenueStrategy by remember { mutableStateOf("") }

    var lookingForAdvisors by remember { mutableStateOf(true) }
    var lookingForDevelopers by remember { mutableStateOf(true) }
    var lookingForInfluencers by remember { mutableStateOf(true) }

    var errorMsg by remember { mutableStateOf<String?>(null) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Lightbulb,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(28.dp)
                    )
                    Column {
                        Text(
                            text = "Submit Protected Proposal",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Stage 1 Public Summary + Stage 2 Secret Details",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Stage 1 Header
                Text(
                    text = "STAGE 1: PUBLIC SUMMARY",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Idea Title *") },
                    placeholder = { Text("e.g. AI Dialect Telehealth Platform") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_title"),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = industry,
                    onValueChange = { industry = it },
                    label = { Text("Industry / Sector *") },
                    placeholder = { Text("e.g. HealthTech, FinTech, Agritech") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = shortSummary,
                    onValueChange = { shortSummary = it },
                    label = { Text("2-3 Line Elevator Pitch *") },
                    placeholder = { Text("Explain what the platform does without revealing the secret sauce...") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = problemStatement,
                    onValueChange = { problemStatement = it },
                    label = { Text("Problem Being Solved *") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = fundingRequired,
                        onValueChange = { fundingRequired = it },
                        label = { Text("Funding Needed") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = expectedMarket,
                        onValueChange = { expectedMarket = it },
                        label = { Text("Target Market") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Stage 2 Header
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = " STAGE 2: SECRET PROPRIETARY DETAILS",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = "Visible ONLY after Creator Approval + Digital NDA signing.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = businessModel,
                    onValueChange = { businessModel = it },
                    label = { Text("Business Model & Unit Economics") },
                    placeholder = { Text("e.g. B2B SaaS + 5% transaction commissions...") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = techArchitecture,
                    onValueChange = { techArchitecture = it },
                    label = { Text("Technical Architecture & Stack") },
                    placeholder = { Text("e.g. Edge ML speech models + WebRTC video engine...") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = secretFeatures,
                    onValueChange = { secretFeatures = it },
                    label = { Text("Secret Features & Secret Sauce") },
                    placeholder = { Text("e.g. Proprietary offline acoustic analyzer...") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "ECOSYSTEM MATCHBOARD NEEDS",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = lookingForAdvisors,
                        onCheckedChange = { lookingForAdvisors = it }
                    )
                    Text("Seeking Strategic Business Advisors", style = MaterialTheme.typography.bodyMedium)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = lookingForDevelopers,
                        onCheckedChange = { lookingForDevelopers = it }
                    )
                    Text("Seeking Lead Developers & Technical Co-founders", style = MaterialTheme.typography.bodyMedium)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = lookingForInfluencers,
                        onCheckedChange = { lookingForInfluencers = it }
                    )
                    Text("Seeking Growth Marketers & Influencers", style = MaterialTheme.typography.bodyMedium)
                }

                if (errorMsg != null) {
                    Text(
                        text = errorMsg!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Button(
                        onClick = {
                            if (title.isBlank() || shortSummary.isBlank() || problemStatement.isBlank()) {
                                errorMsg = "Please fill in title, summary, and problem statement."
                            } else {
                                onSubmit(
                                    title.trim(),
                                    industry.trim(),
                                    problemStatement.trim(),
                                    fundingRequired.trim().ifBlank { "$100,000" },
                                    expectedMarket.trim().ifBlank { "Global" },
                                    shortSummary.trim(),
                                    businessModel.trim().ifBlank { "Tiered subscription model." },
                                    techArchitecture.trim().ifBlank { "Cloud native architecture." },
                                    secretFeatures.trim().ifBlank { "Proprietary algorithmic engine." },
                                    revenueStrategy.trim().ifBlank { "Direct B2B sales and partnerships." },
                                    lookingForAdvisors,
                                    lookingForDevelopers,
                                    lookingForInfluencers
                                )
                            }
                        },
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .testTag("submit_idea_button")
                    ) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = null)
                        Text(" Publish Protected Proposal")
                    }
                }
            }
        }
    }
}
