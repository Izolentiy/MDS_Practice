package ru.vadimdorofeev.mds_practice.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch
import ru.vadimdorofeev.mds_practice.MainActivity
import ru.vadimdorofeev.mds_practice.R
import ru.vadimdorofeev.mds_practice.SharedViewModel
import ru.vadimdorofeev.mds_practice.adapters.RecordListAdapter

class RecordListFragment : Fragment() {
    private val adapter: RecordListAdapter = RecordListAdapter()
    private val viewModel: SharedViewModel get() = (activity as MainActivity).viewModel
    private var displayLocal = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        displayLocal = arguments?.getBoolean(DISPLAY_LOCAL) ?: true
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_record_list, container, false)

        val scoreList = view as RecyclerView
        with(scoreList) {
            layoutManager = LinearLayoutManager(context)
            adapter = this@RecordListFragment.adapter
        }
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.RESUMED) {
                if (displayLocal) {
                    viewModel.localLeaderboard.collect { adapter.submitList(it) }
                } else {
                    viewModel.globalLeaderboard.collect { adapter.submitList(it) }
                }
            }
        }
    }

    companion object {
        const val DISPLAY_LOCAL = "is_offline"
        fun newInstance(displayLocal: Boolean): RecordListFragment {
            val fragment = RecordListFragment()
            fragment.arguments = bundleOf(DISPLAY_LOCAL to displayLocal)
            return fragment
        }
    }

}