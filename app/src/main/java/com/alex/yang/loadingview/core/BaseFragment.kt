package com.alex.yang.loadingview.core

import android.view.View
import android.view.ViewGroup
import androidx.annotation.LayoutRes
import androidx.fragment.app.Fragment
import com.alex.yang.loadingview.R
import com.alex.yang.loadingview.core.utils.extension.fadeIn
import com.alex.yang.loadingview.core.utils.extension.fadeOut

abstract class BaseFragment(@LayoutRes layoutId: Int) : Fragment(layoutId) {
    private var loadingView: View? = null

    override fun onDestroyView() {
        super.onDestroyView()
        removeLoadingView()
    }

    fun showLoading() {
        val root = requireView() as ViewGroup

        if (loadingView == null) {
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