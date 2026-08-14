package com.taobao.update.framework;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class BeanFactory {
    public static Map<String, Object> instanceMap = new HashMap();
    public static Map<String, Class> classMap = new HashMap();

    public static void registerClass(Class... clsArr) {
        for (Class cls : clsArr) {
            Class<?>[] interfaces = cls.getInterfaces();
            if (interfaces != null && interfaces.length > 0) {
                for (Class<?> cls2 : interfaces) {
                    classMap.put(cls2.getName(), cls);
                }
            } else {
                classMap.put(cls.getSuperclass().getName(), cls);
            }
        }
    }

    public static void registerClass(String str, Class cls) {
        classMap.put(str, cls);
    }

    public static void registerInstance(Object obj) {
        Class<?> cls = obj.getClass();
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces != null && interfaces.length > 0) {
            for (Class<?> cls2 : interfaces) {
                classMap.put(cls2.getName(), cls);
                instanceMap.put(cls2.getName(), obj);
            }
            return;
        }
        classMap.put(cls.getSuperclass().getName(), cls);
        instanceMap.put(cls.getSuperclass().getName(), obj);
    }

    public static final <T> T getInstance(Class<T> cls) {
        return (T) getInstance(cls.getName(), cls);
    }

    public static final <T> T getInstance(String str, Class<T> cls) {
        T t = (T) instanceMap.get(str);
        if (t != null) {
            return t;
        }
        Class cls2 = classMap.get(str);
        if (cls2 == null) {
            return null;
        }
        try {
            return cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            Log.e("bf", "get Instance exception ", e);
            return null;
        }
    }
}
