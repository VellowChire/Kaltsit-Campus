package com.anythink.core.common.p157m.p160b;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.anythink.core.common.m.b.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4872d {

    /* JADX INFO: renamed from: a */
    private String f14976a = "";

    /* JADX INFO: renamed from: b */
    private String f14977b = "";

    private C4872d() {
    }

    /* JADX INFO: renamed from: c */
    private static C4872d m11685c() {
        return new C4872d();
    }

    /* JADX INFO: renamed from: a */
    public static C4872d m11682a(String str) {
        C4872d c4872d = new C4872d();
        c4872d.f14976a = str;
        return c4872d;
    }

    /* JADX INFO: renamed from: a */
    public static C4872d m11683a(String str, String str2) {
        C4872d c4872d = new C4872d();
        c4872d.f14976a = str;
        c4872d.f14977b = str2;
        return c4872d;
    }

    /* JADX INFO: renamed from: a */
    public final String m11686a() {
        return this.f14977b;
    }

    /* JADX INFO: renamed from: b */
    public final String m11687b() {
        return this.f14976a;
    }

    /* JADX INFO: renamed from: b */
    private void m11684b(String str) {
        this.f14977b = str;
    }

    public final String toString() {
        return "HttpReqEntity{urlType='" + this.f14976a + DinamicTokenizer.TokenSQ + ", interceptKey='" + this.f14977b + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
