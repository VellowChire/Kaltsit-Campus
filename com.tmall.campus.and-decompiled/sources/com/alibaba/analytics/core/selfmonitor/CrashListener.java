package com.alibaba.analytics.core.selfmonitor;

/* JADX INFO: loaded from: classes2.dex */
public interface CrashListener {
    void onCrash(Thread thread, Throwable th);
}
