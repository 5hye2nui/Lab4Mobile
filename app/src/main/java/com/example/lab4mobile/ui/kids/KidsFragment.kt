package com.example.lab4mobile.ui.kids

import android.os.Bundle
import android.view.View
import com.example.lab4mobile.ui.category.CategoryFragment

class KidsFragment : CategoryFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        arguments = Bundle().apply { putString("category", "kids") }
        super.onViewCreated(view, savedInstanceState)
    }
}