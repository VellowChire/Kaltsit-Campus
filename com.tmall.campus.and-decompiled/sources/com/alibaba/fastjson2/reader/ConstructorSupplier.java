package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.function.Supplier;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes2.dex */
public final class ConstructorSupplier implements Supplier {
    public final Constructor constructor;
    public final Class objectClass;
    public final int parameterCount;
    public final boolean useClassNewInstance;

    public ConstructorSupplier(Constructor constructor) {
        constructor.setAccessible(true);
        this.constructor = constructor;
        Class declaringClass = constructor.getDeclaringClass();
        this.objectClass = declaringClass;
        int length = constructor.getParameterTypes().length;
        this.parameterCount = length;
        this.useClassNewInstance = length == 0 && Modifier.isPublic(constructor.getModifiers()) && Modifier.isPublic(declaringClass.getModifiers());
    }

    @Override // com.alibaba.fastjson2.function.Supplier
    public Object get() {
        try {
            if (this.useClassNewInstance) {
                return this.objectClass.newInstance();
            }
            if (this.parameterCount == 1) {
                return this.constructor.newInstance(new Object[1]);
            }
            return this.constructor.newInstance(new Object[0]);
        } catch (Throwable th) {
            throw new JSONException("create instance error", th);
        }
    }
}
