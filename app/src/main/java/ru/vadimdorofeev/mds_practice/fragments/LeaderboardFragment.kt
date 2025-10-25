package ru.vadimdorofeev.mds_practice.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import ru.vadimdorofeev.mds_practice.R
import ru.vadimdorofeev.mds_practice.adapters.LeaderboardAdapter

class LeaderboardFragment : Fragment() {
    private var viewPager: ViewPager2? = null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_leaderboard, container, false)

        val toolbar = view.findViewById<Toolbar>(R.id.leaderboard_toolbar)
        toolbar.setNavigationOnClickListener {
            parentFragmentManager.popBackStack()
        }
        toolbar.setOnMenuItemClickListener { menuItem ->
            when(menuItem.itemId) {
                R.id.action_settings -> {
                    parentFragmentManager.beginTransaction()
                        .replace(R.id.container, SettingsFragment())
                        .addToBackStack("")
                        .commit()
                    true
                }
                else -> true
            }
        }
        viewPager = view.findViewById(R.id.view_pager)
        viewPager?.adapter = LeaderboardAdapter(this)
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tabLayout = view.findViewById<TabLayout>(R.id.tab_layout)
        TabLayoutMediator(tabLayout, viewPager!!) { tab, position ->
            when(position) {
                0 -> tab.text = "Локальные"
                1 -> tab.text = "Глобальные"
                else -> error("Illegal state tab mediator")
            }
        }.attach()
    }
}