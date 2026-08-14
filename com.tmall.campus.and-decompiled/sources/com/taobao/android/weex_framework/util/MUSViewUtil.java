package com.taobao.android.weex_framework.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSViewUtil {
    private static final int YOGA_AT_MOST = 2;
    private static final int YOGA_EXACTLY = 1;
    private static final int YOGA_UNSPECIFIED = 0;
    private static volatile float sScreenDensity = -1.0f;
    private static volatile int sScreenHeight;
    private static volatile int sScreenWidth;

    public static void preloadClass() {
    }

    public static int yogaToAndroidMode(int i) {
        if (i != 1) {
            return i != 2 ? 0 : Integer.MIN_VALUE;
        }
        return 1073741824;
    }

    public static int getStatusBarHeight(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return -1;
    }

    public static int getNavigationBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static float getScreenDensity(@NonNull Context context) {
        if (sScreenDensity < 0.0f) {
            sScreenDensity = context.getResources().getDisplayMetrics().density;
        }
        return sScreenDensity;
    }

    public static int getScreenWidth(@NonNull Context context) {
        if (sScreenWidth == 0) {
            sScreenWidth = getScreenWidthNoCache(context);
        }
        return sScreenWidth;
    }

    @Deprecated
    public static int getScreenWidthNoCache(@NonNull Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        if (windowManager != null) {
            int i = Build.VERSION.SDK_INT;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            if ((context instanceof Activity) && i >= 28 && ((Activity) context).isInMultiWindowMode()) {
                return Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
            return displayMetrics.widthPixels;
        }
        if (context.getResources().getConfiguration().orientation == 2) {
            return context.getResources().getDisplayMetrics().heightPixels;
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int getScreenHeight(@NonNull Context context) {
        if (sScreenHeight == 0) {
            sScreenHeight = getScreenHeightNoCache(context);
        }
        return sScreenHeight;
    }

    @Deprecated
    public static int getScreenHeightNoCache(@NonNull Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        if (windowManager != null) {
            int i = Build.VERSION.SDK_INT;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            if ((context instanceof Activity) && i >= 28 && ((Activity) context).isInMultiWindowMode()) {
                return Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
            return displayMetrics.heightPixels;
        }
        if (context.getResources().getConfiguration().orientation == 2) {
            return context.getResources().getDisplayMetrics().widthPixels;
        }
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static void updateScreenConst(int i, int i2, float f) {
        sScreenWidth = i;
        sScreenHeight = i2;
        sScreenDensity = f;
    }
}
