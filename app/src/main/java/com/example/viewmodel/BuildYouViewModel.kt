package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AccessRequestEntity
import com.example.data.local.AppDatabase
import com.example.data.local.BuildYouRepository
import com.example.data.local.IdeaEntity
import com.example.data.local.MessageEntity
import com.example.data.local.NdaSignatureEntity
import com.example.data.model.UserRole
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BuildYouViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: BuildYouRepository

    init {
        val dao = AppDatabase.getDatabase(application).buildYouDao()
        repository = BuildYouRepository(dao)
        viewModelScope.launch {
            repository.seedSampleDataIfEmpty()
        }
    }

    // Role & Current User Persona
    private val _activeRole = MutableStateFlow(UserRole.INVESTOR)
    val activeRole: StateFlow<UserRole> = _activeRole.asStateFlow()

    private val _userEmail = MutableStateFlow("john.investor@venture.com")
    val userEmail: StateFlow<String> = _userEmail.asStateFlow()

    private val _userName = MutableStateFlow("John Vance (Partner, Apex Capital)")
    val userName: StateFlow<String> = _userName.asStateFlow()

    // Navigation & Screen selection
    private val _selectedTab = MutableStateFlow(0) // 0: Explore, 1: Access & NDAs, 2: Ecosystem Matchboard, 3: IP Protection Guide, 4: Private Chat
    val selectedTab: StateFlow<Int> = _selectedTab.asStateFlow()

    private val _selectedIdeaId = MutableStateFlow<Long?>(null)
    val selectedIdeaId: StateFlow<Long?> = _selectedIdeaId.asStateFlow()

    // Search & Filter
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedIndustry = MutableStateFlow<String?>(null)
    val selectedIndustry: StateFlow<String?> = _selectedIndustry.asStateFlow()

    // UI Dialog States
    val showCreateDialog = MutableStateFlow(false)
    val showNdaDialogForIdeaId = MutableStateFlow<Long?>(null)
    val showAccessRequestDialogForIdeaId = MutableStateFlow<Long?>(null)
    val showProofDialogForIdeaId = MutableStateFlow<Long?>(null)

    // Reactive Ideas List with Search & Industry Filter
    val ideas: StateFlow<List<IdeaEntity>> = combine(
        repository.allIdeas,
        _searchQuery,
        _selectedIndustry
    ) { allIdeas, query, industry ->
        allIdeas.filter { idea ->
            val matchesQuery = query.isBlank() ||
                    idea.title.contains(query, ignoreCase = true) ||
                    idea.shortSummary.contains(query, ignoreCase = true) ||
                    idea.problemStatement.contains(query, ignoreCase = true) ||
                    idea.industry.contains(query, ignoreCase = true)

            val matchesIndustry = industry == null || idea.industry.equals(industry, ignoreCase = true)
            matchesQuery && matchesIndustry
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Current Selected Idea details
    val activeIdea: StateFlow<IdeaEntity?> = _selectedIdeaId.flatMapLatest { id ->
        if (id == null) flowOf(null)
        else repository.getIdeaById(id)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    // Access status for active idea & active user
    val activeIdeaAccessRequest = combine(_selectedIdeaId, _userEmail) { ideaId, email ->
        Pair(ideaId, email)
    }.map { (ideaId, email) ->
        if (ideaId == null) null
        else repository.getRequest(ideaId, email)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    val activeIdeaNdaSignature = combine(_selectedIdeaId, _userEmail) { ideaId, email ->
        Pair(ideaId, email)
    }.map { (ideaId, email) ->
        if (ideaId == null) null
        else repository.getNdaSignature(ideaId, email)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    // User's own access requests
    val myAccessRequests: StateFlow<List<AccessRequestEntity>> = _userEmail.flatMapLatest { email ->
        repository.getAccessRequestsByRequester(email)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // User's signed NDAs
    val mySignedNdas: StateFlow<List<NdaSignatureEntity>> = _userEmail.flatMapLatest { email ->
        repository.getNdaSignaturesByUser(email)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Creator's incoming requests for an idea
    val currentIdeaRequests: StateFlow<List<AccessRequestEntity>> = _selectedIdeaId.flatMapLatest { ideaId ->
        if (ideaId == null) flowOf(emptyList())
        else repository.getAccessRequestsForIdea(ideaId)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Chat messages for active idea
    val activeIdeaMessages: StateFlow<List<MessageEntity>> = _selectedIdeaId.flatMapLatest { ideaId ->
        if (ideaId == null) flowOf(emptyList())
        else repository.getMessagesForIdea(ideaId)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Actions
    fun selectRole(role: UserRole) {
        _activeRole.value = role
        when (role) {
            UserRole.FOUNDER -> {
                _userName.value = "Dr. Ananya Sharma (Founder)"
                _userEmail.value = "ananya@healthai.io"
            }
            UserRole.INVESTOR -> {
                _userName.value = "John Vance (Partner, Apex Capital)"
                _userEmail.value = "john.investor@venture.com"
            }
            UserRole.BUSINESS_ADVISOR -> {
                _userName.value = "Sarah Lin (Managing Director, Catalyst Advisory)"
                _userEmail.value = "sarah.lin@catalyst.org"
            }
            UserRole.DEVELOPER -> {
                _userName.value = "Alex Mercer (Senior Full-Stack Lead)"
                _userEmail.value = "alex.mercer@devcraft.io"
            }
            UserRole.INFLUENCER -> {
                _userName.value = "David Kim (Tech & Startup Creator)"
                _userEmail.value = "david.kim@techpulse.media"
            }
        }
    }

    fun selectTab(tabIndex: Int) {
        _selectedTab.value = tabIndex
    }

    fun selectIdea(ideaId: Long?) {
        _selectedIdeaId.value = ideaId
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setIndustryFilter(industry: String?) {
        if (_selectedIndustry.value == industry) {
            _selectedIndustry.value = null
        } else {
            _selectedIndustry.value = industry
        }
    }

    fun requestIdeaAccess(ideaId: Long, note: String) {
        viewModelScope.launch {
            repository.requestAccess(
                ideaId = ideaId,
                requesterName = _userName.value,
                requesterEmail = _userEmail.value,
                requesterRole = _activeRole.value.displayName,
                note = note.ifBlank { "Requesting permission to review complete business model & tech architecture." }
            )
            showAccessRequestDialogForIdeaId.value = null
        }
    }

    fun updateRequestStatus(requestId: Long, newStatus: String) {
        viewModelScope.launch {
            repository.updateRequestStatus(requestId, newStatus)
        }
    }

    fun signNda(ideaId: Long, signatureText: String) {
        viewModelScope.launch {
            repository.signNda(
                ideaId = ideaId,
                signerName = _userName.value,
                signerEmail = _userEmail.value,
                signatureText = signatureText
            )
            showNdaDialogForIdeaId.value = null
        }
    }

    fun createIdea(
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
    ) {
        viewModelScope.launch {
            val newId = repository.insertIdea(
                title = title,
                industry = industry,
                problemStatement = problemStatement,
                fundingRequired = fundingRequired,
                expectedMarket = expectedMarket,
                shortSummary = shortSummary,
                businessModel = businessModel,
                techArchitecture = techArchitecture,
                secretFeatures = secretFeatures,
                revenueStrategy = revenueStrategy,
                creatorName = _userName.value,
                creatorEmail = _userEmail.value,
                lookingForAdvisors = lookingForAdvisors,
                lookingForDevelopers = lookingForDevelopers,
                lookingForInfluencers = lookingForInfluencers
            )
            showCreateDialog.value = false
            selectIdea(newId)
        }
    }

    fun sendMessage(ideaId: Long, content: String) {
        if (content.isBlank()) return
        viewModelScope.launch {
            repository.sendMessage(
                ideaId = ideaId,
                senderName = _userName.value,
                senderEmail = _userEmail.value,
                senderRole = _activeRole.value.displayName,
                content = content
            )
        }
    }
}
