package com.taobao.falco;

import android.content.Intent;
import anet.channel.util.ALog;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class ActivityInvocationHandler implements InvocationHandler {
    public IActivityHookCallback callback;
    public Object real;

    public interface IActivityHookCallback {
        void onStartActivity(Intent intent);
    }

    public ActivityInvocationHandler(Object obj, IActivityHookCallback iActivityHookCallback) {
        this.real = obj;
        this.callback = iActivityHookCallback;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        IActivityHookCallback iActivityHookCallback;
        if ("startActivity".equals(method.getName())) {
            int i = 0;
            while (true) {
                try {
                    if (i >= objArr.length) {
                        i = 0;
                        break;
                    }
                    if (objArr[i] instanceof Intent) {
                        break;
                    }
                    i++;
                } catch (Throwable th) {
                    ALog.m355e("falco.ActivityInvocation", "invoke error", null, th, new Object[0]);
                }
            }
            Intent intent = (Intent) objArr[i];
            if (intent != null && (iActivityHookCallback = this.callback) != null) {
                iActivityHookCallback.onStartActivity(intent);
            }
        }
        try {
            return method.invoke(this.real, objArr);
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        }
    }
}
