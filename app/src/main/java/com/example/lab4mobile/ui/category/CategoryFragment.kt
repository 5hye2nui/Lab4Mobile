package com.example.lab4mobile.ui.category

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab4mobile.R
import com.example.lab4mobile.adapter.PlaceAdapter
import com.example.lab4mobile.viewmodel.CategoryViewModel

open class CategoryFragment : Fragment(R.layout.fragment_category) {

    private val viewModel: CategoryViewModel by viewModels()
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: PlaceAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recycler = view.findViewById(R.id.recycler)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        val category = arguments?.getString("category") ?: "coffee"

        // Исправлено: передаём только 2 аргумента (list и onClick)
        adapter = PlaceAdapter(emptyList()) { place ->
            val bundle = Bundle().apply {
                putString("category", category)
                putInt("placeId", place.id)
            }
            findNavController().navigate(R.id.detailFragment, bundle)
        }

        recycler.adapter = adapter

        viewModel.places.observe(viewLifecycleOwner, Observer {
            adapter.updateData(it)
        })

        viewModel.loadCategory(category, requireContext())
    }
}