package com.example.lab4mobile.data

import android.content.Context
import com.example.lab4mobile.R

object DataProvider {
    fun getPlaces(category: String, context: Context): List<Place> {
        val resources = context.resources
        val titles = resources.getStringArray(getTitlesArrayRes(category))
        val descriptions = resources.getStringArray(getDescriptionsArrayRes(category))
        val images = getImageResList(category)

        return titles.indices.map { index ->
            Place(
                id = index + 1,
                title = titles[index],
                description = descriptions[index],
                imageRes = images[index]
            )
        }
    }

    fun getPlace(category: String, placeId: Int, context: Context): Place? {
        return getPlaces(category, context).firstOrNull { it.id == placeId }
    }

    private fun getTitlesArrayRes(category: String): Int {
        return when (category) {
            "coffee" -> R.array.coffee_titles
            "parks" -> R.array.parks_titles
            "restaurants" -> R.array.restaurants_titles
            "malls" -> R.array.malls_titles
            "kids" -> R.array.kids_titles
            else -> R.array.attractions_titles
        }
    }

    private fun getDescriptionsArrayRes(category: String): Int {
        return when (category) {
            "coffee" -> R.array.coffee_descriptions
            "parks" -> R.array.parks_descriptions
            "restaurants" -> R.array.restaurants_descriptions
            "malls" -> R.array.malls_descriptions
            "kids" -> R.array.kids_descriptions
            else -> R.array.attractions_descriptions
        }
    }

    private fun getImageResList(category: String): List<Int> {
        return when (category) {
            "coffee" -> listOf(
                R.drawable.coffee1,
                R.drawable.coffee2,
                R.drawable.coffee3,
                R.drawable.coffee4,
                R.drawable.coffee5
            )
            "parks" -> listOf(
                R.drawable.park1,
                R.drawable.park2,
                R.drawable.park3,
                R.drawable.park4,
                R.drawable.park5
            )
            "restaurants" -> listOf(
                R.drawable.food1,
                R.drawable.food2,
                R.drawable.food3,
                R.drawable.food4,
                R.drawable.food5
            )
            "malls" -> listOf(
                R.drawable.mall1,
                R.drawable.mall2,
                R.drawable.mall3,
                R.drawable.mall4,
                R.drawable.mall5
            )
            "kids" -> listOf(
                R.drawable.child1,
                R.drawable.child2,
                R.drawable.child3,
                R.drawable.child4,
                R.drawable.child5
            )
            else -> listOf(
                R.drawable.winnipeg,
                R.drawable.park1,
                R.drawable.mall2,
                R.drawable.park3,
                R.drawable.child5
            )
        }
    }
}