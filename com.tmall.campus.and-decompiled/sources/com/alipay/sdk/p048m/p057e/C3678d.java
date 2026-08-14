package com.alipay.sdk.p048m.p057e;

import java.lang.reflect.Type;

/* JADX INFO: renamed from: com.alipay.sdk.m.e.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3678d implements InterfaceC3683i, InterfaceC3684j {
    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3684j
    /* JADX INFO: renamed from: a */
    public final Object mo2503a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3683i
    /* JADX INFO: renamed from: a */
    public final Object mo2504a(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }

    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3683i, com.alipay.sdk.p048m.p057e.InterfaceC3684j
    /* JADX INFO: renamed from: a */
    public final boolean mo2505a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
