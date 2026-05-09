package com.example.sneakervault

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.sneakervault.fragment.ColecaoFragment
import com.example.sneakervault.fragment.SobreFragment
import com.example.sneakervault.fragment.WishlistFragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ColecaoFragment())
                .commit()
        }

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_colecao -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, ColecaoFragment())
                        .commit()
                    true
                }
                R.id.nav_wishlist -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, WishlistFragment())
                        .commit()
                    true
                }
                R.id.nav_sobre -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, SobreFragment())
                        .commit()
                    true
                }
                else -> false
            }
        }
    }
}
