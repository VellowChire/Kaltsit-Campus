package com.taobao.android.weex_framework.jni;

import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexErrorType;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.util.CallingNative;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.WeexLog;
import com.taobao.android.weex_framework.util.WeexTracing;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@CallingNative
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSCommonNativeBridge {
    static volatile boolean sInit = false;
    private static final Object sSoLock = new Object();

    public static void afterLoadSoInit() {
    }

    private static native void callRequestData(byte[] bArr, int i, String str, Map<String, String> map, long j);

    @AnyThread
    private static native boolean nativeHasGlobalJSBindingPlugin(String str);

    @AnyThread
    private static native void nativeRegisterUINodeCustomMeasure(MUSValue mUSValue);

    public static native void nativeWx_Trace_End(String str);

    public static native void nativeWx_Trace_Event0(String str);

    public static native void nativeWx_Trace_Event1(String str, String str2, String str3);

    public static native void nativeWx_Trace_Event2(String str, String str2, String str3, String str4, String str5);

    public static native long nativeWx_Trace_Event_AsyncID();

    public static native void nativeWx_Trace_Event_Async_Begin0(String str, long j);

    public static native void nativeWx_Trace_Event_Async_Begin1(String str, long j, String str2, String str3);

    public static native void nativeWx_Trace_Event_Async_End0(String str, long j);

    public static native void nativeWx_Trace_Event_Async_End1(String str, long j, String str2, String str3);

    public static native void nativeWx_Trace_Event_Flow_Begin0(String str, long j);

    public static native void nativeWx_Trace_Event_Flow_End0(String str, long j);

    public static native void nativeWx_Trace_Event_Flow_Step0(String str, long j);

    public static native void nativeWx_Trace_Event_Instant1(String str, String str2, String str3);

    public static native void nativeWx_Trace_startRecord();

    public static native void nativeWx_Trace_stopRecord();

    public static Object loadSoLock() {
        return sSoLock;
    }

    public static void loadSo() {
        synchronized (loadSoLock()) {
            if (sInit) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= 3) {
                    break;
                }
                try {
                    WeexTracing.sysTraceBegin("loadCppSo");
                    System.loadLibrary("c++_shared");
                    WeexTracing.sysTraceEnd();
                    WeexTracing.sysTraceBegin("loadQjsSo");
                    System.loadLibrary("quickjs");
                    WeexTracing.sysTraceEnd();
                    WeexTracing.sysTraceBegin("loadWxfSo");
                    System.loadLibrary("weex_framework");
                    WeexTracing.sysTraceEnd();
                    sInit = true;
                    break;
                } catch (Throwable th) {
                    MUSLog.m78526e("loadSo", "MUSCommonNativeBridge.loadSo failed", th);
                    if (!(th instanceof ConcurrentModificationException)) {
                        try {
                            if (WeexAdapterFactory.getExceptionAdapter() != null) {
                                WeexAdapterFactory.getExceptionAdapter().reportWXEnvException(WeexErrorType.SO_LOAD_FAIL, "DEFAULT", "c++/quickjs/weex_framework loadLibrary error", MUSLog.exceptionToMsg(th));
                            }
                        } catch (Throwable th2) {
                            Log.e("INITSO", "error", th2);
                        }
                    } else {
                        try {
                            Thread.sleep(30L);
                        } catch (InterruptedException unused) {
                        }
                        i++;
                    }
                }
            }
        }
    }

    @AnyThread
    public static boolean isWeexInit() {
        return sInit;
    }

    @AnyThread
    public static boolean registerUINodeCustomMeasure(MUSValue mUSValue) {
        try {
            nativeRegisterUINodeCustomMeasure(mUSValue);
            return true;
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78527e("registerUINodeCustomMeasure error", e);
            return false;
        }
    }

    public static void callSafeRequestData(byte[] bArr, int i, String str, Map<String, String> map, long j) {
        try {
            callRequestData(bArr, i, str, map, j);
        } catch (UnsatisfiedLinkError e) {
            WeexLog.m78537e(-1, "Native", "callSafeRequestData").error(1, MUSLog.exceptionToMsg(e)).done();
        }
    }

    @AnyThread
    public static boolean hasGlobalJSBindingPlugin(String str) {
        try {
            return nativeHasGlobalJSBindingPlugin(str);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78527e("hasGlobalJSBindingPlugin error", e);
            return false;
        }
    }
}
