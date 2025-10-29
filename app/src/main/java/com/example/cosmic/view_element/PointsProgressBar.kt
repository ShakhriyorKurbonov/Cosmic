package com.example.cosmic.view_element

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.util.TypedValue
import android.view.View
import androidx.annotation.AttrRes
import androidx.annotation.StyleRes
import kotlin.math.min

class PointsProgressBar @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    @AttrRes defStyleAttr: Int = 0,
    @StyleRes defStyleRes: Int = 0
) : View(context, attrs, defStyleAttr, defStyleRes) {

    private var strokeWidth = dpToPx(16f)
    private var currentProgress = 87.1f
    private val maxProgress = 100f

    private val rectF = RectF()

    private val backgroundPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#85333344")
        style = Paint.Style.STROKE
        strokeWidth = dpToPx(16f)
    }

    private val progressPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = this@PointsProgressBar.strokeWidth
        strokeCap = Paint.Cap.ROUND
    }



    private var gradient: SweepGradient? = null

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)

        // 🔹 3 rangli gradient
        gradient = SweepGradient(
            w / 2f, h / 2f,
            intArrayOf(
                Color.parseColor("#00f5d4"), // boshlanish
                Color.parseColor("#9b5de5"), // o‘rtasi
                Color.parseColor("#00f5d4")  // oxiri
            ),
            floatArrayOf(0f, 0.5f, 1f) // joylashuv: boshida, o‘rtada, oxirida
        )

        val matrix = Matrix()
        matrix.postRotate(-90f, w / 2f, h / 2f) // yuqoridan boshlansin
        gradient?.setLocalMatrix(matrix)

        progressPaint.shader = gradient
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val size = min(
            MeasureSpec.getSize(widthMeasureSpec),
            MeasureSpec.getSize(heightMeasureSpec)
        )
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

        // Orqa fon halqa
        canvas.drawArc(rectF, 0f, 360f, false, backgroundPaint)

        // Progress halqa
        val angle = 360 * currentProgress / maxProgress
        canvas.drawArc(rectF, -90f, angle, false, progressPaint)

    }

    fun setProgress(value: Float) {
        currentProgress = value.coerceIn(0f, maxProgress)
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


