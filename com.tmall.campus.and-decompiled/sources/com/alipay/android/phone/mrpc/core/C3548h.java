package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C3548h extends AbstractC3563w {

    /* JADX INFO: renamed from: a */
    public Context f4718a;

    public C3548h(Context context) {
        this.f4718a = context;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC3563w
    /* JADX INFO: renamed from: a */
    public final <T> T mo2169a(Class<T> cls, C3538aa c3538aa) {
        return (T) new C3564x(new C3549i(this, c3538aa)).m2220a(cls);
    }
}
