package com.alipay.sdk.p048m.p057e;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Set;
import org.json.alipay.C25678a;

/* JADX INFO: renamed from: com.alipay.sdk.m.e.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C3685k implements InterfaceC3683i {
    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3683i
    /* JADX INFO: renamed from: a */
    public final Object mo2504a(Object obj, Type type) {
        if (!obj.getClass().equals(C25678a.class)) {
            return null;
        }
        C25678a c25678a = (C25678a) obj;
        HashSet hashSet = new HashSet();
        Class cls = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class;
        for (int i = 0; i < c25678a.m86696a(); i++) {
            hashSet.add(C3679e.m2507a(c25678a.m86697a(i), cls));
        }
        return hashSet;
    }

    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3683i, com.alipay.sdk.p048m.p057e.InterfaceC3684j
    /* JADX INFO: renamed from: a */
    public final boolean mo2505a(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }
}
