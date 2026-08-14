package com.taobao.android.dinamic.property;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.log.DinamicLog;

/* JADX INFO: loaded from: classes6.dex */
public class ScreenTool {
    private static float DENSITY = -1.0f;
    private static int HEIGHT_SCREEN = -1;
    private static final String SUFFIX_AP = "ap";
    private static final String SUFFIX_NP = "np";
    private static final int WIDTH_REFER = 375;
    private static int WIDTH_SCREEN = -1;

    public static int getPx(Context context, Object obj, int i) {
        if (obj == null) {
            return i;
        }
        String lowerCase = String.valueOf(obj).toLowerCase();
        if (TextUtils.isEmpty(lowerCase)) {
            if (Dinamic.isDebugable()) {
                DinamicLog.m78462d(Dinamic.TAG, "size属性为空字符串");
            }
            return i;
        }
        try {
            int screenWidth = getScreenWidth(context);
            float density = getDensity(context);
            if (lowerCase.contains("np")) {
                return (int) (Float.parseFloat(lowerCase.replace("np", "")) * density);
            }
            if (lowerCase.contains("ap")) {
                return Math.round(screenWidth * (Float.parseFloat(lowerCase.replace("ap", "")) / 375.0f));
            }
            return Math.round(screenWidth * (Float.parseFloat(lowerCase) / 375.0f));
        } catch (NumberFormatException unused) {
            if (Dinamic.isDebugable()) {
                DinamicLog.m78469w(Dinamic.TAG, (String) obj, "写法错误，解析出错");
            }
            return i;
        }
    }

    private static float getDensity(Context context) {
        if (DENSITY < 0.0f) {
            DENSITY = context.getResources().getDisplayMetrics().density;
        }
        return DENSITY;
    }

    public static int getScreenWidth(Context context) {
        if (WIDTH_SCREEN < 0) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            WIDTH_SCREEN = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        return WIDTH_SCREEN;
    }

    public static int getScreenHeight(Context context) {
        if (HEIGHT_SCREEN < 0) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HEIGHT_SCREEN = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        return HEIGHT_SCREEN;
    }

    public static int dip2px(Context context, float f) {
        return (int) (f * context.getResources().getDisplayMetrics().density);
    }

    public static int px2sp(Context context, float f) {
        return (int) (f / context.getResources().getDisplayMetrics().scaledDensity);
    }

    public static int sp2px(Context context, float f) {
        return (int) (f * context.getResources().getDisplayMetrics().scaledDensity);
    }

    public static void forceResetScreenSize() {
        WIDTH_SCREEN = -1;
        DENSITY = -1.0f;
        if (Dinamic.getContext() != null) {
            getScreenWidth(Dinamic.getContext());
            getDensity(Dinamic.getContext());
        }
    }

    public static boolean checkScreenWidthChanged() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context context = Dinamic.getContext();
        return (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null || Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) == getScreenWidth(context)) ? false : true;
    }
}
