package com.anythink.core.common.p116c;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.anythink.core.common.c.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4546c {

    /* JADX INFO: renamed from: a */
    private String f11178a;

    /* JADX INFO: renamed from: b */
    private long f11179b;

    /* JADX INFO: renamed from: c */
    private boolean f11180c;

    /* JADX INFO: renamed from: d */
    private String f11181d;

    /* JADX INFO: renamed from: e */
    private boolean f11182e;

    /* JADX INFO: renamed from: f */
    private String f11183f;

    private C4546c(String str, String str2, boolean z, long j, boolean z2) {
        this(str, str2, z, j, z2, null);
    }

    private C4546c(String str, String str2, boolean z, long j, boolean z2, String str3) {
        this.f11178a = str;
        this.f11183f = str2;
        this.f11182e = z;
        this.f11179b = j;
        this.f11180c = z2;
        this.f11181d = str3;
    }

    /* JADX INFO: renamed from: b */
    private String m8051b() {
        return this.f11178a;
    }

    /* JADX INFO: renamed from: c */
    private long m8052c() {
        return this.f11179b;
    }

    /* JADX INFO: renamed from: d */
    private boolean m8053d() {
        return this.f11180c;
    }

    /* JADX INFO: renamed from: e */
    private String m8054e() {
        return this.f11181d;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8056a() {
        return this.f11182e;
    }

    /* JADX INFO: renamed from: f */
    private String m8055f() {
        return this.f11183f;
    }

    public final String toString() {
        return "ApkInspectResult{pkgName='" + this.f11178a + DinamicTokenizer.TokenSQ + ", inspectTime=" + this.f11179b + ", inspectResult=" + this.f11180c + ", appVersion='" + this.f11181d + DinamicTokenizer.TokenSQ + ", isRealTimeInspect=" + this.f11182e + ", uploadKey='" + this.f11183f + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
