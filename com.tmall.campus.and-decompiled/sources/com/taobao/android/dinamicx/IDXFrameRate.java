package com.taobao.android.dinamicx;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXFrameRate {
    void postMainLooper(Runnable runnable, long... jArr);

    void removeAllMainLooperCallbacks();

    void removeMainLooperCallback(Runnable runnable);
}
