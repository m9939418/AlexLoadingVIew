package com.alex.yang.loadingview.feature.main

import android.os.Bundle
import androidx.activity.viewModels
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.alex.yang.loadingview.R
import com.alex.yang.loadingview.core.BaseActivity
import com.alex.yang.loadingview.databinding.ActivityMainBinding
import com.alex.yang.loadingview.feature.sub.SubFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : BaseActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel by viewModels<MainViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initViews()
        collectState()
    }

    private fun initViews() = binding.run {
        mbRetry.setOnClickListener {
            viewModel.fetchApi()
        }

        mbGo.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, SubFragment())
                .addToBackStack(null)
                .commit()
        }
    }

    private fun collectState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    showOrHideLoading(state.isLoading)

                    binding.tvContent.text = state.data
                }
            }
        }
    }
}