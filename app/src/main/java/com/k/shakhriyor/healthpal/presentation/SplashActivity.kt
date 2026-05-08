package com.k.shakhriyor.healthpal.presentation

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.k.shakhriyor.healthpal.R
import com.k.shakhriyor.healthpal.databinding.ActivitySplashBinding
import com.k.shakhriyor.healthpal.presentation.intro_activity.IntroActivity
import com.k.shakhriyor.healthpal.presentation.main_activity.MainActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SplashActivity: AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding
    private val viewModel by viewModels<SplashViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)



        viewModel.isLoggedIn.observe(this){
            Log.d("QAZ", "onCreate: $it")
            val intent= if (it){
                Intent(this@SplashActivity, MainActivity::class.java)
            }else{
                Intent(this@SplashActivity, IntroActivity::class.java)
            }
            startActivity(intent)
            finish()
        }

    }



}