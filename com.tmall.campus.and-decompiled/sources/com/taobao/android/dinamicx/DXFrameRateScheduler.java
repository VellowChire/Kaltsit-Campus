package com.taobao.android.dinamicx;

/* JADX INFO: loaded from: classes6.dex */
public class DXFrameRateScheduler {
    static IDXFrameRate idxFrameRate;

    public static void postMainLooperByFrame(Runnable runnable, long... jArr) {
        IDXFrameRate iDXFrameRate = idxFrameRate;
        if (iDXFrameRate != null) {
            iDXFrameRate.postMainLooper(runnable, jArr);
        } else {
            runnable.run();
        }
    }

    public static void removeMainLooperCallback(Runnable runnable) {
        IDXFrameRate iDXFrameRate = idxFrameRate;
        if (iDXFrameRate != null) {
            iDXFrameRate.removeMainLooperCallback(runnable);
        }
    }

    public static void removeAllMainLooperCallbacks() {
        IDXFrameRate iDXFrameRate = idxFrameRate;
        if (iDXFrameRate != null) {
            iDXFrameRate.removeAllMainLooperCallbacks();
        }
    }
}
