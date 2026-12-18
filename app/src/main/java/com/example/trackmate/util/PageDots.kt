package com.example.trackmate.util

import android.view.View
import android.widget.LinearLayout
import androidx.viewpager2.widget.ViewPager2
import com.example.trackmate.R
import kotlin.math.roundToInt

// shows how many pages the pager has and which one is open; nothing for a single page
fun LinearLayout.bindPageDots(pager: ViewPager2, count: Int) {
    // recycled post rows bind again, so the old pager callback has to go
    (getTag(R.id.page_dots_callback) as? Pair<*, *>)?.let { (oldPager, oldCallback) ->
        (oldPager as ViewPager2).unregisterOnPageChangeCallback(oldCallback as ViewPager2.OnPageChangeCallback)
    }
    removeAllViews()
    visibility = if (count > 1) View.VISIBLE else View.GONE
    if (count < 2) {
        setTag(R.id.page_dots_callback, null)
        return
    }
    val density = resources.displayMetrics.density
    val size = (7 * density).roundToInt()
    val gap = (3 * density).roundToInt()
    repeat(count) {
        addView(View(context).apply {
            setBackgroundResource(R.drawable.page_dot)
            layoutParams = LinearLayout.LayoutParams(size, size).apply { setMargins(gap, 0, gap, 0) }
        })
    }
    val callback = object : ViewPager2.OnPageChangeCallback() {
        override fun onPageSelected(position: Int) {
            for (i in 0 until childCount) {
                getChildAt(i).apply {
                    isSelected = i == position
                    alpha = if (i == position) 1f else 0.45f
                }
            }
        }
    }
    pager.registerOnPageChangeCallback(callback)
    setTag(R.id.page_dots_callback, pager to callback)
    callback.onPageSelected(pager.currentItem)
}
