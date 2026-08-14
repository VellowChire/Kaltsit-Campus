package com.smartdigimkt.p1352k0;

import com.smartdigimkt.p1420v0.C19092l;

/* JADX INFO: renamed from: com.smartdigimkt.k0.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18125f implements InterfaceC18124e {

    /* JADX INFO: renamed from: a */
    public final int f67264a;

    /* JADX INFO: renamed from: b */
    public final int f67265b;

    /* JADX INFO: renamed from: c */
    public final C19092l f67266c;

    public C18125f(C18121b c18121b) {
        C19092l c19092l = c18121b.f67161P0;
        this.f67266c = c19092l;
        c19092l.m78014c(12);
        this.f67264a = c19092l.m78019h();
        this.f67265b = c19092l.m78019h();
    }

    @Override // com.smartdigimkt.p1352k0.InterfaceC18124e
    /* JADX INFO: renamed from: a */
    public final boolean mo77213a() {
        return this.f67264a != 0;
    }

    @Override // com.smartdigimkt.p1352k0.InterfaceC18124e
    /* JADX INFO: renamed from: b */
    public final int mo77214b() {
        return this.f67265b;
    }

    @Override // com.smartdigimkt.p1352k0.InterfaceC18124e
    /* JADX INFO: renamed from: c */
    public final int mo77215c() {
        int i = this.f67264a;
        return i == 0 ? this.f67266c.m78019h() : i;
    }
}
