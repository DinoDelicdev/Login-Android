package com.example.login.view

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import com.example.login.R

class OvalHeaderView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = ContextCompat.getColor(context, R.color.bingo_main)
    }
    private val path = Path()
    private var headerText: String = "Header"

    private val backButton: ImageView
    private val headerTextView: TextView

    init {
        // This is important to allow drawing the custom background
        setWillNotDraw(false)

        // Inflate the child views (icon and text) into this custom layout
        LayoutInflater.from(context).inflate(R.layout.view_oval_header_content, this, true)
        backButton = findViewById(R.id.headerBackButton)
        headerTextView = findViewById(R.id.headerTitleText)

        // Read custom attributes from XML (like headerText)
        attrs?.let {
            val typedArray = context.obtainStyledAttributes(it, R.styleable.OvalHeaderView, 0, 0)
            headerText = typedArray.getString(R.styleable.OvalHeaderView_headerText) ?: "Header"
            headerTextView.text = headerText
            typedArray.recycle()
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val w = width.toFloat()
        val h = height.toFloat()

        path.reset()
        path.moveTo(0f, 0f)
        path.lineTo(w, 0f)
        path.lineTo(w, h * 0.75f) // End the curve a bit above the bottom
        // A quadratic bezier curve creates a simple arc
        // Control point is in the middle-bottom to pull the curve down
        path.quadTo(w / 2, h * 1.1f, 0f, h * 0.75f)
        path.close()

        canvas.drawPath(path, paint)
    }

    fun setOnBackClickListener(listener: () -> Unit) {
        backButton.setOnClickListener { listener() }
    }
}