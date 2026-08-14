package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bb */
/* JADX INFO: loaded from: classes2.dex */
public class C5723bb {

    /* JADX INFO: renamed from: a */
    private static DisplayMetrics f21247a;

    /* JADX INFO: renamed from: b */
    private static float f21248b;

    /* JADX INFO: renamed from: a */
    public static Rect m18159a(Context context) {
        DisplayMetrics displayMetricsM18166f = m18166f(context);
        try {
            if (displayMetricsM18166f.widthPixels > displayMetricsM18166f.heightPixels) {
                return new Rect(0, 0, displayMetricsM18166f.heightPixels, displayMetricsM18166f.widthPixels);
            }
            return new Rect(0, 0, displayMetricsM18166f.widthPixels, displayMetricsM18166f.heightPixels);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m18160b(Context context) {
        return m18159a(context).width();
    }

    /* JADX INFO: renamed from: c */
    public static int m18163c(Context context) {
        return m18159a(context).height();
    }

    /* JADX INFO: renamed from: d */
    public static Rect m18164d(Context context) {
        DisplayMetrics displayMetricsM18166f = m18166f(context);
        return new Rect(0, 0, displayMetricsM18166f.widthPixels, displayMetricsM18166f.heightPixels);
    }

    /* JADX INFO: renamed from: e */
    public static float m18165e(Context context) {
        if (f21248b < 0.01d) {
            f21248b = m18166f(context).density;
        }
        return f21248b;
    }

    /* JADX INFO: renamed from: f */
    public static DisplayMetrics m18166f(Context context) {
        try {
            DisplayMetrics displayMetrics = f21247a;
            if (displayMetrics != null && displayMetrics.widthPixels > 0) {
                return displayMetrics;
            }
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            if (C5735bn.m18234a(context).m18245a() >= 17) {
                ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay().getRealMetrics(displayMetrics2);
            } else {
                ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay().getMetrics(displayMetrics2);
            }
            f21247a = displayMetrics2;
        } catch (Throwable th) {
            f21247a = new DisplayMetrics();
            C5743bv.m18291a().m18296a(th);
        }
        return f21247a;
    }

    /* JADX INFO: renamed from: a */
    public static int m18158a(Context context, int i) {
        try {
            return (int) (i / m18165e(context));
        } catch (Exception unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m18162b(Context context, int i) {
        try {
            return (int) (i * m18165e(context));
        } catch (Exception unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m18167g(Context context) {
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* JADX INFO: renamed from: a */
    public static int m18157a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: b */
    public static int m18161b(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
