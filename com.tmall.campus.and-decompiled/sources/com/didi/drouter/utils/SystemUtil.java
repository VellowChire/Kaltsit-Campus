package com.didi.drouter.utils;

import android.app.Application;
import android.util.Log;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class SystemUtil {
    public static boolean isDebug;
    public static Application sApplication;

    public static Application getApplication() {
        return sApplication;
    }

    public static void setApplication(Application application) {
        if (application != null) {
            initDebug(application);
            sApplication = application;
        }
    }

    public static void initDebug(Application application) {
        if (sApplication != null) {
            return;
        }
        try {
            isDebug = (application.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
        }
        Log.d("DRouterCore", "drouter is debug: " + isDebug);
    }
}
