package com.alibaba.motu.crashreporter;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectInvoker {
    public final Object mObject;
    public final Class mObjectClass;

    public static ObjectInvoker wrap(Object obj) {
        return new ObjectInvoker(obj);
    }

    public ObjectInvoker(Object obj) {
        this.mObject = obj;
        if (obj instanceof Class) {
            this.mObjectClass = (Class) obj;
        } else if (obj != null) {
            this.mObjectClass = obj.getClass();
        } else {
            this.mObjectClass = NullPointerException.class;
        }
    }

    public <T> T toObject() {
        return (T) this.mObject;
    }

    public ObjectInvoker get(String str) throws RuntimeException {
        try {
            return get(getField(str));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public final Field getField(String str) throws RuntimeException {
        Field declaredField;
        Class superclass = this.mObjectClass;
        while (true) {
            try {
                declaredField = superclass.getDeclaredField(str);
                break;
            } catch (Exception unused) {
                superclass = superclass.getSuperclass();
                if (superclass == Object.class) {
                    declaredField = null;
                    break;
                }
            }
        }
        if (declaredField != null) {
            return declaredField;
        }
        throw new RuntimeException(new NoSuchFieldException());
    }

    public final ObjectInvoker get(Field field) throws Exception {
        field.setAccessible(true);
        return new ObjectInvoker(field.get(Modifier.isStatic(field.getModifiers()) ? null : this.mObject));
    }
}
