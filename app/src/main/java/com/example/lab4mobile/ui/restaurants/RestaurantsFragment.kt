package com.example.lab4mobile.ui.restaurants

import android.os.Bundle
import android.view.View
import com.example.lab4mobile.ui.category.CategoryFragment

class RestaurantsFragment : CategoryFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        arguments = Bundle().apply { putString("category", "restaurants") }
        super.onViewCreated(view, savedInstanceState)
    }
}