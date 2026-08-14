package anet.channel.session.okhttp;

import anet.channel.util.ALog;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ReflectUtils {
    public static Method class_getConstructor;
    public static Method method_getMethods;
    public static volatile boolean reflectValid;

    static {
        try {
            method_getMethods = Class.class.getDeclaredMethod("getMethods", new Class[0]);
            class_getConstructor = Class.class.getDeclaredMethod("getConstructors", new Class[0]);
            reflectValid = true;
        } catch (Throwable unused) {
            reflectValid = false;
        }
    }

    public static Method getDeclaredMethod(Object obj, String str, Class<?>... clsArr) throws Exception {
        if (reflectValid) {
            ALog.m356e("ReflectUtils", "getDeclaredMethod, isFixOkhttpOpen true, name=" + str, null, new Object[0]);
            return ((Class) obj).getDeclaredMethod(str, clsArr);
        }
        throw new NoSuchMethodException();
    }

    public static Method getMethod(Object obj, String str, Class<?>... clsArr) throws Exception {
        if (reflectValid) {
            for (Method method : (Method[]) method_getMethods.invoke(obj, new Object[0])) {
                if (method.getName().equals(str) && Arrays.deepEquals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
        }
        throw new NoSuchMethodException();
    }

    public static Constructor getConstructor(Object obj, Class<?>... clsArr) throws Exception {
        if (reflectValid) {
            for (Constructor constructor : (Constructor[]) class_getConstructor.invoke(obj, new Object[0])) {
                if (Arrays.deepEquals(constructor.getParameterTypes(), clsArr)) {
                    return constructor;
                }
            }
        }
        throw new NoSuchMethodException();
    }
}
