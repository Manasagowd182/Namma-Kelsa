package com.nammakelsa.app.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.google.firebase.firestore.SetOptions
import com.nammakelsa.app.EditProfileActivity
import com.nammakelsa.app.LoginActivity
import com.nammakelsa.app.R
import com.nammakelsa.app.databinding.FragmentProfileBinding
import com.nammakelsa.app.models.Worker
import com.nammakelsa.app.utils.FirebaseUtils

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private var currentWorker: Worker? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.editProfileButton.setOnClickListener {
            startActivity(Intent(requireContext(), EditProfileActivity::class.java))
        }

        binding.logoutButton.setOnClickListener {
            FirebaseUtils.auth.signOut()
            startActivity(Intent(requireContext(), LoginActivity::class.java))
            requireActivity().finish()
        }

        binding.availabilitySwitch.setOnCheckedChangeListener { _, isChecked ->
            updateAvailability(isChecked)
        }

        loadProfile()
    }

    private fun loadProfile() {
        val userId = FirebaseUtils.auth.currentUser?.uid ?: return
        
        FirebaseUtils.db.collection("workers").document(userId)
            .addSnapshotListener { snapshot, _ ->
                if (_binding == null) return@addSnapshotListener
                
                val worker = snapshot?.toObject(Worker::class.java)
                if (worker != null) {
                    currentWorker = worker
                    binding.profileName.text = worker.name
                    binding.profileSkill.text = worker.skillType
                    binding.availabilitySwitch.isChecked = worker.available
                    
                    Glide.with(this)
                        .load(worker.photoUrl)
                        .placeholder(R.drawable.ic_person)
                        .into(binding.profileImage)
                } else {
                    binding.profileName.text = "New User"
                    binding.profileSkill.text = "Click Edit Profile to set up"
                }
            }
    }

    private fun updateAvailability(available: Boolean) {
        val userId = FirebaseUtils.auth.currentUser?.uid ?: return
        // Use set with merge instead of update so it works even if document doesn't exist
        FirebaseUtils.db.collection("workers").document(userId)
            .set(mapOf("available" to available), SetOptions.merge())
            .addOnFailureListener {
                if (_binding != null) {
                    Toast.makeText(context, "Failed to update availability", Toast.LENGTH_SHORT).show()
                    binding.availabilitySwitch.isChecked = !available
                }
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
