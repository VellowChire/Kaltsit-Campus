package com.anythink.core.common.p121h;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.anythink.core.common.h.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4664f {

    /* JADX INFO: renamed from: a */
    public int f13234a;

    /* JADX INFO: renamed from: b */
    private String f13235b;

    /* JADX INFO: renamed from: c */
    private String f13236c;

    /* JADX INFO: renamed from: d */
    private String f13237d;

    /* JADX INFO: renamed from: e */
    private String f13238e;

    /* JADX INFO: renamed from: f */
    private String f13239f;

    /* JADX INFO: renamed from: g */
    private String f13240g;

    /* JADX INFO: renamed from: h */
    private int f13241h;

    /* JADX INFO: renamed from: i */
    private int f13242i;

    /* JADX INFO: renamed from: j */
    private int f13243j;

    /* JADX INFO: renamed from: k */
    private long f13244k;

    /* JADX INFO: renamed from: l */
    private String f13245l;

    /* JADX INFO: renamed from: m */
    private String f13246m;

    /* JADX INFO: renamed from: n */
    private int f13247n;

    /* JADX INFO: renamed from: o */
    private int f13248o;

    /* JADX INFO: renamed from: p */
    private long f13249p;

    public C4664f(String str) {
        this.f13235b = str;
    }

    public C4664f(String str, String str2, String str3, long j, int i) {
        this.f13235b = str;
        this.f13244k = j;
        this.f13234a = i;
        str3.hashCode();
        switch (str3) {
            case "network_format":
                this.f13246m = str2;
                break;
            case "source_id":
                this.f13239f = str2;
                break;
            case "format":
                this.f13237d = str2;
                break;
            case "network_id":
                this.f13236c = str2;
                break;
            case "app":
                this.f13245l = str2;
                break;
            case "placement_id":
                this.f13238e = str2;
                break;
        }
    }

    public C4664f(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, int i3, long j) {
        this.f13235b = str;
        this.f13245l = str2;
        this.f13236c = str3;
        this.f13237d = str4;
        this.f13246m = str5;
        this.f13238e = str6;
        this.f13239f = str7;
        this.f13241h = i;
        this.f13242i = i2;
        this.f13243j = i3;
        this.f13244k = j;
    }

    /* JADX INFO: renamed from: a */
    public final String m9995a() {
        return this.f13235b;
    }

    /* JADX INFO: renamed from: b */
    public final String m9999b() {
        return this.f13236c;
    }

    /* JADX INFO: renamed from: c */
    public final String m10002c() {
        return this.f13237d;
    }

    /* JADX INFO: renamed from: d */
    public final String m10003d() {
        return this.f13238e;
    }

    /* JADX INFO: renamed from: e */
    public final String m10004e() {
        return this.f13239f;
    }

    /* JADX INFO: renamed from: o */
    private String m9993o() {
        return this.f13240g;
    }

    /* JADX INFO: renamed from: f */
    public final int m10005f() {
        return this.f13241h;
    }

    /* JADX INFO: renamed from: g */
    public final int m10006g() {
        return this.f13242i;
    }

    /* JADX INFO: renamed from: h */
    public final int m10007h() {
        return this.f13243j;
    }

    /* JADX INFO: renamed from: i */
    public final long m10008i() {
        return this.f13244k;
    }

    /* JADX INFO: renamed from: p */
    private int m9994p() {
        return this.f13234a;
    }

    /* JADX INFO: renamed from: a */
    public final void m9997a(long j) {
        this.f13244k = j;
    }

    /* JADX INFO: renamed from: c */
    private void m9992c(int i) {
        this.f13234a = i;
    }

    /* JADX INFO: renamed from: j */
    public final String m10009j() {
        return this.f13245l;
    }

    /* JADX INFO: renamed from: k */
    public final String m10010k() {
        return this.f13246m;
    }

    /* JADX INFO: renamed from: a */
    public final void m9998a(String str) {
        this.f13239f = str;
    }

    /* JADX INFO: renamed from: l */
    public final int m10011l() {
        return this.f13247n;
    }

    /* JADX INFO: renamed from: a */
    public final void m9996a(int i) {
        this.f13247n = i;
    }

    /* JADX INFO: renamed from: m */
    public final int m10012m() {
        return this.f13248o;
    }

    /* JADX INFO: renamed from: b */
    public final void m10000b(int i) {
        this.f13248o = i;
    }

    /* JADX INFO: renamed from: n */
    public final long m10013n() {
        return this.f13249p;
    }

    /* JADX INFO: renamed from: b */
    public final void m10001b(long j) {
        this.f13249p = j;
    }

    public final String toString() {
        return "{eventType='" + this.f13235b + DinamicTokenizer.TokenSQ + ", networkId='" + this.f13236c + DinamicTokenizer.TokenSQ + ", format='" + this.f13237d + DinamicTokenizer.TokenSQ + ", placementId='" + this.f13238e + DinamicTokenizer.TokenSQ + ", sourceId='" + this.f13239f + DinamicTokenizer.TokenSQ + ", extra='" + this.f13240g + DinamicTokenizer.TokenSQ + ", month=" + this.f13241h + ", day=" + this.f13242i + ", hour=" + this.f13243j + ", timeStamp=" + this.f13244k + ", reqNum=" + this.f13234a + ", app='" + this.f13245l + DinamicTokenizer.TokenSQ + ", networkFormat='" + this.f13246m + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
