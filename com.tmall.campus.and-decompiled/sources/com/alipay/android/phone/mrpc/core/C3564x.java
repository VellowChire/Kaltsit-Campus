package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Proxy;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C3564x {

    /* JADX INFO: renamed from: a */
    public InterfaceC3547g f4773a;

    /* JADX INFO: renamed from: b */
    public C3566z f4774b = new C3566z(this);

    public C3564x(InterfaceC3547g interfaceC3547g) {
        this.f4773a = interfaceC3547g;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC3547g m2219a() {
        return this.f4773a;
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m2220a(Class<T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C3565y(this.f4773a, cls, this.f4774b));
    }
}
