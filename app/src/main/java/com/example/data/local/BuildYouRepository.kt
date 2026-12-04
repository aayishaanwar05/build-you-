package com.example.data.local

import kotlinx.coroutines.flow.Flow
import java.security.MessageDigest

class BuildYouRepository(private val dao: BuildYouDao) {

    val allIdeas: Flow<List<IdeaEntity>> = dao.getAllIdeas()

    fun getIdeasByCreator(email: String): Flow<List<IdeaEntity>> = dao.getIdeasByCreator(email)

    fun getIdeaById(ideaId: Long): Flow<IdeaEntity?> = dao.getIdeaById(ideaId)

    suspend fun getIdeaByIdSync(ideaId: Long): IdeaEntity? = dao.getIdeaByIdSync(ideaId)

    suspend fun insertIdea(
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
        creatorName: String,
        creatorEmail: String,
        lookingForAdvisors: Boolean = true,
        lookingForDevelopers: Boolean = true,
        lookingForInfluencers: Boolean = true
    ): Long {
        val payload = "$title|$problemStatement|$businessModel|$secretFeatures|$creatorEmail"
        val hash = computeSha256(payload)
        val entity = IdeaEntity(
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
            creatorName = creatorName,
            creatorEmail = creatorEmail,
            sha256Hash = hash,
            lookingForAdvisors = lookingForAdvisors,
            lookingForDevelopers = lookingForDevelopers,
            lookingForInfluencers = lookingForInfluencers
        )
        return dao.insertIdea(entity)
    }

    // Access Requests
    fun getAccessRequestsForIdea(ideaId: Long): Flow<List<AccessRequestEntity>> =
        dao.getAccessRequestsForIdea(ideaId)

    fun getAccessRequestsByRequester(email: String): Flow<List<AccessRequestEntity>> =
        dao.getAccessRequestsByRequester(email)

    suspend fun requestAccess(
        ideaId: Long,
        requesterName: String,
        requesterEmail: String,
        requesterRole: String,
        note: String
    ): Long {
        val existing = dao.getRequest(ideaId, requesterEmail)
        if (existing != null) {
            return existing.id
        }
        val request = AccessRequestEntity(
            ideaId = ideaId,
            requesterName = requesterName,
            requesterEmail = requesterEmail,
            requesterRole = requesterRole,
            status = "PENDING",
            note = note
        )
        return dao.insertAccessRequest(request)
    }

    suspend fun updateRequestStatus(requestId: Long, newStatus: String) {
        dao.updateRequestStatus(requestId, newStatus)
    }

    suspend fun getRequest(ideaId: Long, email: String): AccessRequestEntity? {
        return dao.getRequest(ideaId, email)
    }

    // NDA Signatures
    suspend fun getNdaSignature(ideaId: Long, email: String): NdaSignatureEntity? {
        return dao.getNdaSignature(ideaId, email)
    }

    fun getNdaSignaturesByUser(email: String): Flow<List<NdaSignatureEntity>> =
        dao.getNdaSignaturesByUser(email)

    suspend fun signNda(
        ideaId: Long,
        signerName: String,
        signerEmail: String,
        signatureText: String
    ): Long {
        val viewerId = "INV-${(10000..99999).random()}"
        val verificationHash = computeSha256("$ideaId|$signerEmail|$signatureText|$viewerId")
        val entity = NdaSignatureEntity(
            ideaId = ideaId,
            signerName = signerName,
            signerEmail = signerEmail,
            signatureText = signatureText,
            viewerId = viewerId,
            verificationHash = verificationHash
        )
        return dao.insertNdaSignature(entity)
    }

    // Messages
    fun getMessagesForIdea(ideaId: Long): Flow<List<MessageEntity>> =
        dao.getMessagesForIdea(ideaId)

    suspend fun sendMessage(
        ideaId: Long,
        senderName: String,
        senderEmail: String,
        senderRole: String,
        content: String
    ): Long {
        val msg = MessageEntity(
            ideaId = ideaId,
            senderName = senderName,
            senderEmail = senderEmail,
            senderRole = senderRole,
            content = content
        )
        return dao.insertMessage(msg)
    }

