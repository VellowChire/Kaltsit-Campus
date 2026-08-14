package com.alibaba.android.bindingx.core;

import android.util.Log;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class LogProxy {
    public static boolean sEnableLog = false;

    public static void enableLogIfNeeded(Map<String, Object> map) {
        Object obj;
        boolean zEquals;
        if (map == null || (obj = map.get("debug")) == null) {
            return;
        }
        if (obj instanceof Boolean) {
            zEquals = ((Boolean) obj).booleanValue();
        } else {
            zEquals = obj instanceof String ? "true".equals((String) obj) : false;
        }
        sEnableLog = zEquals;
    }

    /* JADX INFO: renamed from: v */
    public static void m1877v(String str) {
        if (sEnableLog) {
            Log.v("BindingX", str);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1874d(String str) {
        if (sEnableLog) {
            Log.d("BindingX", str);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m1878w(String str) {
        if (sEnableLog) {
            Log.w("BindingX", str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1875e(String str) {
        if (sEnableLog) {
            Log.e("BindingX", str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1876e(String str, Throwable th) {
        if (sEnableLog) {
            Log.e("BindingX", str, th);
        }
    }
}
