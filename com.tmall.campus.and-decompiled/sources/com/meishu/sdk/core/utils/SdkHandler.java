package com.meishu.sdk.core.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes5.dex */
public class SdkHandler {
    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static final String TAG = "SdkHandler";
    private Handler mHandler;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.SdkHandler$b */
    public static class C16057b {

        /* JADX INFO: renamed from: a */
        public static final SdkHandler f60087a = new SdkHandler();
    }

    public static SdkHandler getInstance() {
        return C16057b.f60087a;
    }

    public static void runOnMainThread(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
            return;
        }
        Message messageObtain = Message.obtain(MAIN_HANDLER, runnable);
        try {
            messageObtain.setAsynchronous(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        messageObtain.sendToTarget();
    }

    public void postDelay(Runnable runnable, long j) {
        this.mHandler.postDelayed(runnable, j);
    }

    public void runOnUiThread(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.mHandler.post(runnable);
        }
    }

    private SdkHandler() {
        this.mHandler = new Handler(Looper.getMainLooper());
    }
}
