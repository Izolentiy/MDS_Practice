package ru.vadimdorofeev.mds_practice.fragments

import android.os.Bundle
import androidx.preference.PreferenceFragmentCompat
import ru.vadimdorofeev.mds_practice.R

class PreferencesFragment : PreferenceFragmentCompat() {
    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.root_preferences, rootKey)
    }
}