package com.example.cosmic.presentation

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.os.PersistableBundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.lifecycleScope
import com.example.cosmic.R
import com.example.cosmic.other.util.makeStatusBarTransparent
import com.example.cosmic.presentation.intro.IntroActivity
import com.example.cosmic.presentation.main.MainActivity
import com.example.cosmic.view_element.MyCircularProgressBar
import com.example.cosmic.view_element.PointsProgressBar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Runnable
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("CustomSplashScreen")
@AndroidEntryPoint
class SplashScreenActivity: AppCompatActivity() {
    private val viewModel by viewModels<SplashActivityViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        setContentView(R.layout.actvity_splash)

        window.makeStatusBarTransparent()

        WindowCompat.setDecorFitsSystemWindows(window, false)
        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.hide(WindowInsetsCompat.Type.statusBars() or WindowInsetsCompat.Type.navigationBars())
        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE


        val myProgressBar = findViewById<MyCircularProgressBar>(R.id.myProgressBar)

        val logoImg=findViewById<ImageView>(R.id.appLogo)

        myProgressBar.startAnimation(AnimationUtils.loadAnimation(this,R.anim.rotate_anim_0_360_100))
        logoImg.startAnimation(AnimationUtils.loadAnimation(this,R.anim.scale_anim_0_100_200))




        lifecycleScope.launch {
            val user=viewModel.getUser()
            lifecycleScope.launch {
                for (i in 0..100){
                    myProgressBar.setProgress(i.toFloat())
                    delay(50)
                }
            }.join()
            if (user!=null){
                Intent(this@SplashScreenActivity, MainActivity::class.java).apply {
                    startActivity(this)
                    finish()
                }
            }else{
                Intent(this@SplashScreenActivity, IntroActivity::class.java).apply {
                    startActivity(this)
                    finish()
                }
            }
        }





    }





}