package com.tomer.chitchat.ui.views

import android.content.Context
import android.graphics.BlurMaskFilter
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class BlurredColorView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#3F51B5") // Default color
    }

    // Color variable to change color dynamically
    var viewColor: Int = paint.color
        set(value) {
            if (field != value) {
                field = value
                paint.color = value
                invalidate() // Redraw the view with the new color
            }
        }

    // Blur intensity variable
    var blurIntensity: Float = 40f
        set(value) {
            if (field != value && value > 0f) {
                field = value
                updateBlurFilter()
                invalidate()
            }
        }

    init {
        setLayerType(LAYER_TYPE_SOFTWARE, paint)
        updateBlurFilter()
    }

    private fun updateBlurFilter() {
        paint.maskFilter = BlurMaskFilter(blurIntensity, BlurMaskFilter.Blur.NORMAL)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val padding = blurIntensity * 1.5f
        val drawWidth = width.toFloat() - (padding * 2)
        val drawHeight = height.toFloat() - (padding * 2)

        if (drawWidth <= 0f || drawHeight <= 0f) return

        val left = padding
        val top = padding
        val right = width.toFloat() - padding
        val bottom = height.toFloat() - padding

        // Capsule shape: corner radius is always half of the height
        val rx = drawHeight / 2f
        val ry = drawHeight / 2f

        canvas.drawRoundRect(left, top, right, bottom, rx, ry, paint)
    }
}
