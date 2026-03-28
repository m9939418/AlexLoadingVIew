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

class ActivityProgressIndicator(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private companion object {
        const val BLADE_COUNT = 12
        const val DURATION_MS = 1200L
        const val STEP_ANGLE = 360f / BLADE_COUNT
        val BLADE_COLOR = "#8E8E93".toColorInt()
    }

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND // 線段兩端圓角，iOS 特徵
        color = BLADE_COLOR
    }

    // 指數曲線讓尾巴淡出更自然（模擬 iOS 光暈感）
    private val alphas = IntArray(BLADE_COUNT) { i ->
        (255 * ((i + 1f) / BLADE_COUNT).pow(1.8f)).toInt()
    }

    private var rotation = 0f

    // 預快取尺寸
    private var cx = 0f
    private var cy = 0f
    private var innerRadius = 0f
    private var outerRadius = 0f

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
        innerRadius = size * 0.22f          // iOS 內圈比例
        outerRadius = size * 0.42f          // iOS 外圈比例
        paint.strokeWidth = size * 0.08f    // 線條粗細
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
                drawLine(
                    cx, cy - outerRadius,   // 外端點
                    cx, cy - innerRadius,   // 內端點
                    paint
                )
                rotate(STEP_ANGLE, cx, cy)
            }
        }
    }
}