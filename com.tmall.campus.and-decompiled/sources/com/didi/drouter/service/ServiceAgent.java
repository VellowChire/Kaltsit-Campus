package com.didi.drouter.service;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.didi.drouter.service.ICallService;
import com.didi.drouter.store.RouterMeta;
import com.didi.drouter.store.RouterStore;
import com.didi.drouter.utils.ReflectUtil;
import com.didi.drouter.utils.RouterLogger;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ServiceAgent<T> {
    public static final Map<Class<?>, Object> sSingletonInstanceMap = new ConcurrentHashMap();
    public static final Map<Class<?>, WeakReference<Object>> sWeakInstanceMap = new ConcurrentHashMap();

    @Nullable
    public T defaultService;
    public Object feature;
    public final Class<T> function;
    public final List<RouterMeta> orderMetaList = new ArrayList();

    @NonNull
    public String alias = "";

    public ServiceAgent(Class<T> function) {
        this.function = function;
        for (RouterMeta routerMeta : RouterStore.getServiceMetas(function)) {
            if (routerMeta.getRouterType() == RouterMeta.SERVICE) {
                this.orderMetaList.add(routerMeta);
            }
        }
        Collections.sort(this.orderMetaList, new ServiceComparator());
    }

    @NonNull
    public List<T> getAllService(Object... constructors) {
        Object serviceInstance;
        ArrayList arrayList = new ArrayList();
        if (this.function != null) {
            for (RouterMeta routerMeta : this.orderMetaList) {
                String serviceAlias = routerMeta.getServiceAlias();
                routerMeta.getFeatureMatcher();
                if (match(serviceAlias, null)) {
                    if (routerMeta.isDynamic()) {
                        serviceInstance = routerMeta.getDynamicService();
                    } else {
                        serviceInstance = getServiceInstance(routerMeta, constructors);
                    }
                    if (serviceInstance != null) {
                        arrayList.add(serviceInstance);
                    }
                }
            }
        }
        return arrayList;
    }

    public T getService(Object... objArr) {
        Iterator<RouterMeta> it = this.orderMetaList.iterator();
        while (true) {
            if (it.hasNext()) {
                RouterMeta next = it.next();
                String serviceAlias = next.getServiceAlias();
                next.getFeatureMatcher();
                if (match(serviceAlias, null)) {
                    if (next.isDynamic()) {
                        RouterLogger.getCoreLogger().m55696d("[Local] Get dynamic service \"%s\" with impl \"%s\"", this.function.getSimpleName(), next.getDynamicService().getClass().getName());
                        return (T) next.getDynamicService();
                    }
                    T t = (T) getServiceInstance(next, objArr);
                    if (t != null) {
                        if (this.function == ICallService.class && CallHandler.isCallService(t)) {
                            RouterLogger.getCoreLogger().m55696d("[Local] Get ICallService \"%s\" with impl \"%s\"", this.function.getSimpleName(), t.getClass().getSimpleName());
                            return (T) Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{this.function}, new CallHandler(t));
                        }
                        RouterLogger.getCoreLogger().m55696d("[Local] Get service \"%s\" with impl \"%s\"", this.function.getSimpleName(), t.getClass().getSimpleName());
                        return t;
                    }
                }
            } else {
                RouterLogger coreLogger = RouterLogger.getCoreLogger();
                Object[] objArr2 = new Object[2];
                objArr2[0] = this.function.getSimpleName();
                T t2 = this.defaultService;
                objArr2[1] = t2 != null ? t2.getClass().getName() : null;
                coreLogger.m55698w("[Local] Get service \"%s\" fail with default \"%s\"", objArr2);
                return this.defaultService;
            }
        }
    }

    public final boolean match(String alias, IFeatureMatcher<Object> feature) {
        return this.alias.equals(alias) && (feature == null || feature.match(this.feature));
    }

    @Nullable
    public final Object getServiceInstance(RouterMeta meta, Object... parameter) {
        Class<?> routerClass = meta.getRouterClass();
        Object reflectUtil = null;
        if (routerClass == null) {
            return null;
        }
        Map<Class<?>, Object> map = sSingletonInstanceMap;
        Object obj = map.get(routerClass);
        if (obj == null) {
            Map<Class<?>, WeakReference<Object>> map2 = sWeakInstanceMap;
            if (map2.containsKey(routerClass)) {
                obj = map2.get(routerClass).get();
            }
        }
        if (obj == null) {
            synchronized (ServiceAgent.class) {
                try {
                    obj = map.get(routerClass);
                    if (obj == null) {
                        Map<Class<?>, WeakReference<Object>> map3 = sWeakInstanceMap;
                        if (map3.containsKey(routerClass)) {
                            obj = map3.get(routerClass).get();
                        }
                    }
                    if (obj == null) {
                        if (parameter != null && parameter.length == 0 && meta.getRouterProxy() != null) {
                            reflectUtil = meta.getRouterProxy().newInstance(null);
                        }
                        if (reflectUtil == null) {
                            reflectUtil = ReflectUtil.getInstance(routerClass, parameter);
                        }
                        if (reflectUtil != null) {
                            if (meta.getCache() == 2) {
                                map.put(routerClass, reflectUtil);
                            } else if (meta.getCache() == 1) {
                                sWeakInstanceMap.put(routerClass, new WeakReference<>(reflectUtil));
                            }
                            return reflectUtil;
                        }
                        obj = reflectUtil;
                    }
                } finally {
                }
            }
        }
        return obj;
    }

    public static class CallHandler implements InvocationHandler {
        public Object callService;

        public CallHandler(Object callService) {
            this.callService = callService;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] args) {
            Object[] objArr = (Object[]) args[0];
            if (objArr == null) {
                objArr = new Object[]{null};
            }
            Object obj = this.callService;
            if ((obj instanceof ICallService.Type0) && objArr.length == 0) {
                return ((ICallService.Type0) obj).call();
            }
            if ((obj instanceof ICallService.Type1) && objArr.length == 1) {
                return ((ICallService.Type1) obj).call(objArr[0]);
            }
            if ((obj instanceof ICallService.Type2) && objArr.length == 2) {
                return ((ICallService.Type2) obj).call(objArr[0], objArr[1]);
            }
            if ((obj instanceof ICallService.Type3) && objArr.length == 3) {
                return ((ICallService.Type3) obj).call(objArr[0], objArr[1], objArr[2]);
            }
            if ((obj instanceof ICallService.Type4) && objArr.length == 4) {
                return ((ICallService.Type4) obj).call(objArr[0], objArr[1], objArr[2], objArr[3]);
            }
            if ((obj instanceof ICallService.Type5) && objArr.length == 5) {
                return ((ICallService.Type5) obj).call(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            if (obj instanceof ICallService.TypeN) {
                return ((ICallService.TypeN) obj).call(objArr);
            }
            RouterLogger.getCoreLogger().m55697e("%s not match with argument length %s ", this.callService.getClass().getSimpleName(), Integer.valueOf(objArr.length));
            return null;
        }

        public static boolean isCallService(Object instance) {
            return (instance instanceof ICallService.Type0) || (instance instanceof ICallService.Type1) || (instance instanceof ICallService.Type2) || (instance instanceof ICallService.Type3) || (instance instanceof ICallService.Type4) || (instance instanceof ICallService.Type5) || (instance instanceof ICallService.TypeN);
        }
    }

    public static class ServiceComparator implements Comparator<RouterMeta> {
        public ServiceComparator() {
        }

        @Override // java.util.Comparator
        public int compare(RouterMeta o1, RouterMeta o2) {
            return o2.getPriority() - o1.getPriority();
        }
    }
}
