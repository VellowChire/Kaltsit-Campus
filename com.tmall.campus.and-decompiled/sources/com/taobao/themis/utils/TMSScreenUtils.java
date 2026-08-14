package com.taobao.themis.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public class TMSScreenUtils {
    public static float sScale;
    public static int sScreenHeight;
    public static int sScreenWidth;

    public static int dip2px(Context context, float f) {
        initScale(context);
        return (int) ((f * sScale) + 0.5f);
    }

    public static void initScale(Context context) {
        try {
            if (sScale == 0.0f) {
                sScale = context.getResources().getDisplayMetrics().density;
            }
        } catch (Throwable th) {
            Log.e("ScreenUtils", "initScale fail", th);
        }
    }

    public static int px2dip(Context context, int i) {
        initScale(context);
        return (int) ((i / sScale) + 0.5f);
    }

    public static int getScreenWidth(Context context) {
        int i = context.getResources().getDisplayMetrics().widthPixels;
        sScreenWidth = i;
        return i;
    }

    public static int getScreenHeight(Context context) {
        int i = context.getResources().getDisplayMetrics().heightPixels;
        sScreenHeight = i;
        return i;
    }

    public static int getStatusBarHeight(Context context) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
        if (dimensionPixelSize >= 3 || !(context instanceof Activity)) {
            return dimensionPixelSize;
        }
        try {
            Rect rect = new Rect();
            ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            return rect.top;
        } catch (Throwable th) {
            Log.e("ScreenUtils", "getStatusBarHeight fail", th);
            return dimensionPixelSize;
        }
    }
}
