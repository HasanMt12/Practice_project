package com.example.hasanproject

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hasanproject.databinding.ActivityFbLoginPageBinding

class FbLoginPage : AppCompatActivity() {
    private lateinit var fbLoginPage: ActivityFbLoginPageBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        fbLoginPage = ActivityFbLoginPageBinding.inflate(layoutInflater)
        setContentView(fbLoginPage.root)




        

        val shape = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE // শেপটি হবে চারকোনা বা রেক্টেঙ্গেল


            setColor(Color.parseColor("#0163E1"))

            val density = resources.displayMetrics.density
            val radiusInPixels = 20 * density // ২০ ডিপি রেডিয়াস

            cornerRadius = radiusInPixels
        }

        // ৪. মেটেরিয়াল বাটনের নিজস্ব কালার ওভাররাইড করা (Tint রিমুভ করা)
        fbLoginPage.fbBtn.backgroundTintList = null

        // ৫. এবার বাটনের ব্যাকগ্রাউন্ড হিসেবে আমাদের তৈরি করা শেপটি সেট করা
        fbLoginPage.fbBtn.background = shape



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            val density = resources.displayMetrics.density
            val customPadding = (density * 16).toInt()

            v.setPadding(
                systemBars.left + customPadding,
                systemBars.top + customPadding,
                systemBars.right + customPadding,
                systemBars.bottom + customPadding
            )
            insets
        }

        fbLoginPage.fbBack.setOnClickListener {
            startActivity(Intent(this@FbLoginPage, MainActivity::class.java))
        }
    }
}