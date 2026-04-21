package com.example.lab4mobile.ui.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.navOptions
import com.example.lab4mobile.R

class HomeFragment : Fragment(R.layout.fragment_home) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.card_coffee)?.setOnClickListener {
            navigateToTopLevel(R.id.coffeeFragment)
        }

        view.findViewById<View>(R.id.card_park)?.setOnClickListener {
            navigateToTopLevel(R.id.parksFragment)
        }

        view.findViewById<View>(R.id.card_restaurant)?.setOnClickListener {
            navigateToTopLevel(R.id.restaurantsFragment)
        }

        view.findViewById<View>(R.id.card_mall)?.setOnClickListener {
            navigateToTopLevel(R.id.mallsFragment)
        }

        view.findViewById<View>(R.id.card_kids)?.setOnClickListener {
            navigateToTopLevel(R.id.kidsFragment)
        }

        view.findViewById<View>(R.id.recommendation_1)?.setOnClickListener {
            val bundle = Bundle().apply {
                putString("category", "coffee")
                putInt("placeId", 1)
            }
            findNavController().navigate(R.id.detailFragment, bundle)
        }

        view.findViewById<View>(R.id.recommendation_2)?.setOnClickListener {
            val bundle = Bundle().apply {
                putString("category", "parks")
                putInt("placeId", 1)
            }
            findNavController().navigate(R.id.detailFragment, bundle)
        }

        view.findViewById<View>(R.id.recommendation_3)?.setOnClickListener {
            val bundle = Bundle().apply {
                putString("category", "attractions")
                putInt("placeId", 3)
            }
            findNavController().navigate(R.id.detailFragment, bundle)
        }
    }

    private fun navigateToTopLevel(destinationId: Int) {
        val navController = findNavController()
        if (navController.currentDestination?.id == destinationId) return

        navController.navigate(
            destinationId,
            null,
            navOptions {
                launchSingleTop = true
                restoreState = true
                popUpTo(navController.graph.startDestinationId) {
                    saveState = true
                }
            }
        )
    }
}
