package com.example.meetingrecorder

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Entity(tableName = "meetings")
@Parcelize
data class Meeting(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val date: Long = System.currentTimeMillis(),
    val audioFilePath: String,
    val transcription: String = "",
    val duration: Long = 0, // 秒
    val summary: String = ""
) : Parcelable {

    fun getFormattedDate(): String {
        val formatter = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA)
        return formatter.format(Date(date))
    }

    fun getFormattedDuration(): String {
        val minutes = duration / 60
        val seconds = duration % 60
        return String.format(Locale.CHINA, "%d:%02d", minutes, seconds)
    }
}
