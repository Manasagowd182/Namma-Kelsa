package com.nammakelsa.app.models

import com.google.firebase.firestore.Exclude
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.PropertyName

@IgnoreExtraProperties
data class Worker(
    @get:Exclude var id: String = "",
    
    @get:PropertyName("name") @set:PropertyName("name")
    var name: String = "",
    
    @get:PropertyName("photoUrl") @set:PropertyName("photoUrl")
    var photoUrl: String = "",
    
    @get:PropertyName("skillType") @set:PropertyName("skillType")
    var skillType: String = "",
    
    @get:PropertyName("dailyRate") @set:PropertyName("dailyRate")
    var dailyRate: Double = 0.0,
    
    @get:PropertyName("available") @set:PropertyName("available")
    var available: Boolean = true,
    
    @get:PropertyName("phone") @set:PropertyName("phone")
    var phone: String = "",
    
    @get:PropertyName("bio") @set:PropertyName("bio")
    var bio: String = ""
) {
    // These functions allow the app to read different variations of names from Firebase
    @PropertyName("skill_type")
    fun setSkillTypeAlt(value: String) { this.skillType = value }

    @PropertyName("daily_rate")
    fun setDailyRateAlt(value: Any) { 
        // Handles cases where rate might be stored as a String or Integer in Firebase
        this.dailyRate = when(value) {
            is Number -> value.toDouble()
            is String -> value.toDoubleOrNull() ?: 0.0
            else -> 0.0
        }
    }

    @PropertyName("photo_url")
    fun setPhotoUrlAlt(value: String) { this.photoUrl = value }
}
