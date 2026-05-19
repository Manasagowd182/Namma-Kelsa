package com.nammakelsa.app

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.nammakelsa.app.databinding.ActivityMainBinding
import com.nammakelsa.app.utils.FirebaseUtils

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Immediate Login Check
        val currentUser = FirebaseUtils.auth.currentUser
        if (currentUser == null) {
            Log.d("MainActivity", "No user detected, redirecting to Login")
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        // 2. Layout Inflation
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 3. Navigation Setup
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment_activity_main) as? NavHostFragment
        
        if (navHostFragment != null) {
            val navController = navHostFragment.navController
            binding.navView.setupWithNavController(navController)
            Log.d("MainActivity", "Navigation controller set up for: ${currentUser.email}")
        } else {
            Log.e("MainActivity", "Critical Error: NavHostFragment not found in layout")
            Toast.makeText(this, "Internal Navigation Error", Toast.LENGTH_LONG).show()
        }
    }
}
