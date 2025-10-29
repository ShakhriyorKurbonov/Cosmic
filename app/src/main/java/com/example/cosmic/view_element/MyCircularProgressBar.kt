package com.example.cosmic.view_element

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.util.TypedValue
import android.view.View
import androidx.annotation.AttrRes
import androidx.annotation.StyleRes
import androidx.core.graphics.toColorInt
import kotlin.math.min

class MyCircularProgressBar @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    @AttrRes defStyleAttr: Int = 0,
    @StyleRes defStyleRes: Int = 0
) : View(context, attrs, defStyleAttr, defStyleRes) {

    private val progressBackgroundColor = "#615D76".toColorInt()
    private var strokeWidth = dpToPx(12f)   // chiziq qalinligi dp dan px ga
    private var currentProgress = 0.1f
    private val maxProgress = 100f

    private val progressPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = this@MyCircularProgressBar.strokeWidth
        strokeCap = Paint.Cap.ROUND
        color = Color.WHITE
        setShadowLayer(dpToPx(4f), 0f, 0f, Color.parseColor("#66CCFF"))
    }

    private val backgroundPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = progressBackgroundColor
        style = Paint.Style.STROKE
        strokeWidth = dpToPx(1f)
        strokeCap = Paint.Cap.ROUND
    }

    private val rectF = RectF()

    init {
        setLayerType(LAYER_TYPE_SOFTWARE, null) // shadowLayer uchun
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        // View kvadrat bo‘lsin (width = height)
        val size = min(MeasureSpec.getSize(widthMeasureSpec), MeasureSpec.getSize(heightMeasureSpec))
        setMeasuredDimension(size, size)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val centerX = width / 2f
        val centerY = height / 2f
        val radius = min(centerX, centerY) - strokeWidth / 2f

        rectF.set(
            centerX - radius,
            centerY - radius,
            centerX + radius,
            centerY + radius
        )

        // Orqa fon
        canvas.drawArc(rectF, 0f, 360f, false, backgroundPaint)

        // Progress
        val angle = 360 * currentProgress / maxProgress
        canvas.drawArc(rectF, -90f, angle, false, progressPaint)
    }

    fun setProgress(newProgress: Float) {
        currentProgress = newProgress.coerceIn(0f, maxProgress)
        invalidate()
    }

    private fun dpToPx(dp: Float): Float {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            dp,
            resources.displayMetrics
        )
    }
}


