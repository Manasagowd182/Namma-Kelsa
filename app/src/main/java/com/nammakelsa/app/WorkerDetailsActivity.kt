package com.nammakelsa.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.nammakelsa.app.databinding.ActivityWorkerDetailsBinding
import com.nammakelsa.app.models.Worker
import com.nammakelsa.app.utils.DummyData
import com.nammakelsa.app.utils.FirebaseUtils

class WorkerDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWorkerDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWorkerDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val workerId = intent.getStringExtra("workerId") ?: return
        loadWorkerDetails(workerId)
    }

    private fun loadWorkerDetails(workerId: String) {
        if (workerId.startsWith("dummy")) {
            val worker = DummyData.workers.find { it.id == workerId }
            if (worker != null) {
                displayWorkerDetails(worker)
            }
            return
        }

        FirebaseUtils.db.collection("workers").document(workerId)
            .get()
            .addOnSuccessListener { snapshot ->
                val worker = snapshot.toObject(Worker::class.java)?.apply { id = snapshot.id } ?: return@addOnSuccessListener
                displayWorkerDetails(worker)
            }
    }

    private fun displayWorkerDetails(worker: Worker) {
        binding.workerDetailName.text = worker.name
        binding.workerDetailSkill.text = worker.skillType
        binding.workerDetailDescription.text = worker.bio
        binding.workerDetailRate.text = "₹${worker.dailyRate.toInt()}/day"

        Glide.with(this)
            .load(worker.photoUrl)
            .placeholder(R.drawable.ic_person)
            .error(R.drawable.ic_person)
            .into(binding.workerDetailImage)

        binding.callButton.setOnClickListener {
            if (worker.phone.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_DIAL)
                intent.data = Uri.parse("tel:${worker.phone}")
                startActivity(intent)
            }
        }
        
        binding.galleryDetailRecyclerView.visibility = View.GONE
    }
}
