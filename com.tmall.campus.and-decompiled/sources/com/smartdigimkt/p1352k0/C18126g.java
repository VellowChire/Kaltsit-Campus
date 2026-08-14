package com.smartdigimkt.p1352k0;

import com.smartdigimkt.p1420v0.C19092l;

/* JADX INFO: renamed from: com.smartdigimkt.k0.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18126g implements InterfaceC18124e {

    /* JADX INFO: renamed from: a */
    public final C19092l f67267a;

    /* JADX INFO: renamed from: b */
    public final int f67268b;

    /* JADX INFO: renamed from: c */
    public final int f67269c;

    /* JADX INFO: renamed from: d */
    public int f67270d;

    /* JADX INFO: renamed from: e */
    public int f67271e;

    public C18126g(C18121b c18121b) {
        C19092l c19092l = c18121b.f67161P0;
        this.f67267a = c19092l;
        c19092l.m78014c(12);
        this.f67269c = c19092l.m78019h() & 255;
        this.f67268b = c19092l.m78019h();
    }

    @Override // com.smartdigimkt.p1352k0.InterfaceC18124e
    /* JADX INFO: renamed from: a */
    public final boolean mo77213a() {
        return false;
    }

    @Override // com.smartdigimkt.p1352k0.InterfaceC18124e
    /* JADX INFO: renamed from: b */
    public final int mo77214b() {
        return this.f67268b;
    }

    @Override // com.smartdigimkt.p1352k0.InterfaceC18124e
    /* JADX INFO: renamed from: c */
    public final int mo77215c() {
        int i = this.f67269c;
        if (i == 8) {
            return this.f67267a.m78016e();
        }
        if (i == 16) {
            return this.f67267a.m78021j();
        }
        int i2 = this.f67270d;
        this.f67270d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.f67271e & 15;
        }
        int iM78016e = this.f67267a.m78016e();
        this.f67271e = iM78016e;
        return (iM78016e & 240) >> 4;
    }
}
