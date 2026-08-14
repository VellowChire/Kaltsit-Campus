package com.smartdigimkt.p1288a1;

/* JADX INFO: renamed from: com.smartdigimkt.a1.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17466a {

    /* JADX INFO: renamed from: f */
    public static volatile C17466a f64994f;

    /* JADX INFO: renamed from: a */
    public int f64995a;

    /* JADX INFO: renamed from: b */
    public int f64996b;

    /* JADX INFO: renamed from: c */
    public int f64997c;

    /* JADX INFO: renamed from: d */
    public long f64998d = -1;

    /* JADX INFO: renamed from: e */
    public long f64999e = -1;

    /* JADX INFO: renamed from: a */
    public static C17466a m76471a() {
        if (f64994f == null) {
            synchronized (C17466a.class) {
                try {
                    if (f64994f == null) {
                        f64994f = new C17466a();
                    }
                } finally {
                }
            }
        }
        return f64994f;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m76473b() {
        return this.f64995a;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized int m76474c() {
        return this.f64996b;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized int m76475d() {
        return this.f64997c;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized long m76476e() {
        return this.f64999e;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m76477f() {
        this.f64995a = 0;
        this.f64996b = 0;
        this.f64997c = 0;
        this.f64998d = -1L;
        this.f64999e = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76472a(float f, float f2, float f3, long j, long j2) {
        int iRound = Math.round(f);
        int i = 180;
        if (iRound < -180) {
            iRound = -180;
        } else if (iRound > 180) {
            iRound = 180;
        }
        this.f64995a = iRound;
        int iRound2 = Math.round(f2);
        if (iRound2 < -180) {
            iRound2 = -180;
        } else if (iRound2 > 180) {
            iRound2 = 180;
        }
        this.f64996b = iRound2;
        int iRound3 = Math.round(f3);
        if (iRound3 < -180) {
            i = -180;
        } else if (iRound3 <= 180) {
            i = iRound3;
        }
        this.f64997c = i;
        this.f64998d = j;
        this.f64999e = j2;
    }
}
