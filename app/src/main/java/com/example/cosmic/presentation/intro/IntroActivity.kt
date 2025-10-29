package com.example.cosmic.presentation.intro

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.cosmic.R
import com.example.cosmic.other.util.makeStatusBarTransparent
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class IntroActivity: AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_intro)
        window.makeStatusBarTransparent()
    }

}