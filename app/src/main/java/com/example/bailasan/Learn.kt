package com.example.bailasan

import android.net.Uri
import android.os.Bundle
import android.widget.MediaController
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity

class Learn : AppCompatActivity() {

    private lateinit var videoView: VideoView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.learn)

        // تشغيل الفيديو
        setupVideoPlayer()
    }

    private fun setupVideoPlayer() {
        videoView = findViewById(R.id.videoView)

        // إنشاء MediaController للتحكم بالفيديو
        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoView)
        videoView.setMediaController(mediaController)

        // تحديد مسار الفيديو (من مجلد raw أو رابط إنترنت)
        val videoUri = Uri.parse("android.resource://${packageName}/${R.raw.video}")
        videoView.setVideoURI(videoUri)
        videoView.start()
    }
}