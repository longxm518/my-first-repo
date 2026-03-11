package com.example.meetingrecorder

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.meetingrecorder.databinding.ActivityMainBinding
import com.example.meetingrecorder.databinding.ItemMeetingBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch
import pub.devrel.easypermissions.AfterPermissionGranted
import pub.devrel.easypermissions.EasyPermissions
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var audioRecorder: AudioRecorder
    private lateinit var speechTranscriber: SpeechTranscriber
    private lateinit var meetingRepository: MeetingRepository
    private lateinit var meetingAdapter: MeetingAdapter

    private var mediaPlayer: MediaPlayer? = null
    private var currentMeeting: Meeting? = null
    private var recordingStartTime: Long = 0
    private var recordingFileName: String = ""

    private val audioPermissionRequest = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.values.all { it }
        if (!allGranted) {
            Toast.makeText(this, "需要录音权限才能使用", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initServices()
        setupRecyclerView()
        setupClickListeners()
        observeTranscription()
        loadMeetings()
    }

    private fun initServices() {
        audioRecorder = AudioRecorder(this)
        speechTranscriber = SpeechTranscriber(this)
        meetingRepository = MeetingRepository(this)
    }

    private fun setupRecyclerView() {
        meetingAdapter = MeetingAdapter(
            onItemClick = { meeting -> showMeetingDetails(meeting) },
            onDeleteClick = { meeting -> showDeleteConfirmDialog(meeting) },
            onPlayClick = { meeting -> playAudio(meeting) },
            onPauseClick = { pauseAudio() }
        )
        binding.recyclerViewMeetings.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = meetingAdapter
        }
    }

    private fun setupClickListeners() {
        binding.buttonStartRecording.setOnClickListener {
            if (checkAudioPermissions()) {
                startRecording()
            } else {
                requestAudioPermissions()
            }
        }

        binding.buttonStopRecording.setOnClickListener {
            stopRecording()
        }

        binding.buttonStartTranscription.setOnClickListener {
            if (checkAudioPermissions()) {
                startTranscription()
            } else {
                requestAudioPermissions()
            }
        }

        binding.buttonStopTranscription.setOnClickListener {
            stopTranscription()
        }

        binding.buttonSave.setOnClickListener {
            saveMeeting()
        }

        binding.buttonClear.setOnClickListener {
            clearAll()
        }
    }

    private fun observeTranscription() {
        lifecycleScope.launch {
            speechTranscriber.transcriptionText.collect { text ->
                binding.editTextTranscription.setText(text)
            }
        }

        lifecycleScope.launch {
            speechTranscriber.error.collect { error ->
                error?.let {
                    Toast.makeText(this@MainActivity, it, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun loadMeetings() {
        lifecycleScope.launch {
            meetingRepository.getAllMeetings().collect { meetings ->
                meetingAdapter.submitList(meetings)
            }
        }
    }

    private fun checkAudioPermissions(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestAudioPermissions() {
        audioPermissionRequest.launch(
            arrayOf(
                Manifest.permission.RECORD_AUDIO,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            )
        )
    }

    private fun startRecording() {
        if (audioRecorder.isRecording()) {
            Toast.makeText(this, "正在录音中...", Toast.LENGTH_SHORT).show()
            return
        }

        // 生成录音文件名
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.CHINA).format(Date())
        recordingFileName = "meeting_$timestamp"
        recordingStartTime = System.currentTimeMillis()

        if (audioRecorder.startRecording(recordingFileName)) {
            updateUIState(RecordingState.RECORDING)
            Toast.makeText(this, "开始录音", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "录音启动失败", Toast.LENGTH_SHORT).show()
        }
    }

    private fun stopRecording() {
        if (!audioRecorder.isRecording()) {
            Toast.makeText(this, "当前没有录音", Toast.LENGTH_SHORT).show()
            return
        }

        val duration = (System.currentTimeMillis() - recordingStartTime) / 1000
        val audioFile = audioRecorder.stopRecording()

        audioFile?.let {
            currentMeeting = Meeting(
                title = binding.editTextTitle.text.toString().ifEmpty { "未命名会议" },
                audioFilePath = it.absolutePath,
                duration = duration
            )
            binding.editTextTranscription.setText("")
            Toast.makeText(this, "录音已保存", Toast.LENGTH_SHORT).show()
        }

        updateUIState(RecordingState.IDLE)
    }

    private fun startTranscription() {
        if (speechTranscriber.isTranscribing.value) {
            Toast.makeText(this, "正在转写中...", Toast.LENGTH_SHORT).show()
            return
        }

        speechTranscriber.startTranscription()
        updateUIState(RecordingState.TRANSCRIBING)
        Toast.makeText(this, "开始语音转写", Toast.LENGTH_SHORT).show()
    }

    private fun stopTranscription() {
        speechTranscriber.stopTranscription()
        updateUIState(RecordingState.IDLE)
        Toast.makeText(this, "转写已停止", Toast.LENGTH_SHORT).show()
    }

    private fun saveMeeting() {
        val title = binding.editTextTitle.text.toString()
        val transcription = binding.editTextTranscription.text.toString()
        val audioFile = currentMeeting?.audioFilePath

        if (audioFile == null || !File(audioFile).exists()) {
            Toast.makeText(this, "请先录音", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            try {
                val meetingId = meetingRepository.saveMeeting(
                    title = title.ifEmpty { "未命名会议" },
                    audioFilePath = audioFile,
                    transcription = transcription,
                    duration = currentMeeting?.duration ?: 0
                )
                Toast.makeText(this@MainActivity, "会议已保存", Toast.LENGTH_SHORT).show()
                clearAll()
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "保存失败: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun clearAll() {
        binding.editTextTitle.setText("")
        binding.editTextTranscription.setText("")
        currentMeeting = null
        speechTranscriber.clearTranscription()
        updateUIState(RecordingState.IDLE)
    }

    private fun showMeetingDetails(meeting: Meeting) {
        val dialogView = layoutInflater.inflate(android.R.layout.select_dialog_item, null) as TextView
        dialogView.text = buildString {
            append("标题: ${meeting.title}\n")
            append("时间: ${meeting.getFormattedDate()}\n")
            append("时长: ${meeting.getFormattedDuration()}\n")
            append("转写:\n${meeting.transcription}")
            if (meeting.summary.isNotEmpty()) {
                append("\n\n摘要:\n${meeting.summary}")
            }
        }

        AlertDialog.Builder(this)
            .setTitle("会议详情")
            .setView(dialogView)
            .setPositiveButton("编辑摘要") { _, _ ->
                showEditSummaryDialog(meeting)
            }
            .setNegativeButton("关闭", null)
            .show()
    }

    private fun showEditSummaryDialog(meeting: Meeting) {
        val editText = EditText(this).apply {
            setText(meeting.summary)
            hint = "输入会议摘要"
            minHeight = 200
        }

        MaterialAlertDialogBuilder(this)
            .setTitle("编辑摘要")
            .setView(editText)
            .setPositiveButton("保存") { _, _ ->
                val summary = editText.text.toString()
                lifecycleScope.launch {
                    meetingRepository.updateSummary(meeting.id, summary)
                    Toast.makeText(this@MainActivity, "摘要已更新", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("取消", null)
            .show()
    }

    private fun showDeleteConfirmDialog(meeting: Meeting) {
        MaterialAlertDialogBuilder(this)
            .setTitle("确认删除")
            .setMessage("确定要删除这条会议记录吗？")
            .setPositiveButton("删除") { _, _ ->
                deleteMeeting(meeting)
            }
            .setNegativeButton("取消", null)
            .show()
    }

    private fun deleteMeeting(meeting: Meeting) {
        lifecycleScope.launch {
            try {
                // 删除音频文件
                File(meeting.audioFilePath).delete()
                // 删除数据库记录
                meetingRepository.deleteMeeting(meeting)
                Toast.makeText(this@MainActivity, "已删除", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "删除失败: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun playAudio(meeting: Meeting) {
        try {
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer().apply {
                setDataSource(meeting.audioFilePath)
                prepare()
                start()
                Toast.makeText(this@MainActivity, "开始播放", Toast.LENGTH_SHORT).show()
            }
            meetingAdapter.updatePlayingMeeting(meeting.id)
        } catch (e: Exception) {
            Toast.makeText(this, "播放失败: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun pauseAudio() {
        mediaPlayer?.apply {
            if (isPlaying) {
                pause()
                Toast.makeText(this@MainActivity, "暂停播放", Toast.LENGTH_SHORT).show()
            }
        }
        meetingAdapter.updatePlayingMeeting(null)
    }

    private fun updateUIState(state: RecordingState) {
        when (state) {
            RecordingState.IDLE -> {
                binding.buttonStartRecording.isEnabled = true
                binding.buttonStopRecording.isEnabled = false
                binding.buttonStartTranscription.isEnabled = true
                binding.buttonStopTranscription.isEnabled = false
            }
            RecordingState.RECORDING -> {
                binding.buttonStartRecording.isEnabled = false
                binding.buttonStopRecording.isEnabled = true
                binding.buttonStartTranscription.isEnabled = false
                binding.buttonStopTranscription.isEnabled = false
            }
            RecordingState.TRANSCRIBING -> {
                binding.buttonStartRecording.isEnabled = false
                binding.buttonStopRecording.isEnabled = false
                binding.buttonStartTranscription.isEnabled = false
                binding.buttonStopTranscription.isEnabled = true
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        speechTranscriber.release()
        if (audioRecorder.isRecording()) {
            audioRecorder.stopRecording()
        }
    }

    enum class RecordingState {
        IDLE, RECORDING, TRANSCRIBING
    }

    inner class MeetingAdapter(
        private val onItemClick: (Meeting) -> Unit,
        private val onDeleteClick: (Meeting) -> Unit,
        private val onPlayClick: (Meeting) -> Unit,
        private val onPauseClick: () -> Unit
    ) : ListAdapter<Meeting, MeetingAdapter.MeetingViewHolder>(MeetingDiffCallback()) {

        private var playingMeetingId: Long? = null

        fun updatePlayingMeeting(meetingId: Long?) {
            playingMeetingId = meetingId
            notifyDataSetChanged()
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MeetingViewHolder {
            val binding = ItemMeetingBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            return MeetingViewHolder(binding)
        }

        override fun onBindViewHolder(holder: MeetingViewHolder, position: Int) {
            val meeting = getItem(position)
            holder.bind(meeting)
        }

        inner class MeetingViewHolder(private val binding: ItemMeetingBinding) :
            RecyclerView.ViewHolder(binding.root) {

            fun bind(meeting: Meeting) {
                binding.apply {
                    textViewTitle.text = meeting.title
                    textViewDate.text = meeting.getFormattedDate()
                    textViewDuration.text = meeting.getFormattedDuration()
                    textViewPreview.text = meeting.transcription.take(50) + if (meeting.transcription.length > 50) "..." else ""

                    root.setOnClickListener { onItemClick(meeting) }

                    buttonDelete.setOnClickListener { onDeleteClick(meeting) }

                    val isPlaying = playingMeetingId == meeting.id
                    if (isPlaying) {
                        buttonPlay.setImageResource(android.R.drawable.ic_media_pause)
                        buttonPlay.setOnClickListener { onPauseClick() }
                    } else {
                        buttonPlay.setImageResource(android.R.drawable.ic_media_play)
                        buttonPlay.setOnClickListener { onPlayClick(meeting) }
                    }
                }
            }
        }
    }

    class MeetingDiffCallback : DiffUtil.ItemCallback<Meeting>() {
        override fun areItemsTheSame(oldItem: Meeting, newItem: Meeting): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Meeting, newItem: Meeting): Boolean {
            return oldItem == newItem
        }
    }
}
