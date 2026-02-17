package com.example.multimedia

import android.Manifest
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.os.Bundle
import android.os.Environment
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import java.io.File

class AudioActivity : AppCompatActivity() {

    private lateinit var recordButton: Button
    private lateinit var stopRecordButton: Button
    private lateinit var audioListView: ListView

    private var mediaRecorder: MediaRecorder? = null
    private var mediaPlayer: MediaPlayer? = null
    private var audioFile: File? = null
    private val audioFiles = mutableListOf<File>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_audio)

        recordButton = findViewById(R.id.recordButton)
        stopRecordButton = findViewById(R.id.stopRecordButton)
        audioListView = findViewById(R.id.audioListView)

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.RECORD_AUDIO), 0)
        }

        recordButton.setOnClickListener {
            startRecording()
        }

        stopRecordButton.setOnClickListener {
            stopRecording()
        }

        loadAudioFiles()
    }

    private fun startRecording() {
        val fileName = "audio_${System.currentTimeMillis()}.3gp"
        audioFile = File(getExternalFilesDir(Environment.DIRECTORY_MUSIC), fileName)

        mediaRecorder = MediaRecorder().apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP)
            setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB)
            setOutputFile(audioFile?.absolutePath)
            prepare()
            start()
        }
    }

    private fun stopRecording() {
        mediaRecorder?.apply {
            stop()
            release()
        }
        mediaRecorder = null
        loadAudioFiles()
    }

    private fun loadAudioFiles() {
        audioFiles.clear()
        val musicDir = getExternalFilesDir(Environment.DIRECTORY_MUSIC)
        musicDir?.listFiles()?.let {
            for (file in it) {
                if (file.extension == "3gp") {
                    audioFiles.add(file)
                }
            }
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, audioFiles.map { it.name })
        audioListView.adapter = adapter

        audioListView.setOnItemClickListener { _, _, position, _ ->
            playAudio(audioFiles[position])
        }
    }

    private fun playAudio(file: File) {
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer().apply {
            setDataSource(file.absolutePath)
            prepare()
            start()
        }
        Toast.makeText(this, "Playing ${file.name}", Toast.LENGTH_SHORT).show()
    }

    override fun onStop() {
        super.onStop()
        mediaRecorder?.release()
        mediaRecorder = null
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
