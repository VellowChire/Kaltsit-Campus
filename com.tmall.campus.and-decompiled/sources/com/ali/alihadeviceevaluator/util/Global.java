package com.ali.alihadeviceevaluator.util;

import android.app.Application;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class Global {
    public static volatile Application context = null;
    public static Handler handler = null;
    public static boolean isRunning64Bit = true;

    public static Application retrieveContext() {
        if (context != null) {
            return context;
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
            return (Application) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return context;
        }
    }
}
