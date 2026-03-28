package com.alex.yang.loadingview.core

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.alex.yang.loadingview.R
import com.alex.yang.loadingview.core.utils.extension.fadeIn
import com.alex.yang.loadingview.core.utils.extension.fadeOut

abstract class BaseActivity : AppCompatActivity() {
    private var loadingView: View? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
    }

    override fun onDestroy() {
        super.onDestroy()
        removeLoadingView()
    }

    fun showLoading() {
        if (loadingView == null) {
            val root = findViewById<ViewGroup>(android.R.id.content)
            loadingView = layoutInflater.inflate(
                R.layout.view_loading,
                root,
                false
            ).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                alpha = 0f
            }
            root.addView(loadingView)
        }

        loadingView?.bringToFront()
        loadingView?.fadeIn()
    }

    fun hideLoading() {
        loadingView?.fadeOut {
            removeLoadingView()
        }
    }

    fun showOrHideLoading(show: Boolean) {
        if (show) showLoading() else hideLoading()
    }

    private fun removeLoadingView() {
        loadingView?.let { view ->
            (view.parent as? ViewGroup)?.removeView(view)
        }
        loadingView = null
    }
}