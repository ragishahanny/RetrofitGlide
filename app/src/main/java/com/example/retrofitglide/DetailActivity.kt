package com.example.retrofitglide

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val imgAvatar = findViewById<ImageView>(R.id.imgAvatar)
        val tvName = findViewById<TextView>(R.id.tvName)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)

        // Ambil data dari Intent
        val name = intent.getStringExtra(EXTRA_NAME)
        val email = intent.getStringExtra(EXTRA_EMAIL)
        val avatarUrl = intent.getStringExtra(EXTRA_AVATAR)

        // Set ke view
        tvName.text = name ?: "-"
        tvEmail.text = email ?: "-"

        // Glide untuk avatar ukuran besar
        Glide.with(this)
            .load(avatarUrl)
            .into(imgAvatar)
    }

    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_EMAIL = "extra_email"
        const val EXTRA_AVATAR = "extra_avatar"
    }
}
