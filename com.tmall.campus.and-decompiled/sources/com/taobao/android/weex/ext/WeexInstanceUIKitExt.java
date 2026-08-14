package com.taobao.android.weex.ext;

import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.MUSMonitorInfo;
import com.taobao.android.weex_framework.monitor.MUSMonitor;

/* JADX INFO: loaded from: classes6.dex */
public interface WeexInstanceUIKitExt {

    public interface NativeEventCallback {
        @MainThread
        void onNativeEvent(String str, String str2);
    }

    public interface OnNativeStateChangeListener {
        @MainThread
        void onNativeStateChange(String str, String str2);
    }

    @AnyThread
    void addInstanceEnv(String str, String str2);

    @MainThread
    void fireNativeEvent(String str, String str2);

    MUSMonitor getMonitor();

    MUSMonitorInfo getMonitorInfo();

    @MainThread
    String getNativeState(String str);

    @MainThread
    void registerNativeEventCallback(String str, MUSInstance.NativeEventCallback nativeEventCallback);

    @MainThread
    void registerNativeStateListener(String str, MUSInstance.OnNativeStateChangeListener onNativeStateChangeListener);

    @MainThread
    void removeNativeEventCallback(String str, MUSInstance.NativeEventCallback nativeEventCallback);

    void setMonitorDetailDims(String str, String str2);

    void setMonitorDetailTime(String str, long j);

    @MainThread
    void unregisterNativeStateListener(String str, MUSInstance.OnNativeStateChangeListener onNativeStateChangeListener);

    @MainThread
    void updateNativeState(String str, String str2);
}
