package com.example.lab4mobile.ui.malls

import android.os.Bundle
import android.view.View
import com.example.lab4mobile.ui.category.CategoryFragment

class MallsFragment : CategoryFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        arguments = Bundle().apply { putString("category", "malls") }
        super.onViewCreated(view, savedInstanceState)
    }
}