package com.taobao.android.service;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.ComponentCallbacks;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Debug;
import android.os.IBinder;
import android.util.Log;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.android.modular.MLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
class LocalAidlServices {
    private static final Method Service_attach;
    private static final String TAG = "LocalSvc";
    private static final Map<String, ServiceRecord> mServices = new HashMap();
    private static final HashMap<ServiceConnection, String> mConnectionMap = new HashMap<>();

    public static boolean isServiceLoaded(String str) {
        ServiceRecord serviceRecord = mServices.get(str);
        return (serviceRecord == null || serviceRecord.service == null) ? false : true;
    }

    public static boolean bindService(Context context, Intent intent, ServiceConnection serviceConnection) throws ClassNotFoundException {
        ComponentName component = intent.getComponent();
        if (component == null) {
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
            if (resolveInfoResolveService == null) {
                return false;
            }
            ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
            component = new ComponentName(serviceInfo.packageName, serviceInfo.name.intern());
        }
        Map<String, ServiceRecord> map = mServices;
        ServiceRecord serviceRecordCreateAndBindService = map.get(component.getClassName());
        if (serviceRecordCreateAndBindService == null) {
            serviceRecordCreateAndBindService = createAndBindService(context, intent, component);
            if (serviceRecordCreateAndBindService == null) {
                return false;
            }
            map.put(component.getClassName(), serviceRecordCreateAndBindService);
        }
        serviceRecordCreateAndBindService.add(serviceConnection);
        mConnectionMap.put(serviceConnection, component.getClassName());
        try {
            long jThreadCpuTimeNanos = Debug.threadCpuTimeNanos();
            serviceConnection.onServiceConnected(component, serviceRecordCreateAndBindService.binder);
            logExcessiveElapse(jThreadCpuTimeNanos + 2000000, serviceConnection, ".onServiceConnected()");
            return true;
        } catch (RuntimeException e) {
            MLog.m78496w(TAG, serviceConnection + ".onServiceConnected()", e);
            return true;
        }
    }

    public static boolean checkConnectionExist(ServiceConnection serviceConnection) {
        return mConnectionMap.get(serviceConnection) != null;
    }

    private static ServiceRecord createAndBindService(Context context, Intent intent, ComponentName componentName) throws ClassNotFoundException {
        IBinder iBinderOnBind;
        long jThreadCpuTimeNanos;
        Class<? extends Service> clsLoadServiceClass = loadServiceClass(context, componentName.getClassName());
        if (clsLoadServiceClass == null || !AidlService.class.isAssignableFrom(clsLoadServiceClass)) {
            return null;
        }
        try {
            long jThreadCpuTimeNanos2 = Debug.threadCpuTimeNanos();
            Service serviceNewInstance = clsLoadServiceClass.newInstance();
            logExcessiveElapse(jThreadCpuTimeNanos2 + 2000000, clsLoadServiceClass.getName(), "()");
            Application application = getApplication(context);
            attach(context, clsLoadServiceClass, serviceNewInstance, application);
            try {
                long jThreadCpuTimeNanos3 = Debug.threadCpuTimeNanos();
                serviceNewInstance.onCreate();
                logExcessiveElapse(jThreadCpuTimeNanos3 + 5000000, serviceNewInstance, ".onCreate()");
            } catch (RuntimeException e) {
                MLog.m78496w(TAG, serviceNewInstance + ".onCreate()", e);
            }
            try {
                jThreadCpuTimeNanos = Debug.threadCpuTimeNanos();
                iBinderOnBind = serviceNewInstance.onBind(intent);
            } catch (RuntimeException e2) {
                e = e2;
                iBinderOnBind = null;
            }
            try {
                logExcessiveElapse(jThreadCpuTimeNanos + 2000000, serviceNewInstance, ".onBind()");
                if (iBinderOnBind == null) {
                    Log.e(TAG, serviceNewInstance + ".onBind() should never return null.");
                }
            } catch (RuntimeException e3) {
                e = e3;
                MLog.m78496w(TAG, serviceNewInstance + ".onBind()", e);
            }
            if (iBinderOnBind == null) {
                try {
                    long jThreadCpuTimeNanos4 = Debug.threadCpuTimeNanos();
                    serviceNewInstance.onDestroy();
                    logExcessiveElapse(jThreadCpuTimeNanos4 + 5000000, serviceNewInstance, ".onDestroy()");
                } catch (RuntimeException e4) {
                    MLog.m78496w(TAG, serviceNewInstance + ".onDestroy()", e4);
                }
                return null;
            }
            registerComponentCallbacks(application, serviceNewInstance);
            return new ServiceRecord(application, intent, iBinderOnBind, serviceNewInstance);
        } catch (IllegalAccessException e5) {
            MLog.m78496w(TAG, "Constructor of " + componentName.getClassName() + " is inaccessible", e5);
            return null;
        } catch (InstantiationException e6) {
            MLog.m78496w(TAG, "Failed to instantiate " + componentName.getClassName(), e6);
            return null;
        }
    }

