package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.q */
/* JADX INFO: loaded from: classes7.dex */
public class C23326q {

    /* JADX INFO: renamed from: a */
    private static volatile C23326q f72935a;

    /* JADX INFO: renamed from: b */
    private static final Object f72936b = new Object();

    private C23326q() {
    }

    /* JADX INFO: renamed from: a */
    public static int m80160a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static C23326q m80161a() {
        if (f72935a == null) {
            synchronized (f72936b) {
                try {
                    if (f72935a == null) {
                        f72935a = new C23326q();
                    }
                } finally {
                }
            }
        }
        return f72935a;
    }

    /* JADX INFO: renamed from: b */
    public static float m80162b(Context context) {
        try {
            return context.getResources().getDisplayMetrics().densityDpi;
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m80163b(float f) {
        return (int) (f * Resources.getSystem().getDisplayMetrics().xdpi * 0.013888889f);
    }

    /* JADX INFO: renamed from: c */
    public static int m80164c(float f) {
        return (int) ((f / Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: d */
    public static int m80165d(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* JADX INFO: renamed from: i */
    public static int m80166i(Context context) {
        try {
            try {
                Class<?> cls = Class.forName("com.android.internal.R$dimen");
                return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
            } catch (Exception unused) {
                return (int) (m80161a().m80168a(context) * 37.0f);
            }
        } catch (Exception unused2) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m80167j(Context context) {
        try {
            if (!(context instanceof Activity)) {
                return 0;
            }
            Rect rect = new Rect();
            ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            return rect.top;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public float m80168a(Context context) {
        try {
            return context.getApplicationContext().getResources().getDisplayMetrics().density;
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: c */
    public int m80169c(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* JADX INFO: renamed from: d */
    public int m80170d(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return point.y;
    }

    /* JADX INFO: renamed from: e */
    public int m80171e(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return point.x;
    }

    /* JADX INFO: renamed from: f */
    public int m80172f(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    /* JADX INFO: renamed from: g */
    public int m80173g(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    /* JADX INFO: renamed from: h */
    public int m80174h(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }
}
