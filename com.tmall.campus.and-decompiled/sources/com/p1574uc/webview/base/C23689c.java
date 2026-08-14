package com.p1574uc.webview.base;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.uc.webview.base.c */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23689c {

    /* JADX INFO: renamed from: a */
    public long f74075a = System.currentTimeMillis();

    /* JADX INFO: renamed from: b */
    private long f74076b = SystemClock.currentThreadTimeMillis();

    public final String toString() {
        return String.format("milis: %d/%d", Long.valueOf(m81553a()), Long.valueOf(SystemClock.currentThreadTimeMillis() - this.f74076b));
    }

    /* JADX INFO: renamed from: a */
    public final long m81553a() {
        return System.currentTimeMillis() - this.f74075a;
    }
}
