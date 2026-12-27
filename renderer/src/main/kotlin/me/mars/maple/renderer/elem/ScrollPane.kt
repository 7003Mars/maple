package me.mars.maple.renderer.elem

import arc.scene.Element
import arc.scene.ui.ScrollPane

class ScrollPane(widget: Element) : ScrollPane(widget) {
    override fun getMinWidth(): Float {
        if (widget != null && disableX) {
            invalidate()
            return widget.minWidth
        }
        return super.getMinWidth()
    }

    override fun getMinHeight(): Float {
        if (widget != null && disableY) {
            invalidate()
            return widget.minHeight
        }
        return super.getMinHeight()
    }
}