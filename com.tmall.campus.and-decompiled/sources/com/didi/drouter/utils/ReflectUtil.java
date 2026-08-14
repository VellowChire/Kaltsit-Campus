package com.didi.drouter.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ReflectUtil {
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d A[Catch: Exception -> 0x0008, TryCatch #0 {Exception -> 0x0008, blocks: (B:4:0x0003, B:7:0x000a, B:9:0x0028, B:11:0x002d, B:13:0x0034, B:15:0x0040, B:17:0x0045, B:18:0x0048), top: B:22:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028 A[Catch: Exception -> 0x0008, TryCatch #0 {Exception -> 0x0008, blocks: (B:4:0x0003, B:7:0x000a, B:9:0x0028, B:11:0x002d, B:13:0x0034, B:15:0x0040, B:17:0x0045, B:18:0x0048), top: B:22:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object getInstance(@NonNull Class<?> implClass, @Nullable Object... params) {
        if (params == null) {
            try {
                params = new Object[]{null};
                RouterLogger.getCoreLogger().m55698w("Reflect to create object \"%s\" with %s constructor params", implClass.getSimpleName(), Integer.valueOf(params.length));
                if (params.length != 0) {
                    return implClass.newInstance();
                }
                for (Constructor<?> constructor : implClass.getConstructors()) {
                    if (isParameterTypeMatch(constructor.getParameterTypes(), params)) {
                        return constructor.newInstance(params);
                    }
                }
                RouterLogger.getCoreLogger().m55697e("Reflect \"%s\" getInstance no match and return \"null\"", implClass);
            } catch (Exception e) {
                RouterLogger.getCoreLogger().m55697e("Reflect \"%s\" getInstance Exception: %s", implClass, e);
            }
        } else {
            RouterLogger.getCoreLogger().m55698w("Reflect to create object \"%s\" with %s constructor params", implClass.getSimpleName(), Integer.valueOf(params.length));
            if (params.length != 0) {
            }
        }
        return null;
    }

    public static boolean isParameterTypeMatch(@NonNull Class<?>[] target, @NonNull Object[] params) {
        if (target.length != params.length) {
            return false;
        }
        for (int i = 0; i < target.length; i++) {
            Class<?> cls = target[i];
            Object obj = params[i];
            Class<?> cls2 = obj != null ? obj.getClass() : null;
            if (cls2 == null) {
                if (!(!cls.isPrimitive())) {
                    return false;
                }
            } else {
                if (cls != cls2 && !cls.isAssignableFrom(cls2) && transform(cls) != transform(cls2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static Class<?> transform(Class<?> clz) {
        if (clz == Byte.class) {
            return Byte.TYPE;
        }
        if (clz == Short.class) {
            return Short.TYPE;
        }
        if (clz == Integer.class) {
            return Integer.TYPE;
        }
        if (clz == Long.class) {
            return Long.TYPE;
        }
        if (clz == Float.class) {
            return Float.TYPE;
        }
        if (clz == Double.class) {
            return Double.TYPE;
        }
        if (clz == Character.class) {
            return Character.TYPE;
        }
        return clz == Boolean.class ? Boolean.TYPE : clz;
    }
}
