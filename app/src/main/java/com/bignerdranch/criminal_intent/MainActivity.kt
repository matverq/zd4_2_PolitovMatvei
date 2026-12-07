package com.bignerdranch.criminal_intent

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        CrimeLab.init(this)

        val currentFragment=supportFragmentManager.findFragmentById(R.id.fragment_container)
        if(currentFragment==null) {
            supportFragmentManager
                .beginTransaction()
                .add(R.id.fragment_container, CrimeListFragment())
                .commit()
        }
    }
}