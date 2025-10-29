package com.example.cosmic.presentation.main

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.Gravity
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.NavigationUI
import com.example.cosmic.R
import com.example.cosmic.databinding.ActivityMainBinding
import com.example.cosmic.other.util.makeStatusBarTransparent
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    @SuppressLint("WrongConstant")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        window.makeStatusBarTransparent()

        binding.appBar.menu.setOnClickListener {
            binding.root.openDrawer(Gravity.START)
        }

        binding.navigationView.setNavigationItemSelectedListener { menuItem ->
            when(menuItem.itemId){

            }
            binding.root.closeDrawer(Gravity.START)
            true
        }


        val navHostFragment=supportFragmentManager.findFragmentById(R.id.fragmentContainerView) as NavHostFragment
        val navController=navHostFragment.navController
        val bottomNavigation=binding.bottomNavigation
        NavigationUI.setupWithNavController(bottomNavigation,navController)

    }



}