package com.bignerdranch.criminal_intent

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.UUID

object CrimeLab {
    private const val PREFS_NAME = "crime_prefs"
    private const val KEY_CRIMES = "crimes_list"

    private lateinit var prefs: SharedPreferences
    private val gson = Gson()
    private var crimes = mutableListOf<Crime>()

    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        loadCrimes()
    }

    private fun loadCrimes() {
        val json = prefs.getString(KEY_CRIMES, null)
        if (json != null) {
            val type = object : TypeToken<List<Crime>>() {}.type
            crimes = gson.fromJson(json, type)
        } else {
            for (i in 1..5) {
                val c = Crime()
                c.title = "Crime #$i"
                c.isSolved = i % 2 == 0
                crimes.add(c)
            }
            saveCrimes()
        }
    }

    private fun saveCrimes() {
        val json = gson.toJson(crimes)
        prefs.edit().putString(KEY_CRIMES, json).apply()
    }

    fun getCrimes(): List<Crime> = crimes
    fun getCrime(id: UUID): Crime? = crimes.find { it.id == id }

    fun updateCrime(updatedCrime: Crime) {
        val index = crimes.indexOfFirst { it.id == updatedCrime.id }
        if (index != -1) {
            crimes[index] = updatedCrime
            saveCrimes()
        }
    }
}