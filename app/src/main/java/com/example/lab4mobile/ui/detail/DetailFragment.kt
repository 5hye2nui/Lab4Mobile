package com.example.lab4mobile.ui.detail

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.lab4mobile.R
import com.example.lab4mobile.data.DataProvider

class DetailFragment : Fragment(R.layout.fragment_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        try {
            val category = arguments?.getString("category") ?: "coffee"
            val placeId = arguments?.getInt("placeId", 1) ?: 1
            val place = DataProvider.getPlace(category, placeId, requireContext())

            val titleTextView = view.findViewById<TextView>(R.id.detail_title)
            val descTextView = view.findViewById<TextView>(R.id.detail_description)
            val iconImageView = view.findViewById<ImageView>(R.id.detail_icon)

            if (place != null) {
                titleTextView.text = place.title
                descTextView.text = place.description
                iconImageView.setImageResource(place.imageRes)
            } else {
                titleTextView.text = getString(R.string.placeholder_title)
                descTextView.text = getString(R.string.placeholder_detail_description)
                iconImageView.setImageResource(R.drawable.ic_info)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            val titleTextView = view.findViewById<TextView>(R.id.detail_title)
            val descTextView = view.findViewById<TextView>(R.id.detail_description)
            titleTextView.text = "Ошибка"
            descTextView.text = "Не удалось загрузить данные"
        }
    }
}