    private static void logExcessiveElapse(long j, Object obj, String str) {
        long jThreadCpuTimeNanos = Debug.threadCpuTimeNanos() - j;
        if (jThreadCpuTimeNanos <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(obj.toString());
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(" exceed the deadline ");
        sb.append(jThreadCpuTimeNanos / C11367C.MICROS_PER_SECOND);
        sb.append("ms (thread CPU time)");
        Log.w(TAG, sb.toString());
    }

    public static boolean unbindService(Context context, ServiceConnection serviceConnection) {
        ServiceRecord serviceRecord;
        String strRemove = mConnectionMap.remove(serviceConnection);
        if (strRemove == null || (serviceRecord = mServices.get(strRemove)) == null) {
            return false;
        }
        if (!serviceRecord.remove(serviceConnection)) {
            MLog.m78493e(TAG, "Internal inconsistency, please report this to the corresponding dev team: " + serviceConnection + " @ " + strRemove);
        }
        try {
            serviceConnection.onServiceDisconnected(new ComponentName(context.getPackageName(), serviceRecord.service.getClass().getName()));
        } catch (RuntimeException e) {
            MLog.m78496w(TAG, serviceConnection + ".onServiceDisconnected()", e);
        }
        if (!serviceRecord.isEmpty()) {
            return true;
        }
        mServices.remove(strRemove);
        unregisterComponentCallbacks(serviceRecord.app, serviceRecord.service);
        try {
            serviceRecord.service.onUnbind(serviceRecord.intent);
        } catch (RuntimeException e2) {
            MLog.m78496w(TAG, serviceRecord.service + ".onUnbind()", e2);
        }
        try {
            serviceRecord.service.onDestroy();
            return true;
        } catch (RuntimeException e3) {
            MLog.m78496w(TAG, serviceRecord.service + ".onDestroy()", e3);
            return true;
        }
    }

    @TargetApi(14)
    private static void registerComponentCallbacks(Application application, ComponentCallbacks componentCallbacks) {
        application.registerComponentCallbacks(componentCallbacks);
    }

    @TargetApi(14)
    private static void unregisterComponentCallbacks(Application application, ComponentCallbacks componentCallbacks) {
        if (application != null) {
            application.unregisterComponentCallbacks(componentCallbacks);
        }
    }

    public static Class<? extends Service> loadServiceClass(Context context, String str) throws ClassNotFoundException {
        try {
            if (Services.getSystemClassloader() != null) {
                return Services.getSystemClassloader().loadClass(str);
            }
            return context.getClassLoader().loadClass(str);
        } catch (ClassCastException unused) {
            MLog.m78493e(TAG, "Not a Service derived class: " + str);
            return null;
        }
    }

    private static void attach(Context context, Class<? extends Service> cls, Service service, Application application) {
        Method method = Service_attach;
        if (method == null) {
            return;
        }
        try {
            method.invoke(service, context, null, cls.getName(), null, application, null);
        } catch (IllegalAccessException e) {
            MLog.m78494e(TAG, "Unexpected exception when attaching service.", e);
        } catch (InvocationTargetException e2) {
            throw new RuntimeException(e2.getTargetException());
        }
    }

    private static Application getApplication(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getApplication();
        }
        if (context instanceof Service) {
            return ((Service) context).getApplication();
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        MLog.m78495w(TAG, "Cannot discover application from context " + context);
        return null;
    }

    static {
        Method declaredMethod = null;
        try {
            declaredMethod = Service.class.getDeclaredMethod("attach", Context.class, Class.forName("android.app.ActivityThread"), String.class, IBinder.class, Application.class, Object.class);
            declaredMethod.setAccessible(true);
        } catch (ClassNotFoundException e) {
            Log.e(TAG, "Incompatible ROM", e);
        } catch (NoSuchMethodException e2) {
            Log.e(TAG, "Incompatible ROM", e2);
        }
        Service_attach = declaredMethod;
    }

    public static class ServiceRecord extends CopyOnWriteArrayList<ServiceConnection> {
        private static final long serialVersionUID = 1;
        final Application app;
        final IBinder binder;
        final Intent intent;
        final Service service;

        public ServiceRecord(Application application, Intent intent, IBinder iBinder, Service service) {
            this.app = application;
            this.intent = intent;
            this.binder = iBinder;
            this.service = service;
        }
    }
}
