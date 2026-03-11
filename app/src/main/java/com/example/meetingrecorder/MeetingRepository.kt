package com.example.meetingrecorder

import android.content.Context
import kotlinx.coroutines.flow.Flow

class MeetingRepository(context: Context) {

    private val meetingDao: MeetingDao = MeetingDatabase.getDatabase(context).meetingDao()

    fun getAllMeetings(): Flow<List<Meeting>> = meetingDao.getAllMeetings()

    suspend fun getAllMeetingsList(): List<Meeting> = meetingDao.getAllMeetingsList()

    suspend fun getMeetingById(meetingId: Long): Meeting? = meetingDao.getMeetingById(meetingId)

    fun getMeetingByIdFlow(meetingId: Long): Flow<Meeting?> = meetingDao.getMeetingByIdFlow(meetingId)

    suspend fun insertMeeting(meeting: Meeting): Long = meetingDao.insertMeeting(meeting)

    suspend fun updateMeeting(meeting: Meeting) = meetingDao.updateMeeting(meeting)

    suspend fun deleteMeeting(meeting: Meeting) = meetingDao.deleteMeeting(meeting)

    suspend fun deleteMeetingById(meetingId: Long) = meetingDao.deleteMeetingById(meetingId)

    suspend fun deleteAllMeetings() = meetingDao.deleteAllMeetings()

    fun searchMeetings(query: String): Flow<List<Meeting>> = meetingDao.searchMeetings(query)

    suspend fun saveMeeting(
        title: String,
        audioFilePath: String,
        transcription: String,
        duration: Long
    ): Long {
        val meeting = Meeting(
            title = title,
            audioFilePath = audioFilePath,
            transcription = transcription,
            duration = duration
        )
        return insertMeeting(meeting)
    }

    suspend fun updateTranscription(meetingId: Long, transcription: String) {
        val meeting = getMeetingById(meetingId)
        meeting?.let {
            val updatedMeeting = it.copy(transcription = transcription)
            updateMeeting(updatedMeeting)
        }
    }

    suspend fun updateSummary(meetingId: Long, summary: String) {
        val meeting = getMeetingById(meetingId)
        meeting?.let {
            val updatedMeeting = it.copy(summary = summary)
            updateMeeting(updatedMeeting)
        }
    }
}
