package com.ali.user.mobile.service;

import android.text.TextUtils;
import com.ali.user.mobile.config.BeanConfig;
import com.ali.user.mobile.log.TLogAdapter;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class ServiceFactory {
    private static final String TAG = "BeanLoader";

    private ServiceFactory() {
    }

    public static boolean registerService(Class<?> cls) {
        Object objNewInstance;
        if (cls == null) {
            return false;
        }
        try {
            if (ServiceContainer.getInstance().getService(cls) != null) {
                return true;
            }
            String beanClassName = getBeanClassName(cls.getName());
            if (TextUtils.isEmpty(beanClassName)) {
                return false;
            }
            Class<?> cls2 = Class.forName(beanClassName);
            try {
                objNewInstance = cls2.getField("INSTANCE").get(null);
            } catch (NoSuchFieldException unused) {
                objNewInstance = cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            }
            if (objNewInstance != null) {
                return ServiceContainer.getInstance().registerService(cls, objNewInstance);
            }
            return false;
        } catch (ClassNotFoundException e) {
            TLogAdapter.m1844e(TAG, e.getMessage());
            return false;
        } catch (InvocationTargetException e2) {
            TLogAdapter.m1844e(TAG, e2.getMessage());
            return false;
        } catch (Exception e3) {
            TLogAdapter.m1844e(TAG, e3.getMessage());
            return false;
        }
    }

    public static <T> T getService(Class<T> cls) {
        registerService(cls);
        return (T) ServiceContainer.getInstance().getService(cls);
    }

    private static String getBeanClassName(String str) {
        try {
            return (String) BeanConfig.class.getMethod("getBeanClassName", String.class).invoke(BeanConfig.class.getConstructor(new Class[0]).newInstance(new Object[0]), str);
        } catch (ClassNotFoundException e) {
            TLogAdapter.m1844e(TAG, e.getMessage());
            return "";
        } catch (InvocationTargetException e2) {
            TLogAdapter.m1844e(TAG, e2.getMessage());
            return "";
        } catch (Exception e3) {
            TLogAdapter.m1844e(TAG, e3.getMessage());
            return "";
        }
    }
}
