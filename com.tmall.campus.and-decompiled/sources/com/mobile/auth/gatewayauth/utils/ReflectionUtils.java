package com.mobile.auth.gatewayauth.utils;

import android.app.Activity;
import android.app.Application;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.annotations.SafeProtector;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@SafeProtector
public class ReflectionUtils {
    private static volatile Application sApplication;

    public static Activity getActivity() {
        try {
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                Field declaredField = cls.getDeclaredField("mActivities");
                declaredField.setAccessible(true);
                Map map = (Map) declaredField.get(objInvoke);
                for (Object obj : map.values()) {
                    Class<?> cls2 = obj.getClass();
                    Field declaredField2 = cls2.getDeclaredField("paused");
                    declaredField2.setAccessible(true);
                    if (!declaredField2.getBoolean(obj)) {
                        Field declaredField3 = cls2.getDeclaredField("activity");
                        declaredField3.setAccessible(true);
                        return (Activity) declaredField3.get(obj);
                    }
                }
                for (Object obj2 : map.values()) {
                    Class<?> cls3 = obj2.getClass();
                    Field declaredField4 = cls3.getDeclaredField(DXRecyclerLayout.LOAD_MORE_STOPED);
                    declaredField4.setAccessible(true);
                    if (!declaredField4.getBoolean(obj2)) {
                        Field declaredField5 = cls3.getDeclaredField("activity");
                        declaredField5.setAccessible(true);
                        return (Activity) declaredField5.get(obj2);
                    }
                }
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return null;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return null;
                }
            }
        } catch (ClassNotFoundException e) {
            e = e;
            O0000Oo.O000000o(e);
        } catch (IllegalAccessException e2) {
            e = e2;
            O0000Oo.O000000o(e);
        } catch (NoSuchMethodException e3) {
            e = e3;
            O0000Oo.O000000o(e);
        } catch (Exception e4) {
            e = e4;
            O0000Oo.O000000o(e);
        }
        return null;
    }

    public static Application getApplication() {
        try {
            if (sApplication == null) {
                synchronized (ReflectionUtils.class) {
                    if (sApplication == null) {
                        try {
                            Class<?> cls = Class.forName("android.app.ActivityThread");
                            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                            Method method = cls.getMethod("getApplication", new Class[0]);
                            method.setAccessible(true);
                            Object objInvoke2 = method.invoke(objInvoke, new Object[0]);
                            if (objInvoke2 instanceof Application) {
                                sApplication = (Application) objInvoke2;
                            }
                        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | Exception | UnsatisfiedLinkError e) {
                            O0000Oo.O000000o(e);
                        }
                    }
                }
            }
            return sApplication;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }
}
