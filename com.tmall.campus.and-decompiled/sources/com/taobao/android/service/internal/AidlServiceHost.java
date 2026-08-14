package com.taobao.android.service.internal;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.util.Log;
import com.taobao.android.service.AidlService;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AidlServiceHost extends Service {
    private static final String TAG = "SvcHost";
    private static final Field mAppField;
    final Map<ServiceConnection, ArrayList<AidlService<?, ?>>> mServiceConnections = new HashMap();
    private final Map<String, AidlService<?, ?>> mBoundServices = new HashMap();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean bindService(Intent intent, ServiceConnection serviceConnection, int i) {
        ComponentName componentNameResolveService = resolveService(intent);
        if (componentNameResolveService == null) {
            Log.e(TAG, "No declared service found for " + intent);
            return false;
        }
        String className = componentNameResolveService.getClassName();
        this.mBoundServices.get(className);
        AidlService<?, ?> aidlServiceCreateAidlService = createAidlService(className);
        attachService(aidlServiceCreateAidlService);
        try {
            aidlServiceCreateAidlService.onCreate();
            try {
                serviceConnection.onServiceConnected(componentNameResolveService, aidlServiceCreateAidlService.onBind(intent));
                return true;
            } catch (RuntimeException e) {
                Log.w(TAG, "Failure sending service " + className + " to connection " + serviceConnection, e);
                return false;
            }
        } catch (RuntimeException e2) {
            Log.e(TAG, "Failure creating or binding service " + className, e2);
            return false;
        }
    }

    private ComponentName resolveService(Intent intent) {
        ResolveInfo resolveInfoResolveService = getPackageManager().resolveService(intent, 0);
        if (resolveInfoResolveService == null) {
            return null;
        }
        ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    private AidlService<?, ?> createAidlService(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                return (AidlService) cls.newInstance();
            } catch (Exception e) {
                try {
                    Log.e(TAG, "Failed to instantiate service " + cls, e);
                    return null;
                } catch (ClassCastException unused) {
                    Log.e(TAG, "Resolved service class is not derived from Service: " + str);
                    return null;
                }
            }
        } catch (ClassNotFoundException unused2) {
            Log.e(TAG, "Resolved service class cannot be found: " + str);
            return null;
        }
    }

    private void attachService(Service service) {
        Field field = mAppField;
        if (field != null) {
            try {
                field.set(service, getApplication());
            } catch (IllegalAccessException | IllegalArgumentException unused) {
            }
        }
    }

    static {
        Field declaredField;
        try {
            declaredField = Service.class.getDeclaredField("mApplication");
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException unused) {
            declaredField = null;
        }
        mAppField = declaredField;
    }
}
