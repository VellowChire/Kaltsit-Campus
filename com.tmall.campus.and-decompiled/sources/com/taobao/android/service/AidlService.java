package com.taobao.android.service;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes6.dex */
public class AidlService<I extends IInterface, Stub extends Binder & IInterface> extends Service {
    private static final String TAG = "AidlService";
    private Binder mBinder;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Type[] actualTypeArguments = getActualTypeArguments(getClass());
        Type type = actualTypeArguments[0];
        if (!(type instanceof Class)) {
            throw new IllegalArgumentException(actualTypeArguments[0] + " is not an AIDL interface");
        }
        Type type2 = actualTypeArguments[1];
        if (!(type2 instanceof Class)) {
            throw new IllegalArgumentException(actualTypeArguments[1] + " is not an AIDL Stub class");
        }
        Class cls = (Class) type;
        Class<Stub> cls2 = (Class) type2;
        if (!cls.isAssignableFrom(cls2)) {
            throw new IllegalArgumentException(cls2 + " is not paired with " + cls);
        }
        this.mBinder = createBinder(cls2);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.mBinder = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Log.w(TAG, "Start operation is not allowed for AIDL service.");
        stopSelf(i2);
        return 2;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Binder binder = this.mBinder;
        if (binder != null) {
            return binder;
        }
        throw new IllegalStateException("AidlService is not initialized. Did you forget to call super.onCreate() in onCreate() method of AidlService derived class?");
    }

    private Binder createBinder(Class<Stub> cls) {
        try {
            try {
                return cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (NoSuchMethodException unused) {
                try {
                    return cls.getDeclaredConstructor(getClass()).newInstance(this);
                } catch (NoSuchMethodException unused2) {
                    throw new IllegalArgumentException(cls + " must be either standalone class or inner class of " + getClass() + ", and have a empty constructor.");
                }
            }
        } catch (IllegalAccessException unused3) {
            throw new IllegalArgumentException(cls + " and its empty constructor must be both public.");
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            throw new RuntimeException(targetException);
        } catch (Exception e2) {
            throw new IllegalArgumentException("Stub " + cls + " of service " + getClass() + " cannot be instantiated.", e2);
        }
    }

    private static Type[] getActualTypeArguments(Class<?> cls) {
        while (cls != null) {
            Type genericSuperclass = cls.getGenericSuperclass();
            if (genericSuperclass instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
                if (AidlService.class.equals(parameterizedType.getRawType())) {
                    return parameterizedType.getActualTypeArguments();
                }
            }
            cls = cls.getSuperclass();
        }
        throw new IllegalArgumentException();
    }

    public String toString() {
        if (this.mBinder != null) {
            return "AidlService[" + this.mBinder.getInterfaceDescriptor() + "]";
        }
        return "AidlService[null]";
    }
}
