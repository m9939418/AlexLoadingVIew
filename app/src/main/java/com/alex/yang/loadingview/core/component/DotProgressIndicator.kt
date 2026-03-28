package com.alex.yang.loadingview.core.component

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import android.view.animation.LinearInterpolator
import androidx.core.graphics.toColorInt
import androidx.core.graphics.withRotation
import kotlin.math.pow


class DotProgressIndicator @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private companion object {
        const val DOT_COUNT = 12
        const val DURATION_MS = 1200L
        const val STEP_ANGLE = 360f / DOT_COUNT
        val DOT_COLOR = "#8E8E93".toColorInt()
    }

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = DOT_COLOR
    }

    // 指數曲線讓尾巴淡出更自然（模擬 iOS 光暈感）
    private val alphas = IntArray(DOT_COUNT) { i ->
        (255 * ((i + 1f) / DOT_COUNT).pow(1.8f)).toInt()
    }

    private var rotation = 0f
    private var cx = 0f
    private var cy = 0f
    private var radius = 0f
    private var dotRadius = 0f

    private val animator = ValueAnimator.ofFloat(0f, 360f).apply {
        duration = DURATION_MS
        repeatCount = ValueAnimator.INFINITE
        interpolator = LinearInterpolator()
        addUpdateListener {
            rotation = it.animatedValue as Float
            invalidate()
        }
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        val size = minOf(w, h)
        cx = w / 2f
        cy = h / 2f
        radius = size * 0.38f       // 略收緊，更像 iOS 比例
        dotRadius = size * 0.07f    // 點稍小，12 顆不擁擠
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        animator.start()
    }

    override fun onDetachedFromWindow() {
        animator.cancel()
        super.onDetachedFromWindow()
    }

    override fun onDraw(canvas: Canvas) {
        canvas.withRotation(rotation, cx, cy) {
            for (alpha in alphas) {
                paint.alpha = alpha
                drawCircle(cx, cy - radius, dotRadius, paint)
                rotate(STEP_ANGLE, cx, cy)
            }
        }
    }
}