package com.example.multimedia

import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import androidx.appcompat.app.AppCompatActivity
import com.example.multimedia.databinding.ActivityImageSliderBinding

class ImageSliderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityImageSliderBinding
    private val imageList = mutableListOf<Uri>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityImageSliderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadImages()

        val newImageUri = intent.getStringExtra("imageUri")?.let { Uri.parse(it) }

        val adapter = ImageSliderAdapter(imageList)
        binding.viewPager.adapter = adapter

        if (newImageUri != null) {
            val position = imageList.indexOf(newImageUri)
            if (position != -1) {
                binding.viewPager.setCurrentItem(position, false)
            }
        }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun loadImages() {
        val projection = arrayOf(MediaStore.Images.Media._ID)
        val sortOrder = "${MediaStore.Images.Media.DATE_ADDED} DESC"

        contentResolver.query(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            projection,
            null,
            null,
            sortOrder
        )?.use { cursor ->
            val idColumn = cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID)
            while (cursor.moveToNext()) {
                val id = cursor.getLong(idColumn)
                val contentUri = Uri.withAppendedPath(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                    id.toString()
                )
                imageList.add(contentUri)
            }
        }
    }
}