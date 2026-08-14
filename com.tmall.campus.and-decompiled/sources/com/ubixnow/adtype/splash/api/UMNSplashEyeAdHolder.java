package com.ubixnow.adtype.splash.api;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.ubixnow.network.gdt.SplashZoomOutManager;
import com.ubixnow.ooooo.o000Oo0;
import com.ubixnow.ooooo.oO00o00O;

/* JADX INFO: loaded from: classes7.dex */
public class UMNSplashEyeAdHolder extends o000Oo0 {
    public static final String TAG = "----SplashPlusManger";
    public static int platformId = 1;

    public static View getSplashView(Activity activity) {
        int i = platformId;
        if (i == 1) {
            loadPangle(activity);
            return null;
        }
        if (i != 2) {
            return null;
        }
        loadGdt(activity);
        return null;
    }

    private static View loadGdt(Activity activity) {
        try {
            return (View) SplashZoomOutManager.class.getMethod("getSplashView", Activity.class).invoke(SplashZoomOutManager.class.getDeclaredMethod("getInstance", Context.class).invoke(SplashZoomOutManager.class, activity.getBaseContext()), activity);
        } catch (Exception e) {
            oO00o00O.OooO0O0("-----getSplashView ", "====Exception " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    private static View loadPangle(Activity activity) {
        try {
            Class<?> cls = Class.forName("com.ubixnow.network.pangle.SplashClickEyeManager");
            return (View) cls.getMethod("startSplashClickEye", Activity.class).invoke(cls.getDeclaredMethod("getInstance", new Class[0]).invoke(cls, new Object[0]), activity);
        } catch (Exception e) {
            oO00o00O.OooO0O0("-----getSplashView loadPangle: ", "====Exception " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public static void setSplashView() {
    }
}
