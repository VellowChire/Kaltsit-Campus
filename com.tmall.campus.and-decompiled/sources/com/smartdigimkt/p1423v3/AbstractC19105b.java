package com.smartdigimkt.p1423v3;

import android.util.Log;

/* JADX INFO: renamed from: com.smartdigimkt.v3.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19105b {

    /* JADX INFO: renamed from: a */
    public CountDownTimerC19104a f70378a;

    /* JADX INFO: renamed from: b */
    public long f70379b = 500;

    /* JADX INFO: renamed from: c */
    public boolean f70380c = true;

    /* JADX INFO: renamed from: d */
    public final long f70381d;

    /* JADX INFO: renamed from: e */
    public long f70382e;

    public AbstractC19105b(long j) {
        this.f70381d = j;
        this.f70382e = j;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo76620a();

    /* JADX INFO: renamed from: a */
    public abstract void mo76621a(long j);

    /* JADX INFO: renamed from: a */
    public final synchronized void m78046a(long j, long j2) {
        try {
            this.f70382e = j;
            this.f70379b = j2;
            if (this.f70381d <= 0 || j2 <= 0) {
                Log.d("CountDownTimerExt", "invalid parameter");
            } else {
                if (!this.f70380c) {
                    m78047b();
                }
                if (this.f70380c) {
                    CountDownTimerC19104a countDownTimerC19104a = new CountDownTimerC19104a(this, this.f70382e, this.f70379b);
                    this.f70378a = countDownTimerC19104a;
                    try {
                        countDownTimerC19104a.start();
                    } catch (Throwable unused) {
                    }
                    this.f70380c = false;
                } else {
                    Log.d("CountDownTimerExt", "ignore start");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m78047b() {
        try {
            this.f70378a.cancel();
        } catch (Throwable unused) {
        }
        this.f70380c = true;
        this.f70382e = this.f70381d;
    }
}
