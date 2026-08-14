package com.beizi.fusion;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.beizi.fusion.jn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6318jn {

    /* JADX INFO: renamed from: com.beizi.fusion.jn$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m22449a(Context context, float f) {
            float fM22442a = AbstractC6318jn.m22442a(context);
            if (fM22442a > 0.0f) {
                return (int) ((f * fM22442a) + 0.5f);
            }
            return 0;
        }

        /* JADX INFO: renamed from: b */
        public static int m22451b(Context context, float f) {
            float fM22442a = AbstractC6318jn.m22442a(context);
            if (fM22442a > 0.0f) {
                return (int) ((f / fM22442a) + 0.5f);
            }
            return 0;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m22450a(View view, int i) {
            if (view == null) {
                return false;
            }
            view.getLocationOnScreen(new int[2]);
            if (view.getVisibility() == 0 && view.getParent() != null && view.hasWindowFocus()) {
                Rect rect = new Rect();
                if (!view.getGlobalVisibleRect(rect)) {
                    return false;
                }
                int iHeight = rect.height() * rect.width();
                int height = view.getHeight() * view.getWidth();
                if (height > 0 && iHeight * 100 >= i * height) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static float m22442a(Context context) {
        if (context == null) {
            return 0.0f;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        if (windowManager == null || windowManager.getDefaultDisplay() == null) {
            return 0.0f;
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.density;
    }

    /* JADX INFO: renamed from: b */
    public static int m22443b(Context context) {
        if (context == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        if (windowManager == null || windowManager.getDefaultDisplay() == null) {
            return 0;
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }

    /* JADX INFO: renamed from: c */
    public static int m22444c(Context context) {
        Configuration configuration;
        if (context == null || context.getResources() == null || (configuration = context.getResources().getConfiguration()) == null) {
            return 0;
        }
        return configuration.orientation;
    }

    /* JADX INFO: renamed from: d */
    public static int m22445d(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    /* JADX INFO: renamed from: e */
    public static int m22446e(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return a.m22451b(context, displayMetrics.heightPixels);
    }

    /* JADX INFO: renamed from: f */
    public static int m22447f(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    /* JADX INFO: renamed from: g */
    public static int m22448g(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return a.m22451b(context, displayMetrics.widthPixels);
    }
}
