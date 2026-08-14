package com.taobao.android.weex_framework.pool.thread;

import android.os.Looper;
import com.taobao.android.weex_framework.MUSDKInstance;

/* JADX INFO: loaded from: classes6.dex */
public interface IMUSHandler {
    Looper getLooper();

    void post(Runnable runnable);

    void post(Runnable runnable, MUSDKInstance mUSDKInstance);

    void postAtTime(Runnable runnable, Object obj, long j);

    void postDelayed(Runnable runnable, long j);

    void release();

    void removeCallbacks(Runnable runnable);

    void removeCallbacksAndMessages(Object obj);
}
