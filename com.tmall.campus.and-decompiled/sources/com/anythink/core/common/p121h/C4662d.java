package com.anythink.core.common.p121h;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.anythink.core.common.h.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4662d {

    /* JADX INFO: renamed from: a */
    private String f13218a;

    /* JADX INFO: renamed from: b */
    private int f13219b;

    /* JADX INFO: renamed from: c */
    private int f13220c;

    /* JADX INFO: renamed from: d */
    private String f13221d;

    /* JADX INFO: renamed from: e */
    private long f13222e;

    /* JADX INFO: renamed from: f */
    private long f13223f;

    /* JADX INFO: renamed from: g */
    private int f13224g;

    /* JADX INFO: renamed from: h */
    private int f13225h = 2;

    /* JADX INFO: renamed from: i */
    private int f13226i;

    /* JADX INFO: renamed from: a */
    public final void m9976a(String str, int i, int i2) {
        this.f13218a = str;
        this.f13219b = i;
        this.f13220c = i2;
    }

    /* JADX INFO: renamed from: a */
    public final String m9972a() {
        return this.f13218a;
    }

    /* JADX INFO: renamed from: b */
    public final int m9978b() {
        return this.f13219b;
    }

    /* JADX INFO: renamed from: c */
    public final int m9981c() {
        return this.f13220c;
    }

    /* JADX INFO: renamed from: d */
    public final String m9982d() {
        return this.f13221d;
    }

    /* JADX INFO: renamed from: a */
    public final void m9975a(String str) {
        this.f13221d = str;
    }

    /* JADX INFO: renamed from: e */
    public final long m9983e() {
        return this.f13222e;
    }

    /* JADX INFO: renamed from: a */
    public final void m9974a(long j) {
        this.f13222e = j;
    }

    /* JADX INFO: renamed from: f */
    public final long m9984f() {
        return this.f13223f;
    }

    /* JADX INFO: renamed from: b */
    public final void m9980b(long j) {
        this.f13223f = j;
    }

    /* JADX INFO: renamed from: g */
    public final int m9985g() {
        return this.f13224g;
    }

    /* JADX INFO: renamed from: a */
    public final void m9973a(int i) {
        this.f13224g = i;
    }

    /* JADX INFO: renamed from: h */
    public final int m9986h() {
        return this.f13225h;
    }

    /* JADX INFO: renamed from: a */
    public final void m9977a(boolean z) {
        if (z) {
            this.f13225h = 1;
        } else {
            this.f13225h = 2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final int m9987i() {
        return this.f13226i;
    }

    /* JADX INFO: renamed from: b */
    public final void m9979b(int i) {
        this.f13226i = i;
    }

    public final String toString() {
        return "AdCallExtraInfo{realPlacementId='" + this.f13218a + DinamicTokenizer.TokenSQ + ", realGroupId=" + this.f13219b + ", realTrafficGroupId=" + this.f13220c + ", realRequestId='" + this.f13221d + DinamicTokenizer.TokenSQ + ", realPLSharedPLReqTimeGap=" + this.f13222e + ", sharedPLFailReqReqTime=" + this.f13223f + ", sharedPLFailRetryReqCount=" + this.f13224g + ", appStrategyType=" + this.f13225h + ", isReadyResultType=" + this.f13226i + DinamicTokenizer.TokenRBR;
    }
}
