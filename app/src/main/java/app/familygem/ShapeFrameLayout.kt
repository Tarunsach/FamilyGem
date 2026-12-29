package app.familygem

import android.content.Context
import android.graphics.Canvas
import android.graphics.Path
import android.util.AttributeSet
import android.widget.FrameLayout

/** Frame that can clip its content to a circle. It works also on the software canvas of PNG and PDF export. */
class ShapeFrameLayout(context: Context, attrs: AttributeSet?) : FrameLayout(context, attrs) {

    var circle = false
    private val path = Path()

    override fun dispatchDraw(canvas: Canvas) {
        if (!circle) return super.dispatchDraw(canvas)
        path.reset()
        path.addOval(0F, 0F, width.toFloat(), height.toFloat(), Path.Direction.CW)
        val count = canvas.save()
        canvas.clipPath(path)
        super.dispatchDraw(canvas)
        canvas.restoreToCount(count)
    }
}
