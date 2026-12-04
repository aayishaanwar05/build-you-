package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BuildYouDao {

    // Ideas Queries
    @Query("SELECT * FROM ideas ORDER BY createdAtTimestamp DESC")
    fun getAllIdeas(): Flow<List<IdeaEntity>>

    @Query("SELECT * FROM ideas WHERE id = :ideaId")
    fun getIdeaById(ideaId: Long): Flow<IdeaEntity?>

    @Query("SELECT * FROM ideas WHERE id = :ideaId")
    suspend fun getIdeaByIdSync(ideaId: Long): IdeaEntity?

    @Query("SELECT * FROM ideas WHERE creatorEmail = :email ORDER BY createdAtTimestamp DESC")
    fun getIdeasByCreator(email: String): Flow<List<IdeaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIdea(idea: IdeaEntity): Long

    // Access Requests Queries
    @Query("SELECT * FROM access_requests WHERE ideaId = :ideaId ORDER BY requestedAt DESC")
    fun getAccessRequestsForIdea(ideaId: Long): Flow<List<AccessRequestEntity>>

    @Query("SELECT * FROM access_requests WHERE requesterEmail = :email ORDER BY requestedAt DESC")
    fun getAccessRequestsByRequester(email: String): Flow<List<AccessRequestEntity>>

    @Query("SELECT * FROM access_requests WHERE ideaId = :ideaId AND requesterEmail = :email LIMIT 1")
    suspend fun getRequest(ideaId: Long, email: String): AccessRequestEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAccessRequest(request: AccessRequestEntity): Long

    @Query("UPDATE access_requests SET status = :status WHERE id = :requestId")
    suspend fun updateRequestStatus(requestId: Long, status: String)

    // NDA Signatures Queries
    @Query("SELECT * FROM nda_signatures WHERE ideaId = :ideaId AND signerEmail = :email LIMIT 1")
    suspend fun getNdaSignature(ideaId: Long, email: String): NdaSignatureEntity?

    @Query("SELECT * FROM nda_signatures WHERE signerEmail = :email ORDER BY signedAtTimestamp DESC")
    fun getNdaSignaturesByUser(email: String): Flow<List<NdaSignatureEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNdaSignature(signature: NdaSignatureEntity): Long

    // Messages Queries
    @Query("SELECT * FROM messages WHERE ideaId = :ideaId ORDER BY timestamp ASC")
    fun getMessagesForIdea(ideaId: Long): Flow<List<MessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: MessageEntity): Long
}
