package com.example.task_4.ui.theme

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.task_4.R
import com.example.task_4.ui.EpisodesAdapter
import com.example.task_4.ui.EpisodesViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class EpisodesFragment : Fragment() {

    private val episodesViewModel: EpisodesViewModel by viewModels()
    private val adapter: EpisodesAdapter by lazy {
        EpisodesAdapter()
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_episodes, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val rv = view.findViewById<RecyclerView>(R.id.rv_episodes)
        val progress = view.findViewById<ProgressBar>(R.id.progress)
        val tvError = view.findViewById<TextView>(R.id.tv_error)


        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            episodesViewModel.episodesStateFlow.collectLatest { list ->
                adapter.submitList(list)

                if (list.isEmpty()) {
                    rv.visibility = View.GONE
                } else {
                    rv.visibility = View.VISIBLE
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            episodesViewModel.isLoading.collectLatest { loading ->
                progress.visibility = if (loading) View.VISIBLE else View.GONE
                if (loading) {
                    tvError.visibility = View.GONE
                }
            }
        }
    }
}