package com.alipay.sdk.p048m.p057e;

import java.lang.reflect.Type;
import java.util.Date;

/* JADX INFO: renamed from: com.alipay.sdk.m.e.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3677c implements InterfaceC3683i, InterfaceC3684j {
    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3684j
    /* JADX INFO: renamed from: a */
    public final Object mo2503a(Object obj) {
        return Long.valueOf(((Date) obj).getTime());
    }

    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3683i
    /* JADX INFO: renamed from: a */
    public final Object mo2504a(Object obj, Type type) {
        return new Date(((Long) obj).longValue());
    }

    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3683i, com.alipay.sdk.p048m.p057e.InterfaceC3684j
    /* JADX INFO: renamed from: a */
    public final boolean mo2505a(Class<?> cls) {
        return Date.class.isAssignableFrom(cls);
    }
}
