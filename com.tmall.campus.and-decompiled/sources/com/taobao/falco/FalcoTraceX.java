package com.taobao.falco;

import android.os.Build;
import android.os.Trace;
import com.mxchip.nordicscanner.ScanResult;
import com.taobao.analysis.util.Switcher;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoTraceX {
    public static final boolean sTraceOpen;

    static {
        boolean zIsFalcoTraceEnable = Switcher.isFalcoTraceEnable();
        sTraceOpen = zIsFalcoTraceEnable;
        if (zIsFalcoTraceEnable) {
            enableSystrace();
        }
    }

    public static void enableSystrace() {
        try {
            Method declaredMethod = Class.forName("android.os.Trace").getDeclaredMethod("setAppTracingAllowed", Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, Boolean.TRUE);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void beginSection(String str, String str2) {
        if (sTraceOpen) {
            String str3 = str + "_" + str2;
            Trace.beginSection(str3.substring(0, Math.min(str3.length(), ScanResult.TX_POWER_NOT_PRESENT)));
        }
    }

    public static void endSection() {
        if (sTraceOpen) {
            Trace.endSection();
        }
    }

    public static void beginAsyncSection(String str, String str2, int i) {
        if (!sTraceOpen || Build.VERSION.SDK_INT < 29) {
            return;
        }
        String str3 = str + "_" + str2;
        Trace.beginAsyncSection(str3.substring(0, Math.min(str3.length(), ScanResult.TX_POWER_NOT_PRESENT)), i);
    }

    public static void endAsyncSection(String str, String str2, int i) {
        if (!sTraceOpen || Build.VERSION.SDK_INT < 29) {
            return;
        }
        String str3 = str + "_" + str2;
        Trace.endAsyncSection(str3.substring(0, Math.min(str3.length(), ScanResult.TX_POWER_NOT_PRESENT)), i);
    }
}
