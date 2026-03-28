package com.alex.yang.loadingview.feature.sub

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.alex.yang.loadingview.R
import com.alex.yang.loadingview.core.BaseFragment
import com.alex.yang.loadingview.databinding.FragmentSubBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SubFragment : BaseFragment(layoutId = R.layout.fragment_sub) {
    private var _binding: FragmentSubBinding? = null
    private val binding get() = _binding!!
    private val viewModel by viewModels<SubViewModel>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentSubBinding.bind(view)

        initViews()
        collectState()
    }

    private fun collectState() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    showOrHideLoading(state.isLoading)

                    binding.tvContent.text = state.data
                }
            }
        }
    }

    private fun initViews() = binding.run {
        mbRetry.setOnClickListener {
            viewModel.fetchApi()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}