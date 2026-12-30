package com.example.mashop.Helper

import android.view.View
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/** Keeps a screen clear of the status bar, navigation bar and keyboard (Android 15 draws behind them). */
fun View.keepClearOfSystemBars() {
    val own = Insets.of(paddingLeft, paddingTop, paddingRight, paddingBottom)
    ViewCompat.setOnApplyWindowInsetsListener(this) { view, windowInsets ->
        val bars = windowInsets.getInsets(
            WindowInsetsCompat.Type.systemBars() or
                WindowInsetsCompat.Type.displayCutout() or
                WindowInsetsCompat.Type.ime()
        )
        view.setPadding(
            own.left + bars.left, own.top + bars.top, own.right + bars.right, own.bottom + bars.bottom
        )
        WindowInsetsCompat.CONSUMED
    }
}
