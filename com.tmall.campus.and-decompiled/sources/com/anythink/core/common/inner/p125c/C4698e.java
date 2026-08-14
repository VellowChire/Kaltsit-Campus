package com.anythink.core.common.inner.p125c;

import com.anythink.core.common.p121h.AbstractC4683y;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.inner.c.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4698e {

    /* JADX INFO: renamed from: a */
    List<Double> f13907a;

    /* JADX INFO: renamed from: b */
    long f13908b;

    /* JADX INFO: renamed from: c */
    private int f13909c;

    /* JADX INFO: renamed from: d */
    private int f13910d;

    /* JADX INFO: renamed from: e */
    private long f13911e;

    public C4698e(AbstractC4683y abstractC4683y) {
        this.f13910d = 0;
        this.f13911e = 0L;
        this.f13909c = abstractC4683y.m10642F();
        this.f13910d = abstractC4683y.m10648I();
        this.f13907a = abstractC4683y.m10646H();
        this.f13908b = abstractC4683y.m10644G();
        this.f13911e = abstractC4683y.m10818x();
    }

    /* JADX INFO: renamed from: a */
    public final int m10880a() {
        return this.f13909c;
    }

    /* JADX INFO: renamed from: b */
    public final int m10881b() {
        return this.f13910d;
    }

    /* JADX INFO: renamed from: c */
    public final List<Double> m10882c() {
        return this.f13907a;
    }

    /* JADX INFO: renamed from: e */
    private long m10879e() {
        return this.f13908b;
    }

    /* JADX INFO: renamed from: d */
    public final long m10883d() {
        return this.f13911e;
    }

    public final String toString() {
        return "ShakeSensorSetting{shakeWay=" + this.f13909c + ", shakeStrength=" + this.f13910d + ", shakeStrengthList=" + this.f13907a + ", shakeDetectDurationTime=" + this.f13908b + ", shakeTimeMs=" + this.f13911e + DinamicTokenizer.TokenRBR;
    }
}
