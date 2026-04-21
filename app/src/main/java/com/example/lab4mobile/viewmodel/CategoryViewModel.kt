package com.example.lab4mobile.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.lab4mobile.data.DataProvider
import com.example.lab4mobile.data.Place

class CategoryViewModel : ViewModel() {

    private val _places = MutableLiveData<List<Place>>()
    val places: LiveData<List<Place>> get() = _places

    fun loadCategory(category: String, context: Context) {
        try {
            _places.value = DataProvider.getPlaces(category, context)
        } catch (e: Exception) {
            e.printStackTrace()
            _places.value = emptyList()
        }
    }
}