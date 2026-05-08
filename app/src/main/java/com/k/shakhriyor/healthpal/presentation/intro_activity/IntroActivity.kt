package com.k.shakhriyor.healthpal.presentation.intro_activity

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.k.shakhriyor.healthpal.R
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class IntroActivity: AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.intro_activity)

    }

}