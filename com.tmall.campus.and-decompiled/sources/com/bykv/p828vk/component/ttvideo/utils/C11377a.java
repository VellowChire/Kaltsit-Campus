package com.bykv.p828vk.component.ttvideo.utils;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.utils.a */
/* JADX INFO: loaded from: classes4.dex */
public class C11377a {

    /* JADX INFO: renamed from: a */
    private int f51889a = 1;

    /* JADX INFO: renamed from: b */
    private int f51890b = 2;

    /* JADX INFO: renamed from: c */
    private int f51891c = 2;

    /* JADX INFO: renamed from: d */
    private int f51892d = 0;

    /* JADX INFO: renamed from: e */
    private long f51893e = 0;

    /* JADX INFO: renamed from: a */
    public void m55294a() {
        this.f51892d = 0;
        if (this.f51891c == this.f51889a) {
            this.f51893e = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: renamed from: b */
    public int m55295b() {
        if (this.f51891c == this.f51889a) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i = (int) (jElapsedRealtime - this.f51893e);
            if (i >= 0) {
                this.f51892d += i;
            }
            this.f51893e = jElapsedRealtime;
        }
        return this.f51892d;
    }

    /* JADX INFO: renamed from: c */
    public void m55296c() {
        this.f51891c = this.f51890b;
        this.f51892d = 0;
        this.f51893e = 0L;
    }

    /* JADX INFO: renamed from: d */
    public void m55297d() {
        if (this.f51891c == this.f51890b) {
            this.f51891c = this.f51889a;
            this.f51893e = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m55298e() {
        if (this.f51891c == this.f51889a) {
            this.f51891c = this.f51890b;
            int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f51893e);
            if (iElapsedRealtime >= 0) {
                this.f51892d += iElapsedRealtime;
            }
        }
    }
}
