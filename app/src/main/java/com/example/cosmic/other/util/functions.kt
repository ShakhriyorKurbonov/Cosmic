package com.example.cosmic.other.util

import android.content.Context
import android.graphics.Color
import android.util.TypedValue
import android.view.View
import android.view.Window
import androidx.core.view.WindowCompat
import androidx.fragment.app.Fragment

fun Window.makeStatusBarTransparent(withDarkIcons: Boolean = true) {
    var flags = View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
    if (withDarkIcons) {
        flags = flags or View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }

    decorView.systemUiVisibility = flags
    statusBarColor = Color.TRANSPARENT
    // bottom navigation bar
    WindowCompat.setDecorFitsSystemWindows(this, false)
}

fun Fragment.makeStatusBarTransparent() {
    activity?.window?.makeStatusBarTransparent()
}





 fun viewVisibility(viewList: List<View>,itemVisiblePosition:Int){
    for (i in 0..viewList.size-1){
        if (i==itemVisiblePosition){
            viewList[i].visibility= View.VISIBLE
        }else{
            viewList[i].visibility= View.GONE
        }
    }
}
 fun viewVisibility(viewList: List<View>,firstItemVisiblePosition:Int,lastItemVisiblePosition:Int){
    for (i in 0..viewList.size-1){
        if (i==firstItemVisiblePosition||i==lastItemVisiblePosition){
            viewList[i].visibility= View.VISIBLE
        }else{
            viewList[i].visibility= View.GONE
        }
    }
}
 fun viewVisibility(viewList: List<View>,isVisible: Boolean){
    viewList.forEach {
        if (isVisible){
            it.visibility= View.VISIBLE
        }else{
            it.visibility= View.GONE
        }
    }
}

fun Float.toPx(context: Context): Int{
    return TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_DIP,this,context.resources.displayMetrics
    ).toInt()
}