package com.nammakelsa.app.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nammakelsa.app.R
import com.nammakelsa.app.databinding.ItemWorkerBinding
import com.nammakelsa.app.models.Worker

class WorkerAdapter(private val onClick: (Worker) -> Unit) :
    ListAdapter<Worker, WorkerAdapter.WorkerViewHolder>(WorkerDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkerViewHolder {
        val binding = ItemWorkerBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WorkerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WorkerViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class WorkerViewHolder(private val binding: ItemWorkerBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(worker: Worker) {
            binding.workerName.text = worker.name
            binding.workerSkill.text = worker.skillType
            binding.workerRate.text = "₹${worker.dailyRate.toInt()}/day"

            val dotColor = if (worker.available) R.color.green_500 else R.color.red_500
            binding.workerAvailabilityDot.backgroundTintList =
                ContextCompat.getColorStateList(binding.root.context, dotColor)

            Glide.with(binding.workerImage)
                .load(worker.photoUrl)
                .placeholder(R.drawable.ic_person)
                .into(binding.workerImage)

            binding.root.setOnClickListener { onClick(worker) }
        }
    }

    class WorkerDiffCallback : DiffUtil.ItemCallback<Worker>() {
        override fun areItemsTheSame(oldItem: Worker, newItem: Worker) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Worker, newItem: Worker) = oldItem == newItem
    }
}
