package ru.vadimdorofeev.mds_practice.adapters

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import ru.vadimdorofeev.mds_practice.fragments.RecordListFragment

class LeaderboardAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    override fun createFragment(position: Int): Fragment {
        val displayLocal = when(position) {
            0 -> true
            1 -> false
            else -> error("Illegal state of view pager")
        }
        val fragment = RecordListFragment.newInstance(displayLocal)
        return fragment
    }

    override fun getItemCount(): Int = 2
}