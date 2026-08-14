package com.alibaba.android.umbrella.link;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class LinkLogWorker {

    @Nullable
    public Handler handler = null;

    public LinkLogWorker() {
        new HandlerThread("UM_SDK_LINK_LOG", 10) { // from class: com.alibaba.android.umbrella.link.LinkLogWorker.1
            @Override // android.os.HandlerThread
            public void onLooperPrepared() {
                super.onLooperPrepared();
                Looper looper = getLooper();
                if (looper == null) {
                    Log.w("LinkLogWorker", "onLooperPrepared:  but looper == null, ");
                } else {
                    LinkLogWorker.this.handler = new Handler(looper);
                }
            }
        }.start();
    }

    public void runNonBlocking(SafetyRunnable safetyRunnable) {
        Handler handler = this.handler;
        if (handler == null) {
            Log.w("LinkLogWorker", "submit:  but handler == null");
            safetyRunnable.run();
        } else {
            handler.post(safetyRunnable);
        }
    }

    public static abstract class SafetyRunnable implements Runnable {
        public abstract void runSafety();

        @Override // java.lang.Runnable
        public void run() {
            try {
                runSafety();
            } catch (Throwable th) {
                Log.e("LinkLogWorker", "SafetyRunnable catch exception", th);
            }
        }
    }
}
