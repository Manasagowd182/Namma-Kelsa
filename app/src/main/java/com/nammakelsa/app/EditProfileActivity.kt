package com.nammakelsa.app

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.nammakelsa.app.databinding.ActivityEditProfileBinding
import com.nammakelsa.app.models.Worker
import com.nammakelsa.app.utils.FirebaseUtils
import com.google.firebase.firestore.SetOptions

class EditProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadCurrentProfile()

        binding.saveProfileButton.setOnClickListener {
            saveProfile()
        }
    }

    private fun loadCurrentProfile() {
        val userId = FirebaseUtils.auth.currentUser?.uid ?: return
        
        binding.saveProfileButton.isEnabled = false
        FirebaseUtils.db.collection("workers").document(userId)
            .get()
            .addOnSuccessListener { snapshot ->
                binding.saveProfileButton.isEnabled = true
                val worker = snapshot.toObject(Worker::class.java) ?: return@addOnSuccessListener
                binding.editName.setText(worker.name)
                binding.editSkill.setText(worker.skillType)
                binding.editRate.setText(if(worker.dailyRate > 0) worker.dailyRate.toString() else "")
                binding.editPhone.setText(worker.phone)
                binding.editBio.setText(worker.bio)
            }
            .addOnFailureListener {
                binding.saveProfileButton.isEnabled = true
            }
    }

    private fun saveProfile() {
        val userId = FirebaseUtils.auth.currentUser?.uid ?: return
        
        val name = binding.editName.text.toString().trim()
        val skill = binding.editSkill.text.toString().trim()
        val rateStr = binding.editRate.text.toString().trim()
        val rate = rateStr.toDoubleOrNull() ?: 0.0
        val phone = binding.editPhone.text.toString().trim()
        val bio = binding.editBio.text.toString().trim()

        if (name.isEmpty() || skill.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Name, Skill, and Phone are required", Toast.LENGTH_SHORT).show()
            return
        }

        val updates = hashMapOf<String, Any>(
            "name" to name,
            "skillType" to skill,
            "dailyRate" to rate,
            "phone" to phone,
            "bio" to bio,
            "available" to true // Mark as available so it shows in search results
        )

        binding.saveProfileButton.isEnabled = false
        FirebaseUtils.db.collection("workers").document(userId)
            .set(updates, SetOptions.merge())
            .addOnSuccessListener {
                Toast.makeText(this, "Profile updated successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener { e ->
                binding.saveProfileButton.isEnabled = true
                Toast.makeText(this, "Update failed: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }
}
