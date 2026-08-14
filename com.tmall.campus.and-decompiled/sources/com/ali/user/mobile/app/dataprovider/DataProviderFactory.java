package com.ali.user.mobile.app.dataprovider;

import android.app.Application;
import android.content.Context;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class DataProviderFactory {
    private static Context applicationContext;
    private static IDataProvider dataProvider;
    private static OrangeConfig orangeConfig;

    public static IDataProvider getDataProvider() {
        IDataProvider iDataProvider = dataProvider;
        return iDataProvider == null ? new DataProvider() : iDataProvider;
    }

    public static void setDataProvider(IDataProvider iDataProvider) {
        dataProvider = iDataProvider;
    }

    public static OrangeConfig getOrangeConfig() {
        if (orangeConfig == null) {
            orangeConfig = new OrangeConfig();
        }
        return orangeConfig;
    }

    public static void setOrangeConfig(OrangeConfig orangeConfig2) {
        orangeConfig = orangeConfig2;
    }

    public static synchronized Context getApplicationContext() {
        try {
            Context context = applicationContext;
            if (context != null) {
                return context;
            }
            IDataProvider iDataProvider = dataProvider;
            if (iDataProvider != null) {
                applicationContext = iDataProvider.getContext();
            } else {
                applicationContext = getSystemApp();
            }
            return applicationContext;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static Application getSystemApp() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            Field declaredField = cls.getDeclaredField("mInitialApplication");
            declaredField.setAccessible(true);
            return (Application) declaredField.get(declaredMethod.invoke(null, new Object[0]));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean registerSidToMtop() {
        return getDataProvider().registerSidToMtop();
    }
}
