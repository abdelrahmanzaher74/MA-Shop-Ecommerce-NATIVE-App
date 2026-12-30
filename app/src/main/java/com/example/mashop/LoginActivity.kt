package com.example.mashop

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mashop.activity.MainActivity
import com.example.mashop.databinding.ActivityLoginBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

lateinit var auth: FirebaseAuth

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityLoginBinding.inflate(layoutInflater)
        // The dark color is only used on old versions, where the bar icons are always white
        val light = SystemBarStyle.light(Color.TRANSPARENT, Color.argb(0x80, 0x1b, 0x1b, 0x1b))
        enableEdgeToEdge(light, light)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.singnupTxt.setOnClickListener {

            startActivity(Intent(this, SignupActivity::class.java))
            finish()
        }


        // الدخول كزائر: التسوق والطلب بدون حساب
        binding.guestBtn.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        auth = FirebaseAuth.getInstance()
        binding.logBtn.setOnClickListener {
            val email = binding.emailEt.text.toString().trim()
            val pass = binding.passEt.text.toString().trim()

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            //هنا بنبعت ل فاير بيز الاميل والباسورد وبنشوف هل العمليه نجحت ولا لا
            auth.signInWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = auth.currentUser  //بنخزن بيانات المستخدم
                    if (user != null && user.isEmailVerified) {
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()  //لو اليوزر عامل تاكيد للايميل والبيانات بتاعته اتبعتت فعلا هيخش علي ال category
                    } else { //لو مش عامل تاكيد هبعتله ياكد
                        user?.sendEmailVerification()
                        Toast.makeText(
                            this,
                            "Please verify your email first. We sent you a new link.",
                            Toast.LENGTH_LONG
                        ).show()
                        auth.signOut()
                    }
                } else { // لو حصل اي مشكله بنبعتله رساله بالمشكله اللي حصلت
                    Toast.makeText(
                        this,
                        "Login failed. Please check your email and password.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }

        }

        binding.forgetBtn.setOnClickListener {
            val email = binding.emailEt.text.toString().trim()

            if (email.isEmpty()) {
                binding.emailLy.error = "Please enter your email"
                return@setOnClickListener
            } else {
                binding.emailLy.error = null // remove error if fixed
            }

            Firebase.auth.sendPasswordResetEmail(email)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        binding.emailLy.error = null
                        Toast.makeText(this, "Email sent!", Toast.LENGTH_SHORT)
                            .show() // optional green text
                    } else {
                        binding.emailLy.error = "Error: ${task.exception?.message}"
                    }
                }
        }


    }
}