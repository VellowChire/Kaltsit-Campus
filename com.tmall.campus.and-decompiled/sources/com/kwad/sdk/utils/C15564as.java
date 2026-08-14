package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.Window;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.sdk.utils.as */
/* JADX INFO: loaded from: classes5.dex */
public final class C15564as {
    /* JADX INFO: renamed from: dC */
    public static boolean m71005dC(Context context) {
        Activity activityFromContext = C15668m.getActivityFromContext(context);
        if (activityFromContext != null) {
            Window window = activityFromContext.getWindow();
            z = (window.getAttributes().flags & 1024) == 1024;
            window.setFlags(1024, 1024);
        }
        return z;
    }

    /* JADX INFO: renamed from: dD */
    public static void m71006dD(Context context) {
        Activity activityFromContext = C15668m.getActivityFromContext(context);
        if (activityFromContext != null) {
            activityFromContext.getWindow().clearFlags(1024);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    /* JADX INFO: renamed from: dE */
    public static void m71007dE(Context context) {
        Activity activityFromContext = C15668m.getActivityFromContext(context);
        if (activityFromContext != null) {
            activityFromContext.setRequestedOrientation(0);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    /* JADX INFO: renamed from: dF */
    public static void m71008dF(Context context) {
        Activity activityFromContext = C15668m.getActivityFromContext(context);
        if (activityFromContext != null) {
            activityFromContext.setRequestedOrientation(1);
        }
    }

    /* JADX INFO: renamed from: VM */
    public static boolean m71004VM() {
        return isOrientationPortrait();
    }

    public static boolean isOrientationPortrait() {
        return ServiceProvider.m70651Ud().getApplicationContext().getResources().getConfiguration().orientation == 1;
    }

    /* JADX INFO: renamed from: i */
    public static void m71009i(Context context, boolean z) {
        try {
            Activity activityFromContext = C15668m.getActivityFromContext(context);
            if (activityFromContext == null) {
                return;
            }
            if (z) {
                activityFromContext.getWindow().getDecorView().setSystemUiVisibility(1792);
            } else {
                activityFromContext.getWindow().getDecorView().setSystemUiVisibility(3846);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
