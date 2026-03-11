package com.example.meetingrecorder

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface MeetingDao {

    @Query("SELECT * FROM meetings ORDER BY date DESC")
    fun getAllMeetings(): Flow<List<Meeting>>

    @Query("SELECT * FROM meetings ORDER BY date DESC")
    suspend fun getAllMeetingsList(): List<Meeting>

    @Query("SELECT * FROM meetings WHERE id = :meetingId")
    suspend fun getMeetingById(meetingId: Long): Meeting?

    @Query("SELECT * FROM meetings WHERE id = :meetingId")
    fun getMeetingByIdFlow(meetingId: Long): Flow<Meeting?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeeting(meeting: Meeting): Long

    @Update
    suspend fun updateMeeting(meeting: Meeting)

    @Delete
    suspend fun deleteMeeting(meeting: Meeting)

    @Query("DELETE FROM meetings WHERE id = :meetingId")
    suspend fun deleteMeetingById(meetingId: Long)

    @Query("DELETE FROM meetings")
    suspend fun deleteAllMeetings()

    @Query("SELECT * FROM meetings WHERE title LIKE '%' || :query || '%' OR transcription LIKE '%' || :query || '%'")
    fun searchMeetings(query: String): Flow<List<Meeting>>
}
