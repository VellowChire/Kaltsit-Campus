package com.taobao.android.service;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.taobao.android.annotation.NonMainThread;
import com.taobao.android.exception.BindException;
import com.taobao.android.modular.IAidlServiceBridge;
import com.taobao.android.modular.MLog;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public class Services {
    private static final long KServiceConnectionTimeout = 10000;
    private static final String TAG = "Services";
    private static ClassLoader mSysClassLoader;
    private static volatile boolean sRecyclerSetup;
    private static final Thread sMainThread = Looper.getMainLooper().getThread();
    private static final Map<String, ComponentName> mResolvedServiceCache = new ConcurrentHashMap();
    private static final Map<String, ComponentName> mResolvedServiceSkipCache = new ConcurrentHashMap();
    private static final Map<Activity, List<ServiceConnection>> sManagedServiceConnections = new HashMap();
    private static final Map<Activity, List<IBinder>> sManagedBridgeBinder = new HashMap();
    private static final Object sRecyclerSetupLock = new Object();
    private static boolean mSetClassLoader = false;
    private static final ComponentName KNullCompName = new ComponentName("", "");
    private static final Set<ServiceConnection> sAsyncBindingConnections = Collections.synchronizedSet(new HashSet());
    private static final Set<ServiceConnection> sPendingUnBindConnections = Collections.synchronizedSet(new HashSet());
    private static final Set<String> sClassLoadedSet = new HashSet();

    public interface IBindAsyncCallback {
        void onBindResult(BindException bindException);
    }

    public static class InvocationOnMainThreadException extends RuntimeException {
        private static final long serialVersionUID = -2830620447552102268L;
    }

    @NonMainThread
    public static <T extends IInterface> T get(Activity activity, Class<T> cls) {
        return (T) get((Context) activity, (Class) cls);
    }

    @NonMainThread
    @Deprecated
    public static <T extends IInterface> T get(Context context, Class<T> cls) {
        if (context == null) {
            throw new IllegalArgumentException("Context is null");
        }
        if (cls == null) {
            throw new IllegalArgumentException("Service interface is null");
        }
        if (cls == IAidlServiceBridge.class) {
            IBinder iBinderPeekMe = AidlBridgeService.peekMe(context);
            if (iBinderPeekMe != null) {
                return IAidlServiceBridge.Stub.asInterface(iBinderPeekMe);
            }
            MLog.m78496w(TAG, "AIDL Service Bridge is not ready", new Throwable());
        }
        Intent intentBuildServiceIntent = buildServiceIntent(context, cls, false);
        if (intentBuildServiceIntent == null) {
            MLog.m78495w(TAG, "No matched service for " + cls.getName());
            return null;
        }
        ensureRecyclerSetup(context);
        ManagedServiceConnection managedServiceConnection = new ManagedServiceConnection();
        if (intentBuildServiceIntent.getComponent().getClassName().equals(AidlBridgeService.class.getName())) {
            IBinder iBinderPeekMe2 = AidlBridgeService.peekMe(context);
            if (iBinderPeekMe2 == null) {
                Log.i(TAG, "Find AidlBridgeService null in other process");
                AidlBridgeService.init(context, managedServiceConnection);
                return null;
            }
            try {
                IBinder iBinderBindService = IAidlServiceBridge.Stub.asInterface(iBinderPeekMe2).bindService(buildServiceIntent(context, cls, true));
                Activity activityFindActivity = findActivity(context);
                if (activityFindActivity != null) {
                    Map<Activity, List<IBinder>> map = sManagedBridgeBinder;
                    List<IBinder> arrayList = map.get(activityFindActivity);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        map.put(activityFindActivity, arrayList);
                    }
                    arrayList.add(iBinderBindService);
                }
                return (T) asInterface(iBinderBindService, cls);
            } catch (Exception e) {
                MLog.m78495w(TAG, "Failed to binder to real interface in bridge mode with name is " + cls.getName());
                throw new RuntimeException(e);
            }
        }
        try {
            if (!LocalAidlServices.bindService(context, intentBuildServiceIntent, managedServiceConnection)) {
                if (isMainThread()) {
                    throw new InvocationOnMainThreadException();
                }
                if (!context.bindService(intentBuildServiceIntent, managedServiceConnection, 1)) {
                    MLog.m78495w(TAG, "Failed to bind service: " + cls.getName());
                    try {
                        context.unbindService(managedServiceConnection);
                    } catch (RuntimeException e2) {
                        Log.d(TAG, "Unnecessary unbinding due to " + e2);
                    }
                    return null;
                }
            }
            Activity activityFindActivity2 = findActivity(context);
            if (activityFindActivity2 != null) {
                Map<Activity, List<ServiceConnection>> map2 = sManagedServiceConnections;
                List<ServiceConnection> arrayList2 = map2.get(activityFindActivity2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    map2.put(activityFindActivity2, arrayList2);
                }
                arrayList2.add(managedServiceConnection);
            }
        } catch (ClassNotFoundException unused) {
        }
        try {
            try {
                return (T) asInterface(managedServiceConnection.waitUntilConnected(10000L), cls);
            } catch (ClassNotFoundException e3) {
                MLog.m78495w(TAG, "Failed to cast binder to interface, ClassNotFoundException: " + cls.getName());
                throw new RuntimeException(e3);
            } catch (IllegalAccessException e4) {
                MLog.m78495w(TAG, "Failed to cast binder to interface, IllegalAccessException: " + cls.getName());
                throw new RuntimeException(e4);
            } catch (NoSuchMethodException e5) {
                MLog.m78495w(TAG, "Failed to cast binder to interface, NoSuchMethodException: " + cls.getName());
                throw new RuntimeException(e5);
            } catch (InvocationTargetException e6) {
                Throwable targetException = e6.getTargetException();
                if (targetException instanceof RuntimeException) {
                    throw ((RuntimeException) targetException);
                }
                throw new RuntimeException(e6);
            }
        } catch (InterruptedException unused2) {
            MLog.m78495w(TAG, "Service connection interrupted.");
            return null;
        } catch (TimeoutException unused3) {
            MLog.m78495w(TAG, "Service connection timeout: " + cls.getName());
            return null;
        }
    }

    public static boolean isMainThread() {
        return Thread.currentThread() == sMainThread;
    }

    @Deprecated
    public static <T extends IInterface> void unget(Context context, T t) {
        StrictMode.noteSlowCall("deprecation");
    }

    public static <T extends IInterface> boolean bind(Context context, Class<T> cls, ServiceConnection serviceConnection) {
        Intent intentBuildServiceIntent = buildServiceIntent(context, cls, false);
        if (intentBuildServiceIntent == null) {
            MLog.m78495w(TAG, "No matched service for " + cls.getName());
            return false;
        }
        if (LocalAidlServices.checkConnectionExist(serviceConnection)) {
            throw new RuntimeException("Call bind() with same ServiceConnection instance");
        }
        try {
            if (!LocalAidlServices.bindService(context, intentBuildServiceIntent, serviceConnection)) {
                if (!context.bindService(intentBuildServiceIntent, serviceConnection, 1)) {
                    return false;
                }
            }
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static <T extends IInterface> void bindAsync(final Context context, final Class<T> cls, final ServiceConnection serviceConnection, final IBindAsyncCallback iBindAsyncCallback) {
        ComponentName component;
        final Intent intentBuildServiceIntent = buildServiceIntent(context, cls, false);
        if (intentBuildServiceIntent == null) {
            MLog.m78493e(TAG, "No matched service for " + cls.getName());
            processBindResultCallback(context, iBindAsyncCallback, new BindException(-4, "unfind service " + cls.getName()), serviceConnection, false);
            return;
        }
        if (LocalAidlServices.checkConnectionExist(serviceConnection)) {
            MLog.m78493e(TAG, "Call bind() with same ServiceConnection instance " + cls.getName());
            processBindResultCallback(context, iBindAsyncCallback, new BindException(-1, "Call bind() with same ServiceConnection instance"), serviceConnection, true);
            return;
        }
        if (!sAsyncBindingConnections.add(serviceConnection)) {
            MLog.m78493e(TAG, "ServiceConnection is connecting " + cls.getName());
            processBindResultCallback(context, iBindAsyncCallback, new BindException(-3, "ServiceConnection is connecting"), serviceConnection, false);
            return;
        }
        if (!sClassLoadedSet.contains(cls.getName()) && Looper.myLooper() == Looper.getMainLooper() && (component = intentBuildServiceIntent.getComponent()) != null && !TextUtils.isEmpty(component.getClassName()) && !LocalAidlServices.isServiceLoaded(component.getClassName())) {
            final String className = component.getClassName();
            new Thread("load class") { // from class: com.taobao.android.service.Services.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    final BindException bindException;
                    super.run();
                    try {
                        if (LocalAidlServices.loadServiceClass(context, className) != null) {
                            Services.sClassLoadedSet.add(cls.getName());
                        }
                        bindException = null;
                    } catch (ClassNotFoundException e) {
                        MLog.m78495w(Services.TAG, "bindAsync ClassNotFoundException in child thread " + cls.getName());
                        bindException = new BindException(-2, "class not found", e);
                    }
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.android.service.Services.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BindException bindException2 = bindException;
                            if (bindException2 != null) {
                                C201301 c201301 = C201301.this;
                                Services.processBindResultCallback(context, iBindAsyncCallback, bindException2, serviceConnection, true);
                            } else {
                                C201301 c2013012 = C201301.this;
                                Services.bindAsyncSerivceWithResult(context, intentBuildServiceIntent, serviceConnection, iBindAsyncCallback);
                            }
                        }
                    });
                }
            }.start();
        } else {
            bindAsyncSerivceWithResult(context, intentBuildServiceIntent, serviceConnection, iBindAsyncCallback);
        }
    }

    public static void bindAsyncSerivceWithResult(Context context, Intent intent, ServiceConnection serviceConnection, IBindAsyncCallback iBindAsyncCallback) {
        BindException bindException;
        BindException bindException2 = null;
        try {
            try {
                if (!LocalAidlServices.bindService(context, intent, serviceConnection) && !context.bindService(intent, serviceConnection, 1)) {
                    bindException2 = new BindException(-6, "bind service return false");
                }
            } finally {
                processBindResultCallback(context, iBindAsyncCallback, null, serviceConnection, true);
            }
        } catch (ClassNotFoundException e) {
            bindException = new BindException(-2, "class not found", e);
            processBindResultCallback(context, iBindAsyncCallback, bindException, serviceConnection, true);
        } catch (Throwable th) {
            bindException = new BindException(-5, "bind service error", th);
            processBindResultCallback(context, iBindAsyncCallback, bindException, serviceConnection, true);
        }
    }

    public static void processBindResultCallback(Context context, IBindAsyncCallback iBindAsyncCallback, BindException bindException, ServiceConnection serviceConnection, boolean z) {
        if (z) {
            sAsyncBindingConnections.remove(serviceConnection);
        }
        if (iBindAsyncCallback != null) {
            iBindAsyncCallback.onBindResult(bindException);
        } else if (bindException != null) {
            MLog.m78494e(TAG, "bind exception", bindException);
        }
        if (z && sPendingUnBindConnections.remove(serviceConnection) && bindException == null) {
            unbind(context, serviceConnection);
        }
    }

    public static void unBindAsync(Context context, ServiceConnection serviceConnection) {
        if (sAsyncBindingConnections.contains(serviceConnection)) {
            sPendingUnBindConnections.add(serviceConnection);
        } else {
            sPendingUnBindConnections.remove(serviceConnection);
            unbind(context, serviceConnection);
        }
    }

    public static void unbind(Context context, ServiceConnection serviceConnection) {
        if (context == null || LocalAidlServices.unbindService(context, serviceConnection)) {
            return;
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException unused) {
            Log.d(TAG, "Already unbound: " + serviceConnection.toString());
        }
    }

    @TargetApi(14)
    private static void ensureRecyclerSetup(Context context) {
        if (sRecyclerSetup) {
            return;
        }
        synchronized (sRecyclerSetupLock) {
            try {
                if (sRecyclerSetup) {
                    return;
                }
                findApplication(context).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.taobao.android.service.Services.2
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPaused(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStarted(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStopped(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                        Services.cleanupOnActivityDestroyed(activity);
                        Services.cleanupBridgeBinderOnActivityDestroyed(activity);
                    }
                });
                sRecyclerSetup = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Activity findActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return findActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private static Application findApplication(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        if (context instanceof Activity) {
            return ((Activity) context).getApplication();
        }
        if (context instanceof Service) {
            return ((Service) context).getApplication();
        }
        if (context instanceof ContextWrapper) {
            return findApplication(((ContextWrapper) context).getBaseContext());
        }
        throw new IllegalArgumentException("Failed to find application from context: " + context);
    }

    private static Intent buildServiceIntent(Context context, Class<?> cls, boolean z) {
        String strIntern = cls.getName().intern();
        Intent intent = new Intent(strIntern);
        if (context == null) {
            MLog.m78495w(TAG, "Context shouldn't null");
            return null;
        }
        intent.setPackage(context.getPackageName());
        ComponentName componentName = (z ? mResolvedServiceSkipCache : mResolvedServiceCache).get(strIntern);
        ComponentName componentName2 = KNullCompName;
        if (componentName == componentName2) {
            return null;
        }
        if (componentName == null) {
            ComponentName componentNameResolveServiceIntent = resolveServiceIntent(context, intent, false, z);
            componentName = componentNameResolveServiceIntent == null ? componentName2 : componentNameResolveServiceIntent;
            if (z) {
                mResolvedServiceSkipCache.put(strIntern, componentName);
            } else {
                mResolvedServiceCache.put(strIntern, componentName);
            }
        }
        intent.setComponent(componentName);
        return intent;
    }

    private static ComponentName resolveServiceIntent(final Context context, final Intent intent, boolean z, boolean z2) {
        List<ResolveInfo> listQueryIntentServices;
        if (context == null || (listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0)) == null || listQueryIntentServices.isEmpty()) {
            return null;
        }
        int size = listQueryIntentServices.size();
        if (size >= 2) {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            if (AidlBridgeService.class.getName().equals(serviceInfo.name)) {
                size--;
                if (equal(serviceInfo.processName, procname(context)) || z2) {
                    listQueryIntentServices.remove(0);
                }
            }
        }
        if (size > 1) {
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo2 = it.next().serviceInfo;
                if (context.getPackageName().equals(serviceInfo2.packageName) && !z) {
                    Log.w(TAG, "Find one more, use >> " + serviceInfo2.packageName + "/" + serviceInfo2.name);
                    return new ComponentName(serviceInfo2.packageName, serviceInfo2.name.intern());
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Resolve more than one service for ");
            sb.append(intent.getAction());
            if (z2) {
                sb.append(" -s ");
            }
            if (z) {
                sb.append(" -d ");
            }
            sb.append(" [p:");
            sb.append(context.getPackageName());
            sb.append("] ");
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (resolveInfo.serviceInfo != null) {
                    sb.append(">> ");
                    sb.append(resolveInfo.serviceInfo.packageName);
                    sb.append("/");
                    sb.append(resolveInfo.serviceInfo.name);
                }
            }
            throw new IllegalStateException(sb.toString());
        }
        if (!z) {
            ServiceInfo serviceInfo3 = listQueryIntentServices.get(0).serviceInfo;
            Log.w(TAG, ">> " + serviceInfo3.packageName + "/" + serviceInfo3.name);
            return new ComponentName(serviceInfo3.packageName, serviceInfo3.name.intern());
        }
        int i = context.getApplicationInfo().uid;
        for (ResolveInfo resolveInfo2 : listQueryIntentServices) {
            if (size > 1) {
                Log.w(TAG, ">> " + resolveInfo2.serviceInfo.packageName + "/" + resolveInfo2.serviceInfo.name);
            }
            if (resolveInfo2.serviceInfo.applicationInfo.uid == i) {
                ServiceInfo serviceInfo4 = resolveInfo2.serviceInfo;
                return new ComponentName(serviceInfo4.packageName, serviceInfo4.name.intern());
            }
        }
        Activity activityFindActivity = findActivity(context);
        if (activityFindActivity != null) {
            activityFindActivity.runOnUiThread(new Runnable() { // from class: com.taobao.android.service.Services.3
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(context, "Using mismatched service " + intent.getAction() + "\nSee logcat for details (TAG:" + Services.TAG + ")", 1).show();
                }
            });
        }
        Log.w(TAG, "Potential mismatched service for " + intent.getAction());
        for (ResolveInfo resolveInfo3 : listQueryIntentServices) {
            Log.w(TAG, "  " + resolveInfo3.serviceInfo.packageName + "/" + resolveInfo3.serviceInfo.name);
        }
        return null;
    }

    private static boolean equal(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    private static String procname(Context context) {
        int iMyPid = Process.myPid();
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static void cleanupOnActivityDestroyed(Activity activity) {
        List<ServiceConnection> listRemove = sManagedServiceConnections.remove(activity);
        if (listRemove == null || listRemove.isEmpty()) {
            return;
        }
        for (ServiceConnection serviceConnection : listRemove) {
            try {
                unbind(activity, serviceConnection);
            } catch (RuntimeException e) {
                MLog.m78496w(TAG, "Failed to unbind service: " + serviceConnection, e);
            }
        }
    }

    public static void cleanupBridgeBinderOnActivityDestroyed(Activity activity) {
        List<IBinder> listRemove = sManagedBridgeBinder.remove(activity);
        if (listRemove == null || listRemove.isEmpty()) {
            return;
        }
        for (IBinder iBinder : listRemove) {
            IBinder iBinderPeekMe = AidlBridgeService.peekMe(activity);
            if (iBinderPeekMe != null) {
                try {
                    Log.d(TAG, "cleanupBridgeBinderOnActivityDestroyed :" + iBinderPeekMe.toString());
                    IAidlServiceBridge.Stub.asInterface(iBinderPeekMe).unbindService(iBinder);
                } catch (Exception e) {
                    MLog.m78496w(TAG, "Failed to unbind bridge binder: " + iBinderPeekMe, e);
                }
            }
        }
    }

    private static <T extends IInterface> T asInterface(IBinder iBinder, Class<T> cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        if (iBinder == null) {
            return null;
        }
        T t = (T) iBinder.queryLocalInterface(cls.getName());
        if (t != null) {
            return t;
        }
        return (T) Class.forName(cls.getName() + "$Stub", false, cls.getClassLoader()).getMethod("asInterface", IBinder.class).invoke(null, iBinder);
    }

    public static void setSystemClassloader(ClassLoader classLoader) {
        if (mSetClassLoader) {
            return;
        }
        mSysClassLoader = classLoader;
        mSetClassLoader = true;
    }

    public static ClassLoader getSystemClassloader() {
        return Services.class.getClassLoader();
    }
}
