package com.example.mashop

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mashop.activity.MainActivity
import com.example.mashop.databinding.ActivitySplashBinding
import com.google.firebase.auth.FirebaseAuth

class SplashScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // المستخدم المسجل يدخل على المتجر على طول
        if (FirebaseAuth.getInstance().currentUser?.isEmailVerified == true) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }
        val binding = ActivitySplashBinding.inflate(layoutInflater)
        // The dark color is only used on old versions, where the bar icons are always white
        val light = SystemBarStyle.light(Color.TRANSPARENT, Color.argb(0x80, 0x1b, 0x1b, 0x1b))
        enableEdgeToEdge(light, light)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.statrBtn.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()

        }


    }
}