package com.anythink.core.common.p202v;

import android.os.CountDownTimer;
import android.util.Log;

/* JADX INFO: renamed from: com.anythink.core.common.v.r */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5204r {

    /* JADX INFO: renamed from: a */
    private static final String f17809a = "CountDownTimerExt";

    /* JADX INFO: renamed from: b */
    private CountDownTimer f17810b;

    /* JADX INFO: renamed from: c */
    private long f17811c;

    /* JADX INFO: renamed from: d */
    private boolean f17812d = true;

    /* JADX INFO: renamed from: e */
    private long f17813e;

    /* JADX INFO: renamed from: f */
    private long f17814f;

    /* JADX INFO: renamed from: b */
    public abstract void m14706b();

    /* JADX INFO: renamed from: c */
    public abstract void m14707c();

    private AbstractC5204r(long j, long j2) {
        this.f17811c = j2;
        this.f17813e = j;
        this.f17814f = j;
    }

    /* JADX INFO: renamed from: d */
    private boolean m14697d() {
        return this.f17812d;
    }

    /* JADX INFO: renamed from: a */
    private void m14695a(boolean z) {
        this.f17812d = z;
    }

    /* JADX INFO: renamed from: e */
    private long m14698e() {
        return this.f17813e;
    }

    /* JADX INFO: renamed from: b */
    private void m14696b(long j) {
        this.f17813e = j;
    }

    /* JADX INFO: renamed from: f */
    private long m14699f() {
        return this.f17814f;
    }

    /* JADX INFO: renamed from: a */
    public final void m14705a(long j) {
        this.f17814f = j;
    }

    /* JADX INFO: renamed from: g */
    private void m14700g() {
        m14693a(this.f17814f, this.f17811c);
    }

    /* JADX INFO: renamed from: a */
    private void m14694a(long j, long j2, long j3) {
        this.f17813e = j;
        this.f17814f = j2;
        this.f17811c = j3;
        m14693a(j2, j3);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m14693a(long j, long j2) {
        try {
            this.f17814f = j;
            this.f17811c = j2;
            if (this.f17813e > 0 && j2 > 0) {
                if (!this.f17812d) {
                    m14704a();
                }
                if (this.f17812d) {
                    CountDownTimer countDownTimer = new CountDownTimer(this.f17814f, this.f17811c) { // from class: com.anythink.core.common.v.r.1
                        @Override // android.os.CountDownTimer
                        public final void onFinish() {
                            AbstractC5204r.this.m14704a();
                        }

                        @Override // android.os.CountDownTimer
                        public final void onTick(long j3) {
                            AbstractC5204r.this.m14705a(j3);
                        }
                    };
                    this.f17810b = countDownTimer;
                    try {
                        countDownTimer.start();
                    } catch (Throwable unused) {
                    }
                    this.f17812d = false;
                    return;
                }
                Log.d(f17809a, "ignore start");
                return;
            }
            Log.d(f17809a, "invalid parameter");
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14704a() {
        try {
            this.f17810b.cancel();
        } catch (Throwable unused) {
        }
        this.f17812d = true;
        this.f17814f = this.f17813e;
    }

    /* JADX INFO: renamed from: h */
    private void m14701h() {
        if (this.f17812d) {
            return;
        }
        try {
            this.f17810b.cancel();
        } catch (Throwable unused) {
        }
        this.f17812d = true;
    }

    /* JADX INFO: renamed from: j */
    private boolean m14703j() {
        return !this.f17812d;
    }

    /* JADX INFO: renamed from: i */
    private void m14702i() {
        if (!this.f17812d) {
            return;
        }
        m14693a(this.f17814f, this.f17811c);
    }
}
