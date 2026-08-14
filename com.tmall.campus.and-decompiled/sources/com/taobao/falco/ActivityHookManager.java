package com.taobao.falco;

import android.os.Build;
import com.taobao.falco.ActivityInvocationHandler;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes6.dex */
public class ActivityHookManager {
    public void hookAMS(ActivityInvocationHandler.IActivityHookCallback iActivityHookCallback) {
        if (Build.VERSION.SDK_INT > 28) {
            hookAMSAfter28(iActivityHookCallback);
        } else {
            hookAMSAfter26(iActivityHookCallback);
        }
    }

    public final void hookAMSAfter26(ActivityInvocationHandler.IActivityHookCallback iActivityHookCallback) {
        try {
            Field declaredField = Class.forName("android.app.ActivityManager").getDeclaredField("IActivityManagerSingleton");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Field declaredField2 = Class.forName("android.util.Singleton").getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Class<?> cls = Class.forName("android.app.IActivityManager");
            declaredField2.set(obj, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, new ActivityInvocationHandler(obj2, iActivityHookCallback)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void hookAMSAfter28(ActivityInvocationHandler.IActivityHookCallback iActivityHookCallback) {
        try {
            Field declaredField = Class.forName("android.app.ActivityTaskManager").getDeclaredField("IActivityTaskManagerSingleton");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Field declaredField2 = Class.forName("android.util.Singleton").getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 != null) {
                Class<?> cls = Class.forName("android.app.IActivityTaskManager");
                declaredField2.set(obj, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, new ActivityInvocationHandler(obj2, iActivityHookCallback)));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
