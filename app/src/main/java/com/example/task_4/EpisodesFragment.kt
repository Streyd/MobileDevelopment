package com.example.task_4.ui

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
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class EpisodesFragment : Fragment() {

    private val vm: EpisodesViewModel by viewModels()
    private lateinit var adapter: EpisodesAdapter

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
            vm.uiState.collectLatest { state ->
                when (state) {
                    is EpisodesUiState.Loading -> {
                        progress.visibility = View.VISIBLE
                        rv.visibility = View.GONE
                        tvError.visibility = View.GONE
                    }
                    is EpisodesUiState.Success -> {
                        progress.visibility = View.GONE
                        rv.visibility = View.VISIBLE
                        tvError.visibility = View.GONE
                        adapter.submitList(state.items)
                    }
                    is EpisodesUiState.Error -> {
                        progress.visibility = View.GONE
                        rv.visibility = View.GONE
                        tvError.visibility = View.VISIBLE
                        tvError.text = state.message
                    }
                }
            }
        }
    }
}
