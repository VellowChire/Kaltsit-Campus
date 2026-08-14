package com.didi.drouter.store;

import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.collection.ArraySet;
import com.didi.drouter.loader.host.InterceptorLoader;
import com.didi.drouter.loader.host.RouterLoader;
import com.didi.drouter.loader.host.ServiceLoader;
import com.didi.drouter.utils.ReflectUtil;
import com.didi.drouter.utils.RouterLogger;
import com.didi.drouter.utils.TextUtils;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
public class RouterStore {
    public static volatile boolean initialized;
    public static final Map<String, Object> routerMetas = new ConcurrentHashMap();
    public static final Map<Object, RouterMeta> interceptorMetas = new ConcurrentHashMap();
    public static final Map<Class<?>, Set<RouterMeta>> serviceMetas = new ConcurrentHashMap();
    public static final Set<String> loadRecord = new CopyOnWriteArraySet();
    public static final CountDownLatch latch = new CountDownLatch(1);

    public static void checkAndLoad(final String app, boolean async) {
        Set<String> set = loadRecord;
        if (set.contains(app)) {
            return;
        }
        synchronized (RouterStore.class) {
            try {
                if (!set.contains(app)) {
                    set.add(app);
                    if (!async) {
                        Log.d("DRouterCore", "DRouter start load router table sync");
                        load(app);
                    } else {
                        new Thread("drouter-table-thread") { // from class: com.didi.drouter.store.RouterStore.1
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                Log.d("DRouterCore", "DRouter start load router table in drouter-table-thread");
                                RouterStore.load(app);
                            }
                        }.start();
                    }
                }
            } finally {
            }
        }
    }

    public static void load(String app) {
        boolean zLoadPluginTable;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ("host".equals(app)) {
            zLoadPluginTable = loadHostTable();
            initialized = true;
            latch.countDown();
        } else {
            zLoadPluginTable = loadPluginTable(app, Pair.create(DXMonitorConstant.DX_MONITOR_ROUTER, routerMetas), Pair.create("Interceptor", interceptorMetas), Pair.create("Service", serviceMetas));
        }
        if (!zLoadPluginTable) {
            RouterLogger.getCoreLogger().m55697e("DRouterTable in app \"%s\" not found, please apply drouter plugin first.", app);
        }
        RouterLogger.getCoreLogger().m55696d("[===DRouter load complete=== waste time: %sms]", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static boolean loadHostTable() {
        try {
            new RouterLoader().load(routerMetas);
            new InterceptorLoader().load(interceptorMetas);
            new ServiceLoader().load(serviceMetas);
            return true;
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    public static boolean loadPluginTable(String packageName, Pair... targets) {
        try {
            for (Pair pair : targets) {
                ((MetaLoader) ReflectUtil.getInstance(Class.forName(String.format("com.didi.drouter.loader.%s.%sLoader", packageName, pair.first)), new Object[0])).load((Map) pair.second);
            }
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @NonNull
    public static Set<RouterMeta> getRouterMetas(@NonNull Uri uriKey) {
        check();
        ArraySet arraySet = new ArraySet();
        Map<String, Object> map = routerMetas;
        Object obj = map.get(TextUtils.getStandardRouterKey(uriKey));
        if (obj instanceof RouterMeta) {
            arraySet.add((RouterMeta) obj);
        }
        Map map2 = (Map) map.get("RegexRouter");
        if (map2 != null) {
            for (RouterMeta routerMeta : map2.values()) {
                if (routerMeta.isRegexMatch(uriKey)) {
                    arraySet.add(routerMeta);
                }
            }
        }
        return arraySet;
    }

    @NonNull
    public static Map<Object, RouterMeta> getInterceptors() {
        check();
        return interceptorMetas;
    }

    @NonNull
    public static Set<RouterMeta> getServiceMetas(Class<?> interfaceClass) {
        check();
        Set<RouterMeta> set = serviceMetas.get(interfaceClass);
        return set == null ? Collections.emptySet() : set;
    }

    public static void check() {
        if (initialized) {
            return;
        }
        checkAndLoad("host", false);
        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
