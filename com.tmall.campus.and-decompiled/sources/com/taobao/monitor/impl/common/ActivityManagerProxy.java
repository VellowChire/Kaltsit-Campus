package com.taobao.monitor.impl.common;

import android.os.Build;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.util.TimeUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Observable;

/* JADX INFO: compiled from: ActivityManagerHook.java */
/* JADX INFO: loaded from: classes6.dex */
public class ActivityManagerProxy extends Observable implements InvocationHandler {
    public final Object real;

    public ActivityManagerProxy(Object obj) {
        this.real = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (method.getName().contains("startActivity") && Build.VERSION.SDK_INT <= 28) {
            GlobalStats.jumpTime = TimeUtils.currentTimeMillis();
        }
        try {
            return method.invoke(this.real, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException != null && (targetException instanceof IllegalArgumentException) && method.getName().equals("reportSizeConfigurations")) {
                setChanged();
                notifyObservers(targetException);
                return null;
            }
            if (targetException != null && method.getName().equals("isTopOfTask") && (targetException instanceof IllegalArgumentException)) {
                return Boolean.FALSE;
            }
            throw targetException;
        }
    }
}
