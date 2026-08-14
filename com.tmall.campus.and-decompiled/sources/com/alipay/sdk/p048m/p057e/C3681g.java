package com.alipay.sdk.p048m.p057e;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.TreeMap;
import org.json.alipay.C25679b;

/* JADX INFO: renamed from: com.alipay.sdk.m.e.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C3681g implements InterfaceC3683i, InterfaceC3684j {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3684j
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2503a(Object obj) throws IllegalAccessException {
        Object objM2510b;
        TreeMap treeMap = new TreeMap();
        Class<?> superclass = obj.getClass();
        while (true) {
            Field[] declaredFields = superclass.getDeclaredFields();
            if (superclass.equals(Object.class)) {
                return treeMap;
            }
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    if (field == null || "this$0".equals(field.getName())) {
                        objM2510b = null;
                    } else {
                        boolean zIsAccessible = field.isAccessible();
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            field.setAccessible(zIsAccessible);
                            objM2510b = C3680f.m2510b(obj2);
                        }
                    }
                    if (objM2510b != null) {
                        treeMap.put(field.getName(), objM2510b);
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
    }

    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3683i
    /* JADX INFO: renamed from: a */
    public final Object mo2504a(Object obj, Type type) throws IllegalAccessException, InstantiationException {
        if (!obj.getClass().equals(C25679b.class)) {
            return null;
        }
        C25679b c25679b = (C25679b) obj;
        Class superclass = (Class) type;
        Object objNewInstance = superclass.newInstance();
        while (!superclass.equals(Object.class)) {
            Field[] declaredFields = superclass.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    String name = field.getName();
                    Type genericType = field.getGenericType();
                    if (c25679b.m86703b(name)) {
                        field.setAccessible(true);
                        field.set(objNewInstance, C3679e.m2507a(c25679b.m86701a(name), genericType));
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
        return objNewInstance;
    }

    @Override // com.alipay.sdk.p048m.p057e.InterfaceC3683i, com.alipay.sdk.p048m.p057e.InterfaceC3684j
    /* JADX INFO: renamed from: a */
    public final boolean mo2505a(Class<?> cls) {
        return true;
    }
}
