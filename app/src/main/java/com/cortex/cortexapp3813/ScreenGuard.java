package com.cortex.cortexapp3813;

import android.app.Activity;
import android.view.WindowManager;

/**
 * ScreenGuard — يمنع لقطات الشاشة وتسجيل الشاشة ويخفي معاينة التطبيق في قائمة التطبيقات المفتوحة
 */
public final class ScreenGuard {
    private ScreenGuard() {}

    public static void apply(Activity activity) {
        if (activity != null && activity.getWindow() != null) {
            activity.getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_SECURE,
                WindowManager.LayoutParams.FLAG_SECURE
            );
        }
    }
}
