package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C3565y implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    public InterfaceC3547g f4775a;

    /* JADX INFO: renamed from: b */
    public Class<?> f4776b;

    /* JADX INFO: renamed from: c */
    public C3566z f4777c;

    public C3565y(InterfaceC3547g interfaceC3547g, Class<?> cls, C3566z c3566z) {
        this.f4775a = interfaceC3547g;
        this.f4776b = cls;
        this.f4777c = c3566z;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.f4777c.m2221a(method, objArr);
    }
}
