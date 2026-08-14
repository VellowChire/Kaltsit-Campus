package com.taobao.monitor.impl.common;

import android.app.ActivityManager;
import com.taobao.monitor.impl.util.FieldUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.List;
import java.util.Observer;

/* JADX INFO: loaded from: classes6.dex */
public class ActivityManagerHook {
    public static void start(List<Observer> list) {
        try {
            Class.forName("android.app.ActivityManagerNative");
            Object objectFromField = FieldUtils.getObjectFromField(null, ActivityManager.class.getDeclaredField("IActivityManagerSingleton"));
            Class<?> cls = Class.forName("android.util.Singleton");
            try {
                Method declaredMethod = cls.getDeclaredMethod("get", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(objectFromField, new Object[0]);
            } catch (Exception unused) {
            }
            Field declaredField = cls.getDeclaredField("mInstance");
            Object objectFromField2 = FieldUtils.getObjectFromField(objectFromField, declaredField);
            if (objectFromField2 == null) {
                return;
            }
            Class<?> cls2 = Class.forName("android.app.IActivityManager");
            ActivityManagerProxy activityManagerProxy = new ActivityManagerProxy(objectFromField2);
            Iterator<Observer> it = list.iterator();
            while (it.hasNext()) {
                activityManagerProxy.addObserver(it.next());
            }
            FieldUtils.setFieldToObject(objectFromField, declaredField, objectFromField2, Proxy.newProxyInstance(ActivityManagerHook.class.getClassLoader(), new Class[]{cls2}, activityManagerProxy));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
