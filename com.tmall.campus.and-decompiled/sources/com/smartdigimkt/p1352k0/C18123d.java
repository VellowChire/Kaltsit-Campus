package com.smartdigimkt.p1352k0;

import com.smartdigimkt.p1420v0.C19092l;

/* JADX INFO: renamed from: com.smartdigimkt.k0.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18123d {

    /* JADX INFO: renamed from: a */
    public final int f67255a;

    /* JADX INFO: renamed from: b */
    public int f67256b;

    /* JADX INFO: renamed from: c */
    public int f67257c;

    /* JADX INFO: renamed from: d */
    public long f67258d;

    /* JADX INFO: renamed from: e */
    public final boolean f67259e;

    /* JADX INFO: renamed from: f */
    public final C19092l f67260f;

    /* JADX INFO: renamed from: g */
    public final C19092l f67261g;

    /* JADX INFO: renamed from: h */
    public int f67262h;

    /* JADX INFO: renamed from: i */
    public int f67263i;

    public C18123d(C19092l c19092l, C19092l c19092l2, boolean z) {
        this.f67261g = c19092l;
        this.f67260f = c19092l2;
        this.f67259e = z;
        c19092l2.m78014c(12);
        this.f67255a = c19092l2.m78019h();
        c19092l.m78014c(12);
        this.f67263i = c19092l.m78019h();
        if (!(c19092l.m78008a() == 1)) {
            throw new IllegalStateException("first_chunk must be 1");
        }
        this.f67256b = -1;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77212a() {
        int i = this.f67256b + 1;
        this.f67256b = i;
        if (i == this.f67255a) {
            return false;
        }
        this.f67258d = this.f67259e ? this.f67260f.m78020i() : this.f67260f.m78017f();
        if (this.f67256b == this.f67262h) {
            this.f67257c = this.f67261g.m78019h();
            C19092l c19092l = this.f67261g;
            c19092l.m78014c(c19092l.f70349b + 4);
            int i2 = this.f67263i - 1;
            this.f67263i = i2;
            this.f67262h = i2 > 0 ? this.f67261g.m78019h() - 1 : -1;
        }
        return true;
    }
}
