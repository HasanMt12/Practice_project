package com.example.hasanproject

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hasanproject.databinding.ActivityLoginPageBinding


class LoginPage : AppCompatActivity() {

    // ভিউ বাইন্ডিং ভেরিয়েবল ডিক্লেয়ার করা
    private lateinit var binding: ActivityLoginPageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ১. Edge-to-Edge অন করা
        enableEdgeToEdge()

        // ২. বাইন্ডিং ইনিশিয়ালাইজ করা এবং ভিউ সেট করা
        binding = ActivityLoginPageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ৩. ভিউ বাইন্ডিং এবং ইনসেটস (Insets) দিয়ে সঠিক প্যাডিং সেট করা
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            // ১৬ ডিপি-কে পিক্সেলে কনভার্ট করা
            val density = resources.displayMetrics.density
            val extraPadding = (16 * density).toInt()

            // সিস্টেম বারের সাথে অতিরিক্ত ১৬ ডিপি প্যাডিং যোগ করা
            v.setPadding(
                systemBars.left + extraPadding,
                systemBars.top + extraPadding,
                systemBars.right + extraPadding,
                systemBars.bottom + extraPadding
            )
            insets
        }

        // ৪. Login বাটনে ক্লিক করলে লেআউট টগল করা
        binding.btnTabLogin.setOnClickListener {
            binding.layoutLogin.visibility = View.VISIBLE
            binding.layoutSignUp.visibility = View.GONE

            // বাটনের কালার পরিবর্তন (Active/Inactive বোঝাতে)
            binding.btnTabLogin.setBackgroundColor(Color.parseColor("#64748B"))
            binding.btnTabSignUp.setBackgroundColor(Color.parseColor("#94A3B8"))
        }

        // ৫. Sign Up বাটনে ক্লিক করলে লেআউট টগল করা
        binding.btnTabSignUp.setOnClickListener {
            binding.layoutSignUp.visibility = View.VISIBLE
            binding.layoutLogin.visibility = View.GONE

            // বাটনের কালার পরিবর্তন
            binding.btnTabSignUp.setBackgroundColor(Color.parseColor("#C7451C"))
            binding.btnTabLogin.setBackgroundColor(Color.parseColor("#94A3B8"))
        }
    }
}
