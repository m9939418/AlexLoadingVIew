package com.alex.yang.loadingview.core.utils.extension

import android.view.View
import androidx.core.view.isVisible


fun View.fadeIn() {
    // 已顯示且 alpha 正確 → 不處理
    if (isVisible && alpha == 1f) return
    animate().cancel()

    // 確保初始狀態正確
    alpha = if (isVisible) alpha else 0f
    visibility = View.VISIBLE

    animate()
        .alpha(1f)
        .setDuration(150)
        .withEndAction {
            alpha = 1f
            visibility = View.VISIBLE
        }
        .start()
}

fun View.fadeOut(onEnd: (() -> Unit)? = null) {
    if (visibility != View.VISIBLE) return
    animate().cancel()

    animate()
        .alpha(0f)
        .setDuration(150)
        .withEndAction {
            if (alpha == 0f) {
                visibility = View.GONE
                onEnd?.invoke()
            }
        }
        .start()
}