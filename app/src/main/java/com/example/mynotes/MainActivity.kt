package com.example.mynotes

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav : BottomNavigationView = findViewById(R.id.bottom_navigation)

        loadFragment(HomeFragment())

        bottomNav.setOnItemSelectedListener { item ->
            var  fragment: Fragment
            when (item.itemId){
                R.id.nav_home -> {
                    fragment = HomeFragment()
                    loadFragment(fragment)
                    true
                }
                R.id.nav_about -> {
                    fragment = AboutFragment()
                    loadFragment(fragment)
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fragment_container, fragment)
            commit()
        }
    }
}