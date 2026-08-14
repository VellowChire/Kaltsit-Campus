package com.taobao.android.dinamic;

import android.app.Application;
import com.taobao.android.dinamic.dinamic.DinamicAppMonitor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicDefaultApplication {
    private static Application sApplication;

    public static synchronized Application getApplication() {
        try {
            if (sApplication == null) {
                sApplication = getSystemApp();
            }
        } catch (Throwable th) {
            throw th;
        }
        return sApplication;
    }

    private static Application getSystemApp() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            Field declaredField = cls.getDeclaredField("mInitialApplication");
            declaredField.setAccessible(true);
            return (Application) declaredField.get(declaredMethod.invoke(null, new Object[0]));
        } catch (Exception unused) {
            DinamicAppMonitor appMonitor = DRegisterCenter.shareCenter().getAppMonitor();
            if (appMonitor != null) {
                appMonitor.counter_commit(Dinamic.TAG, "getApplication", 1.0d);
            }
            return null;
        }
    }
}
