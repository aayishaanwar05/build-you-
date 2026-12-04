package com.example.com

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.CreateIdeaDialog
import com.example.ui.components.NdaSigningDialog
import com.example.ui.components.RoleSelectorBar
import com.example.ui.screens.AccessManagementScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.IdeaDetailScreen
import com.example.ui.screens.IpProtectionGuideScreen
import com.example.ui.screens.MatchboardScreen
import com.example.ui.theme.BuildYouTheme
import com.example.viewmodel.BuildYouViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BuildYouTheme {
                BuildYouApp()
            }
        }
    }
}

@Composable
fun BuildYouApp(viewModel: BuildYouViewModel = viewModel()) {
    val activeRole by viewModel.activeRole.collectAsState()
    val activeUserName by viewModel.userName.collectAsState()
    val activeUserEmail by viewModel.userEmail.collectAsState()
    val selectedTab by viewModel.selectedTab.collectAsState()
    val selectedIdeaId by viewModel.selectedIdeaId.collectAsState()

    val showCreateDialog by viewModel.showCreateDialog.collectAsState()
    val showNdaIdeaId by viewModel.showNdaDialogForIdeaId.collectAsState()
    val showAccessIdeaId by viewModel.showAccessRequestDialogForIdeaId.collectAsState()

    val activeIdea by viewModel.activeIdea.collectAsState()

    if (selectedIdeaId != null) {
        IdeaDetailScreen(
            viewModel = viewModel,
            onBack = { viewModel.selectIdea(null) }
        )
    } else {
        Scaffold(
            topBar = {
                RoleSelectorBar(
                    currentRole = activeRole,
                    userName = activeUserName,
                    onRoleSelected = { viewModel.selectRole(it) }
                )
            },
            bottomBar = {
                NavigationBar(modifier = Modifier.testTag("bottom_nav")) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { viewModel.selectTab(0) },
                        icon = { Icon(Icons.Default.CompassCalibration, contentDescription = null) },
                        label = { Text("Explore") },
                        modifier = Modifier.testTag("nav_explore")
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { viewModel.selectTab(1) },
                        icon = { Icon(Icons.Default.Shield, contentDescription = null) },
                        label = { Text("Access & NDAs") },
                        modifier = Modifier.testTag("nav_access")
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { viewModel.selectTab(2) },
                        icon = { Icon(Icons.Default.Handshake, contentDescription = null) },
                        label = { Text("Matchboard") },
                        modifier = Modifier.testTag("nav_matchboard")
                    )
                    NavigationBarItem(
                        selected = selectedTab == 3,
                        onClick = { viewModel.selectTab(3) },
                        icon = { Icon(Icons.Default.Security, contentDescription = null) },
                        label = { Text("IP Guardrails") },
                        modifier = Modifier.testTag("nav_guardrails")
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (selectedTab) {
                    0 -> ExploreScreen(viewModel = viewModel, onSelectIdea = { viewModel.selectIdea(it) })
                    1 -> AccessManagementScreen(viewModel = viewModel, onSelectIdea = { viewModel.selectIdea(it) })
                    2 -> MatchboardScreen(viewModel = viewModel, onSelectIdea = { viewModel.selectIdea(it) })
                    3 -> IpProtectionGuideScreen()
                }
            }
        }
    }

    // Modal Dialogs
    if (showCreateDialog) {
        CreateIdeaDialog(
            onDismiss = { viewModel.showCreateDialog.value = false },
            onSubmit = { title, industry, problem, funding, market, summary, model, tech, secret, revenue, adv, dev, inf ->
                viewModel.createIdea(
                    title = title,
                    industry = industry,
                    problemStatement = problem,
                    fundingRequired = funding,
                    expectedMarket = market,
                    shortSummary = summary,
                    businessModel = model,
                    techArchitecture = tech,
                    secretFeatures = secret,
                    revenueStrategy = revenue,
                    lookingForAdvisors = adv,
                    lookingForDevelopers = dev,
                    lookingForInfluencers = inf
                )
            }
        )
    }

    if (showNdaIdeaId != null) {
        val ideaTitle = activeIdea?.title ?: "Selected Startup Proposal"
        val creatorName = activeIdea?.creatorName ?: "Founder"
        NdaSigningDialog(
            ideaTitle = ideaTitle,
            creatorName = creatorName,
            signerName = activeUserName,
            signerEmail = activeUserEmail,
            onDismiss = { viewModel.showNdaDialogForIdeaId.value = null },
            onConfirmSign = { signature ->
                viewModel.signNda(showNdaIdeaId!!, signature)
            }
        )
    }

    if (showAccessIdeaId != null) {
        RequestAccessDialog(
            onDismiss = { viewModel.showAccessRequestDialogForIdeaId.value = null },
            onConfirm = { note ->
                viewModel.requestIdeaAccess(showAccessIdeaId!!, note)
            }
        )
    }
}

@Composable
fun RequestAccessDialog(
    onDismiss: () -> Unit,
    onConfirm: (note: String) -> Unit
) {
    var note by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Request Evaluation Access",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column {
                Text(
                    text = "Request creator approval to evaluate Stage 2 proprietary business model and technical architecture under NDA.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Note to Creator (Optional)") },
                    placeholder = { Text("e.g. Apex Capital interested in lead seed participation...") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(note) },
                modifier = Modifier.testTag("submit_request_access_btn")
            ) {
                Icon(Icons.Default.Lock, contentDescription = null)
                Text(" Send Request", modifier = Modifier.padding(start = 4.dp))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
