package com.taobao.android.weex_framework.util;

import androidx.annotation.RestrictTo;
import com.taobao.android.weex_framework.pool.thread.ICancellable;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public abstract class RunnableEx extends ICancellable implements Runnable {
    private static final String LOG_TAG = "RunnableEx.run";
    private volatile String mTag = LOG_TAG;

    public void onError(Throwable th) {
    }

    public abstract void safeRun() throws Exception;

    public void setTag(String str) {
        this.mTag = str;
    }

    public String getTag() {
        return this.mTag;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (isCancelled()) {
                return;
            }
            safeRun();
        } catch (Throwable th) {
            MUSLog.m78527e(this.mTag, th);
            onError(th);
        }
    }
}
