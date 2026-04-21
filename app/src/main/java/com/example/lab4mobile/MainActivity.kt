package com.example.lab4mobile

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.navOptions
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {
    companion object {
        private const val KEY_DRAWER_WAS_OPEN = "drawer_was_open"
    }

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navController: NavController
    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var bottomNav: BottomNavigationView
    private var isTabletLayout: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        navController = findNavController(R.id.nav_host)
        drawerLayout = findViewById(R.id.drawerLayout)
        val navView = findViewById<NavigationView>(R.id.navigationView)
        bottomNav = findViewById(R.id.bottomNav)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        isTabletLayout = resources.getBoolean(R.bool.is_tablet_layout)

        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeButtonEnabled(true)

        val topLevelDestinations = setOf(
            R.id.homeFragment,
            R.id.aboutFragment,
            R.id.settingsFragment,
            R.id.coffeeFragment,
            R.id.parksFragment,
            R.id.restaurantsFragment,
            R.id.mallsFragment,
            R.id.kidsFragment
        )

        appBarConfiguration = if (isTabletLayout) {
            AppBarConfiguration(topLevelDestinations)
        } else {
            AppBarConfiguration(topLevelDestinations, drawerLayout)
        }

        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)
        bottomNav.setupWithNavController(navController)

        if (!isTabletLayout && savedInstanceState?.getBoolean(KEY_DRAWER_WAS_OPEN) == true) {
            drawerLayout.post { drawerLayout.openDrawer(GravityCompat.START) }
        }

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.detailFragment -> {
                    supportActionBar?.setDisplayHomeAsUpEnabled(true)
                    bottomNav.visibility = View.GONE
                }
                else -> {
                    bottomNav.visibility = if (isTabletLayout) View.GONE else View.VISIBLE
                    if (!isTabletLayout && destination.id in topLevelDestinations) {
                        bottomNav.menu.findItem(destination.id)?.isChecked = true
                    }
                }
            }
        }

        navView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.homeFragment,
                R.id.coffeeFragment,
                R.id.parksFragment,
                R.id.restaurantsFragment,
                R.id.mallsFragment,
                R.id.kidsFragment,
                R.id.aboutFragment,
                R.id.settingsFragment -> navigateToTopLevel(menuItem.itemId)
            }
            if (!isTabletLayout) {
                drawerLayout.closeDrawer(GravityCompat.START)
            }
            true
        }

        bottomNav.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.homeFragment,
                R.id.coffeeFragment,
                R.id.restaurantsFragment,
                R.id.kidsFragment,
                R.id.aboutFragment -> {
                    navigateToTopLevel(menuItem.itemId)
                    true
                }
                else -> false
            }
        }

        toolbar.setNavigationOnClickListener {
            if (navController.currentDestination?.id in topLevelDestinations) {
                if (!isTabletLayout) {
                    drawerLayout.openDrawer(GravityCompat.START)
                }
            } else {
                navController.navigateUp()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        if (!isTabletLayout) {
            outState.putBoolean(KEY_DRAWER_WAS_OPEN, drawerLayout.isDrawerOpen(GravityCompat.START))
        }
    }

    private fun navigateToTopLevel(destinationId: Int) {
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
