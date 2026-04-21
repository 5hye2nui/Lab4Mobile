package com.example.lab4mobile.ui.parks

import android.os.Bundle
import android.view.View
import com.example.lab4mobile.ui.category.CategoryFragment

class ParksFragment : CategoryFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        arguments = Bundle().apply { putString("category", "parks") }
        super.onViewCreated(view, savedInstanceState)
    }
}