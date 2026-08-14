package com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c;

import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.c.e */
/* JADX INFO: loaded from: classes7.dex */
public class C23339e {

    /* JADX INFO: renamed from: a */
    private static Rect f73053a;

    /* JADX INFO: renamed from: a */
    public static Rect m80278a(Context context) {
        DisplayMetrics displayMetrics;
        try {
            if (f73053a == null && (displayMetrics = context.getResources().getDisplayMetrics()) != null) {
                f73053a = new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f73053a;
    }

    /* JADX INFO: renamed from: a */
    public static Rect m80279a(View view) {
        int[] iArr = {Integer.MAX_VALUE, Integer.MAX_VALUE};
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m80280b(Context context) {
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            return ((Boolean) powerManager.getClass().getMethod("isScreenOn", new Class[0]).invoke(powerManager, new Object[0])).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m80281b(View view) {
        try {
            PowerManager powerManager = (PowerManager) view.getContext().getSystemService("power");
            return ((Boolean) powerManager.getClass().getMethod("isScreenOn", new Class[0]).invoke(powerManager, new Object[0])).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }
}
