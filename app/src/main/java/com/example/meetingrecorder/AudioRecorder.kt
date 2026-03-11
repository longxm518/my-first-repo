package com.example.meetingrecorder

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import java.io.File
import java.io.IOException

class AudioRecorder(private val context: Context) {

    private var mediaRecorder: MediaRecorder? = null
    private var isRecording = false
    private var currentRecordingFile: File? = null

    fun startRecording(fileName: String): Boolean {
        if (isRecording) return false

        try {
            // 创建录音文件
            val recordingsDir = File(context.getExternalFilesDir(null), "recordings")
            if (!recordingsDir.exists()) {
                recordingsDir.mkdirs()
            }

            currentRecordingFile = File(recordingsDir, "$fileName.3gp")

            mediaRecorder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(context)
            } else {
                @Suppress("DEPRECATION")
                MediaRecorder()
            }.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP)
                setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB)
                setOutputFile(currentRecordingFile?.absolutePath)

                prepare()
                start()
            }

            isRecording = true
            return true
        } catch (e: IOException) {
            e.printStackTrace()
            return false
        }
    }

    fun stopRecording(): File? {
        if (!isRecording) return null

        try {
            mediaRecorder?.apply {
                stop()
                release()
            }
            isRecording = false
            mediaRecorder = null
            return currentRecordingFile
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    fun isRecording(): Boolean = isRecording

    fun cancelRecording() {
        if (isRecording) {
            try {
                mediaRecorder?.apply {
                    stop()
                    release()
                }
                currentRecordingFile?.delete()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                isRecording = false
                mediaRecorder = null
                currentRecordingFile = null
            }
        }
    }
}
