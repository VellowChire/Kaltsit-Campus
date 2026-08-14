package com.anythink.core.common.p121h;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.anythink.core.common.h.cc */
/* JADX INFO: loaded from: classes2.dex */
public class C4658cc {

    /* JADX INFO: renamed from: a */
    public String f13164a;

    /* JADX INFO: renamed from: b */
    public String f13165b;

    /* JADX INFO: renamed from: c */
    public int f13166c;

    /* JADX INFO: renamed from: d */
    private final String f13167d;

    /* JADX INFO: renamed from: e */
    private final double f13168e;

    /* JADX INFO: renamed from: f */
    private final C4652bx f13169f;

    /* JADX INFO: renamed from: a */
    public final void m9901a(double d) {
        C4652bx c4652bx = this.f13169f;
        if (c4652bx != null) {
            c4652bx.m9674ag(2);
            this.f13169f.m9779j(d);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m9902a(String str) {
        C4652bx c4652bx = this.f13169f;
        if (c4652bx != null) {
            c4652bx.m9810q(str);
        }
    }

    public C4658cc(int i, String str, String str2, double d, String str3, C4652bx c4652bx) {
        this.f13166c = i;
        this.f13164a = str;
        this.f13165b = str3;
        this.f13168e = d;
        this.f13167d = str2;
        this.f13169f = c4652bx;
    }

    /* JADX INFO: renamed from: c */
    private String m9897c() {
        return this.f13164a;
    }

    /* JADX INFO: renamed from: d */
    private String m9898d() {
        return this.f13165b;
    }

    /* JADX INFO: renamed from: a */
    public final double m9900a() {
        return this.f13168e;
    }

    /* JADX INFO: renamed from: b */
    public final String m9903b() {
        return this.f13167d;
    }

    /* JADX INFO: renamed from: e */
    private int m9899e() {
        return this.f13166c;
    }

    public String toString() {
        return "{channelId='" + this.f13164a + DinamicTokenizer.TokenSQ + ", bidType='" + this.f13167d + DinamicTokenizer.TokenSQ + ", price=" + this.f13168e + ", adnPlacementId='" + this.f13165b + DinamicTokenizer.TokenSQ + ", filterType=" + this.f13166c + DinamicTokenizer.TokenRBR;
    }
}