    // Seed Data
    suspend fun seedSampleDataIfEmpty() {
        // We check if empty by running query
        // Since we can check through insert, let's check
        val existing = dao.getIdeaByIdSync(1L)
        if (existing == null) {
            val sampleIdeas = listOf(
                SampleIdea(
                    title = "Natively AI Rural Telehealth platform",
                    industry = "HealthTech & AI",
                    problemStatement = "600M+ rural patients lack immediate specialist access and speak localized regional dialects.",
                    fundingRequired = "$250,000",
                    expectedMarket = "Global Rural & Suburban Primary Health ($42B TAM)",
                    shortSummary = "An AI-powered diagnostic and triaging platform that connects rural patients with certified doctors in their native dialect.",
                    businessModel = "B2B SaaS to regional clinic networks + pay-per-consultation micro-transactions.",
                    techArchitecture = "Edge ML models on mobile devices + encrypted WebRTC video streaming with low bandwidth optimization.",
                    secretFeatures = "Proprietary offline-first acoustic respiratory analyzer and real-time dialect translation engine.",
                    revenueStrategy = "Tiered clinic licensing, government healthcare subsidies, and pharmaceutical trial data partnerships.",
                    creatorName = "Dr. Ananya Sharma",
                    creatorEmail = "ananya@healthai.io"
                ),
                SampleIdea(
                    title = "AgriChain Zero-Waste Marketplace",
                    industry = "CleanTech & Agritech",
                    problemStatement = "30% of harvested organic produce spoils before reaching urban markets due to fragmented logistics.",
                    fundingRequired = "$180,000",
                    expectedMarket = "Agri-Supply Logistics ($18B Regional Market)",
                    shortSummary = "Direct farmer-to-restaurant smart bidding platform with dynamic temperature-monitored cold storage matching.",
                    businessModel = "5% transaction fee on marketplace trades + premium cold storage fleet subscriptions.",
                    techArchitecture = "Solana eco-blockchain proof-of-freshness tracking with BLE temperature sensor integrations.",
                    secretFeatures = "Automated decay prediction via computer vision camera modules at aggregation hubs.",
                    revenueStrategy = "Logistics arbitrage margin, equipment leasing commission, and carbon credit monetization.",
                    creatorName = "Rajesh Kumar",
                    creatorEmail = "rajesh@agrichain.org"
                ),
                SampleIdea(
                    title = "FinShield Cross-Border Escrow",
                    industry = "FinTech",
                    problemStatement = "Global freelancers lose up to 12% in transfer fees and suffer 30-day payment disputes with international clients.",
                    fundingRequired = "$500,000",
                    expectedMarket = "Gig Economy Cross-Border Settlements ($120B TAM)",
                    shortSummary = "Zero-slippage algorithmic escrow platform with instant milestone releases for remote global teams.",
                    businessModel = "1.2% flat transfer fee + yield earned on multi-currency treasury reserves.",
                    techArchitecture = "Zero-Knowledge proofs (zk-SNARKs) for instant identity verification without data leakage.",
                    secretFeatures = "Smart milestone dispute resolver powered by decentralized peer juror staking.",
                    revenueStrategy = "Transaction volume spread, enterprise API integration licenses, and banking partner rebates.",
                    creatorName = "Elena Rostova",
                    creatorEmail = "elena@finshield.co"
                ),
                SampleIdea(
                    title = "EduLingua Interactive Voice Tutor",
                    industry = "EdTech",
                    problemStatement = "Students in non-English speaking regions struggle with oral fluency due to lack of conversational partners.",
                    fundingRequired = "$150,000",
                    expectedMarket = "Language Learning & Test Prep ($60B Market)",
                    shortSummary = "Real-time AI speech feedback engine tailored for accent neutralization and immersive interview practice.",
                    businessModel = "B2C monthly subscription ($9.99/mo) + B2B university test prep licensing.",
                    techArchitecture = "Low-latency streaming speech-to-text models integrated with fine-tuned LLM persona agents.",
                    secretFeatures = "Adaptive anxiety-reducing audio feedback loops and contextual culture dialect hints.",
                    revenueStrategy = "Freemium upsell, corporate employee training packages, and TOEFL/IELTS institutional bundles.",
                    creatorName = "Marcus Vance",
                    creatorEmail = "marcus@edulingua.app"
                )
            )

            for (sample in sampleIdeas) {
                insertIdea(
                    title = sample.title,
                    industry = sample.industry,
                    problemStatement = sample.problemStatement,
                    fundingRequired = sample.fundingRequired,
                    expectedMarket = sample.expectedMarket,
                    shortSummary = sample.shortSummary,
                    businessModel = sample.businessModel,
                    techArchitecture = sample.techArchitecture,
                    secretFeatures = sample.secretFeatures,
                    revenueStrategy = sample.revenueStrategy,
                    creatorName = sample.creatorName,
                    creatorEmail = sample.creatorEmail
                )
            }
        }
    }

    private fun computeSha256(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }.take(16).uppercase()
    }

    private data class SampleIdea(
        val title: String,
        val industry: String,
        val problemStatement: String,
        val fundingRequired: String,
        val expectedMarket: String,
        val shortSummary: String,
        val businessModel: String,
        val techArchitecture: String,
        val secretFeatures: String,
        val revenueStrategy: String,
        val creatorName: String,
        val creatorEmail: String
    )
}
