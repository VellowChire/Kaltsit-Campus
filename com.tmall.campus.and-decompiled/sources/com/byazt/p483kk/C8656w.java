package com.byazt.p483kk;

import android.content.Context;
import android.util.DisplayMetrics;
import com.byazt.p420hs.C8155a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kk.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1569, 80})
public class C8656w {

    /* JADX INFO: renamed from: a */
    public static int f38293a = -1;

    /* JADX INFO: renamed from: dt */
    public static int f38294dt = -1;

    /* JADX INFO: renamed from: i */
    public static int f38295i = -1;

    /* JADX INFO: renamed from: t */
    public static float f38296t = -1.0f;

    /* JADX INFO: renamed from: vf */
    public static float f38297vf = -1.0f;

    static {
        m40045vf(C8155a.getContext());
    }

    /* JADX INFO: renamed from: vf */
    public static void m40045vf(Context context) {
        Context context2 = context == null ? C8155a.getContext() : context;
        if (context2 == null) {
            return;
        }
        DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
        f38297vf = displayMetrics.density;
        f38293a = displayMetrics.densityDpi;
        f38296t = displayMetrics.scaledDensity;
        f38294dt = displayMetrics.widthPixels;
        f38295i = displayMetrics.heightPixels;
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            int i = f38294dt;
            int i2 = f38295i;
            if (i > i2) {
                f38294dt = i2;
                f38295i = i;
                return;
            }
            return;
        }
        int i3 = f38294dt;
        int i4 = f38295i;
        if (i3 < i4) {
            f38294dt = i4;
            f38295i = i3;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m40044vf(Context context, float f) {
        m40045vf(context);
        float fM40041dt = m40041dt(context);
        if (fM40041dt <= 0.0f) {
            fM40041dt = 1.0f;
        }
        return (int) ((f / fM40041dt) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static int m40039a(Context context) {
        m40045vf(context);
        return f38294dt;
    }

    /* JADX INFO: renamed from: t */
    public static int m40043t(Context context) {
        m40045vf(context);
        return f38295i;
    }

    /* JADX INFO: renamed from: dt */
    public static float m40041dt(Context context) {
        m40045vf(context);
        return f38297vf;
    }

    /* JADX INFO: renamed from: i */
    public static int m40042i(Context context) {
        m40045vf(context);
        return f38293a;
    }

    /* JADX INFO: renamed from: a */
    public static int m40040a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
