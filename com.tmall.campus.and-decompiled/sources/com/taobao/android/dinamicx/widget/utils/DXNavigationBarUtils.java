package com.taobao.android.dinamicx.widget.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.anythink.core.common.p202v.C5202p;
import com.taobao.android.dinamicx.asyncrender.ViewContext;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes6.dex */
public class DXNavigationBarUtils {
    public static int getNavigationBarHeight(Context context) {
        if (context == null) {
            return 0;
        }
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
        DXLog.m78477e("shandian", "navigationBarHeight " + dimensionPixelSize);
        return dimensionPixelSize;
    }

    public static boolean isNavigationBarShown(Context context) {
        int visibility;
        Activity activity = ViewContext.getActivity(context);
        View viewFindViewById = activity != null ? activity.findViewById(R.id.navigationBarBackground) : null;
        return (viewFindViewById == null || (visibility = viewFindViewById.getVisibility()) == 8 || visibility == 4) ? false : true;
    }

    public static int getCurrentNavigationBarHeight(Context context) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            if (isNavigationBarShown(context)) {
                return getNavigationBarHeight(context);
            }
            return 0;
        }
        return getNavigationBarHeight(context);
    }

    public static int getContentHeight(Context context) {
        if (context == null) {
            return -1;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels - getCurrentNavigationBarHeight(context);
    }

    public static int getStatusBarHeight(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
        } catch (Exception e) {
            Log.e(C5202p.f17777a, "getStatusBarHeight error", e);
            return 0;
        }
    }
}
