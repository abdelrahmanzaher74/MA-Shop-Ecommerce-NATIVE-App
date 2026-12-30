package com.example.mashop.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mashop.Helper.keepClearOfSystemBars
import com.example.mashop.LoginActivity
import com.example.mashop.R
import com.example.mashop.databinding.ActivityProfileBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.keepClearOfSystemBars()
        loadUserProfileData()

        // 🟢 التصحيح هنا: استبدال CartActivity بـ MyOrdersActivity
        binding.myOrder.setOnClickListener {
            startActivity(Intent(this, MyOrdersActivity::class.java))
        }

        binding.myAdress.setOnClickListener { showComingSoon() }
        binding.Settings.setOnClickListener { showComingSoon() }
        binding.backBtn.setOnClickListener { finish() }

        binding.btnLogout.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            val intent = Intent(this, LoginActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            startActivity(intent)
            finish()
        }
    }

    private fun showComingSoon() {
        Toast.makeText(this, R.string.coming_soon, Toast.LENGTH_SHORT).show()
    }

    private fun loadUserProfileData() {
        val auth = FirebaseAuth.getInstance()
        val db = FirebaseFirestore.getInstance()
        val currentUser = auth.currentUser

        if (currentUser == null) {
            // زائر بدون حساب
            binding.userName.setText(R.string.guest)
            binding.userEmail.setText(R.string.guest_hint)
            binding.btnLogout.setText(R.string.sign_in)
        } else {
            binding.userName.text = currentUser.email?.substringBefore('@')
            binding.userEmail.text = currentUser.email
            val userId = currentUser.uid

            db.collection("users") // اسم المجموعة: "users"
                .document(userId)
                .get()
                .addOnSuccessListener { document ->
                    if (document != null && document.exists()) {

                        val userName = document.getString("username") // الحقل "username"
                        val userEmail = document.getString("email")   // الحقل "email"

                        if (userName != null) {
                            binding.userName.text = userName
                        }

                        if (userEmail != null) {
                            // تحديث الـ userEmail في شاشة البروفايل
                            binding.userEmail.text = userEmail
                            Log.d("ProfileData", "User Email Loaded: $userEmail")
                        } else {
                            Log.e("ProfileData", "Email field not found in document.")
                        }
                    } else {
                        Log.e("ProfileData", "User document not found.")
                    }
                }
                .addOnFailureListener { exception ->
                    Log.e("ProfileData", "Failed to load user data: $exception")
                }
        }
    }
}
