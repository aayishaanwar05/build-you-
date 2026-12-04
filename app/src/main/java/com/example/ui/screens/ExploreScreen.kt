package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.IdeaEntity
import com.example.data.model.UserRole
import com.example.ui.components.TwoStageIdeaCard
import com.example.viewmodel.BuildYouViewModel

@Composable
fun ExploreScreen(
    viewModel: BuildYouViewModel,
    onSelectIdea: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val ideas by viewModel.ideas.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedIndustry by viewModel.selectedIndustry.collectAsState()
    val activeRole by viewModel.activeRole.collectAsState()
    val activeUserEmail by viewModel.userEmail.collectAsState()

    val myRequests by viewModel.myAccessRequests.collectAsState()
    val mySignedNdas by viewModel.mySignedNdas.collectAsState()

    val industries = listOf("All", "HealthTech & AI", "FinTech", "CleanTech & Agritech", "EdTech")

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            // Header Hero Banner
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Shield,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(24.dp)
                            )
                            Text(
                                text = " Two-Stage Idea Reveal Protocol",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Browse Stage 1 public summaries safely. Secret business models & tech stacks are protected behind Creator Approval + Digital NDAs.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Search Bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.updateSearchQuery(it) },
                    placeholder = { Text("Search ideas, problems, funding...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear search")
                            }
                        }
                    },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("explore_search_input")
                )
            }

            // Industry Filter Chips
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(industries) { industry ->
                        val isSelected = (industry == "All" && selectedIndustry == null) || (industry == selectedIndustry)
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .clickable {
                                    if (industry == "All") viewModel.setIndustryFilter(null)
                                    else viewModel.setIndustryFilter(industry)
                                }
                        ) {
                            Text(
                                text = industry,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }

            // Ideas List
            if (ideas.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.FilterList,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "No proposals matched your criteria.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(ideas, key = { it.id }) { idea ->
                    val request = myRequests.find { it.ideaId == idea.id }
                    val signedNda = mySignedNdas.find { it.ideaId == idea.id }
                    val isCreator = idea.creatorEmail.equals(activeUserEmail, ignoreCase = true)

                    TwoStageIdeaCard(
                        title = idea.title,
                        industry = idea.industry,
                        fundingRequired = idea.fundingRequired,
                        shortSummary = idea.shortSummary,
                        problemStatement = idea.problemStatement,
                        creatorName = idea.creatorName,
                        sha256Hash = idea.sha256Hash,
                        createdTimestamp = idea.createdAtTimestamp,
                        accessStatus = request?.status,
                        hasSignedNda = signedNda != null,
                        isCreator = isCreator,
                        onClickCard = { onSelectIdea(idea.id) },
                        onRequestAccess = { viewModel.showAccessRequestDialogForIdeaId.value = idea.id },
                        onSignNda = { viewModel.showNdaDialogForIdeaId.value = idea.id }
                    )
                }
            }
        }

        // Floating Action Button for Idea Makers / Founders
        if (activeRole == UserRole.FOUNDER) {
            ExtendedFloatingActionButton(
                onClick = { viewModel.showCreateDialog.value = true },
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Submit Idea") },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(20.dp)
                    .testTag("fab_create_idea")
            )
        }
    }
}
