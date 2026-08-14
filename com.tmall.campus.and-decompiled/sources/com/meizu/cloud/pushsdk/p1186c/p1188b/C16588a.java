package com.meizu.cloud.pushsdk.p1186c.p1188b;

import com.meizu.cloud.pushsdk.p1186c.p1189c.C16599k;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.b.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16588a extends Exception {

    /* JADX INFO: renamed from: a */
    private String f61720a;

    /* JADX INFO: renamed from: b */
    private int f61721b;

    /* JADX INFO: renamed from: c */
    private String f61722c;

    /* JADX INFO: renamed from: d */
    private C16599k f61723d;

    public C16588a() {
        this.f61721b = 0;
    }

    public C16588a(C16599k c16599k) {
        this.f61721b = 0;
        this.f61723d = c16599k;
    }

    public C16588a(Throwable th) {
        super(th);
        this.f61721b = 0;
    }

    /* JADX INFO: renamed from: a */
    public C16599k m72547a() {
        return this.f61723d;
    }

    /* JADX INFO: renamed from: a */
    public void m72548a(int i) {
        this.f61721b = i;
    }

    /* JADX INFO: renamed from: a */
    public void m72549a(String str) {
        this.f61722c = str;
    }

    /* JADX INFO: renamed from: b */
    public int m72550b() {
        return this.f61721b;
    }

    /* JADX INFO: renamed from: b */
    public void m72551b(String str) {
        this.f61720a = str;
    }

    /* JADX INFO: renamed from: c */
    public String m72552c() {
        return this.f61720a;
    }
}
