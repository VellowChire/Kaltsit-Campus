package com.taobao.analysis.p1452v3;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoGlobal {
    public static volatile Context context;

    public static void setContext(Context context2) {
        context = context2;
    }

    public static Context retrieveContext() {
        if (context != null) {
            return context;
        }
        synchronized (FalcoGlobal.class) {
            if (context != null) {
                return context;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                context = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return context;
        }
    }
}
