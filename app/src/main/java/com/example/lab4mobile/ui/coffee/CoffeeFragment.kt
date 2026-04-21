package com.example.lab4mobile.ui.coffee

import android.os.Bundle
import android.view.View
import com.example.lab4mobile.ui.category.CategoryFragment

class CoffeeFragment : CategoryFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        arguments = Bundle().apply { putString("category", "coffee") }
        super.onViewCreated(view, savedInstanceState)
    }
}