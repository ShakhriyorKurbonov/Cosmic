package com.example.cosmic.other.util

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

class SpaceItemDecoration(private val top:Int,
                              private val bottom:Int,
                              private val start:Int,
                              private val end:Int): RecyclerView.ItemDecoration() {
    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        outRect.top=top
        outRect.bottom=bottom
        outRect.left=start
        outRect.right=end

    }
}