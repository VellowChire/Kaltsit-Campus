package com.smartdigimkt.p1414u0;

import android.content.Context;

/* JADX INFO: renamed from: com.smartdigimkt.u0.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C18988n implements InterfaceC18982h {

    /* JADX INFO: renamed from: a */
    public final Context f70108a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18982h f70109b;

    public C18988n(Context context) {
        C18990p c18990p = new C18990p();
        this.f70108a = context.getApplicationContext();
        this.f70109b = c18990p;
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18982h
    /* JADX INFO: renamed from: a */
    public final InterfaceC18983i mo77893a() {
        return new C18987m(this.f70108a, this.f70109b.mo77893a());
    }
}
