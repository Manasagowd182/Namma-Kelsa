package com.nammakelsa.app.ui.search

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.chip.Chip
import com.nammakelsa.app.WorkerDetailsActivity
import com.nammakelsa.app.databinding.FragmentSearchBinding
import com.nammakelsa.app.models.Worker
import com.nammakelsa.app.ui.adapters.WorkerAdapter
import com.nammakelsa.app.utils.DummyData
import com.nammakelsa.app.utils.FirebaseUtils

class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: WorkerAdapter
    private var allWorkers = listOf<Worker>()
    private var selectedSkill: String? = null
    private var searchText: String = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupFilters()
        setupSearch()
        loadWorkers()
    }

    private fun setupRecyclerView() {
        adapter = WorkerAdapter { worker ->
            val intent = Intent(requireContext(), WorkerDetailsActivity::class.java)
            intent.putExtra("workerId", worker.id)
            startActivity(intent)
        }
        binding.workersRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.workersRecyclerView.adapter = adapter
    }

    private fun setupFilters() {
        binding.skillFilterGroup.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isNotEmpty()) {
                val chip = group.findViewById<Chip>(checkedIds[0])
                selectedSkill = chip.text.toString()
            } else {
                selectedSkill = null
            }
            filterAndDisplay()
        }
    }

    private fun setupSearch() {
        binding.searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchText = s.toString().lowercase()
                filterAndDisplay()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun loadWorkers() {
        // Show dummy data immediately
        allWorkers = DummyData.workers
        filterAndDisplay()

        // Fetch from Firebase
        FirebaseUtils.db.collection("workers")
            .addSnapshotListener { snapshot, error ->
                val currentContext = context ?: return@addSnapshotListener
                if (_binding == null) return@addSnapshotListener

                if (error != null) {
                    Log.e("SearchFragment", "Firebase Error: ${error.message}", error)
                    Toast.makeText(currentContext, "Firebase Error: ${error.message}", Toast.LENGTH_LONG).show()
                    return@addSnapshotListener
                }
                
                if (snapshot == null || snapshot.isEmpty) {
                    Toast.makeText(currentContext, "Firebase 'workers' collection is EMPTY", Toast.LENGTH_SHORT).show()
                    allWorkers = DummyData.workers
                } else {
                    val firebaseWorkers = snapshot.documents.mapNotNull { doc ->
                        try {
                            doc.toObject(Worker::class.java)?.apply { id = doc.id }
                        } catch (e: Exception) {
                            Log.e("SearchFragment", "Parsing error in doc ${doc.id}", e)
                            null
                        }
                    }
                    
                    Toast.makeText(currentContext, "Loaded ${firebaseWorkers.size} workers from Firebase", Toast.LENGTH_SHORT).show()
                    allWorkers = (DummyData.workers + firebaseWorkers).distinctBy { it.id }
                }
                filterAndDisplay()
            }
    }

    private fun filterAndDisplay() {
        val filteredList = allWorkers.filter { worker ->
            val matchesSkill = selectedSkill == null || worker.skillType.equals(selectedSkill, ignoreCase = true)
            val matchesSearch = searchText.isEmpty() || 
                    worker.name.lowercase().contains(searchText) || 
                    worker.skillType.lowercase().contains(searchText) ||
                    worker.bio.lowercase().contains(searchText)
            
            matchesSkill && matchesSearch
        }
        adapter.submitList(filteredList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
