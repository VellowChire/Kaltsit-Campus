package com.alipay.sdk.p048m.p057e;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.alipay.C25678a;

/* JADX INFO: renamed from: com.alipay.sdk.m.e.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3675a implements InterfaceC3683i, InterfaceC3684j {
    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3684j
    /* JADX INFO: renamed from: a */
    public final Object mo2503a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Object[]) obj) {
            arrayList.add(C3680f.m2510b(obj2));
        }
        return arrayList;
    }

    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3683i
    /* JADX INFO: renamed from: a */
    public final Object mo2504a(Object obj, Type type) {
        if (!obj.getClass().equals(C25678a.class)) {
            return null;
        }
        C25678a c25678a = (C25678a) obj;
        if (type instanceof GenericArrayType) {
            throw new IllegalArgumentException("Does not support generic array!");
        }
        Class<?> componentType = ((Class) type).getComponentType();
        int iM86696a = c25678a.m86696a();
        Object objNewInstance = Array.newInstance(componentType, iM86696a);
        for (int i = 0; i < iM86696a; i++) {
            Array.set(objNewInstance, i, C3679e.m2507a(c25678a.m86697a(i), componentType));
        }
        return objNewInstance;
    }

    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3683i, com.alipay.sdk.p048m.p057e.InterfaceC3684j
    /* JADX INFO: renamed from: a */
    public final boolean mo2505a(Class<?> cls) {
        return cls.isArray();
    }
}
