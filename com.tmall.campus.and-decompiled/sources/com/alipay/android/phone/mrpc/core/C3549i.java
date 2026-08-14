package com.alipay.android.phone.mrpc.core;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C3549i implements InterfaceC3547g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3538aa f4719a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3548h f4720b;

    public C3549i(C3548h c3548h, C3538aa c3538aa) {
        this.f4720b = c3548h;
        this.f4719a = c3538aa;
    }

    @Override // com.alipay.android.phone.mrpc.core.InterfaceC3547g
    /* JADX INFO: renamed from: a */
    public final String mo2164a() {
        return this.f4719a.m2146a();
    }

    @Override // com.alipay.android.phone.mrpc.core.InterfaceC3547g
    /* JADX INFO: renamed from: b */
    public final InterfaceC3539ab mo2165b() {
        return C3552l.m2176a(this.f4720b.f4718a.getApplicationContext());
    }

    @Override // com.alipay.android.phone.mrpc.core.InterfaceC3547g
    /* JADX INFO: renamed from: c */
    public final C3538aa mo2166c() {
        return this.f4719a;
    }

    @Override // com.alipay.android.phone.mrpc.core.InterfaceC3547g
    /* JADX INFO: renamed from: d */
    public final boolean mo2167d() {
        return this.f4719a.m2149c();
    }
}
