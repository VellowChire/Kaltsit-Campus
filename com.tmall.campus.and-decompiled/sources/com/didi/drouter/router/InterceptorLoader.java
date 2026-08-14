package com.didi.drouter.router;

import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import com.didi.drouter.store.RouterMeta;
import com.didi.drouter.store.RouterStore;
import com.didi.drouter.utils.ReflectUtil;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class InterceptorLoader {
    public static final Map<Class<? extends IRouterInterceptor>, IRouterInterceptor> sStaticInstanceMap = new ArrayMap();
    public static final Map<Class<? extends IRouterInterceptor>, WeakReference<IRouterInterceptor>> sWeakInstanceMap = new ArrayMap();
    public static final Set<Class<? extends IRouterInterceptor>> globalInterceptor = new ArraySet();

    static {
        for (Map.Entry<Object, RouterMeta> entry : RouterStore.getInterceptors().entrySet()) {
            if (entry.getValue().isGlobal()) {
                if (entry.getKey() instanceof String) {
                    globalInterceptor.add(getInterceptorClz((String) entry.getKey()));
                } else {
                    globalInterceptor.add((Class) entry.getKey());
                }
            }
        }
    }

    @NonNull
    public static Queue<IRouterInterceptor> loadGlobal() {
        ArraySet arraySet = new ArraySet(globalInterceptor);
        PriorityQueue priorityQueue = new PriorityQueue(5, new InterceptorComparator());
        Iterator<E> it = arraySet.iterator();
        while (it.hasNext()) {
            priorityQueue.add(getInstance((Class) it.next()));
        }
        return priorityQueue;
    }

    @NonNull
    public static Queue<IRouterInterceptor> loadRelated(@NonNull RouterMeta meta) {
        ArraySet arraySet = new ArraySet();
        Class<? extends IRouterInterceptor>[] interceptors = meta.getInterceptors();
        if (interceptors != null) {
            arraySet.addAll(Arrays.asList(interceptors));
        }
        String[] interceptorNames = meta.getInterceptorNames();
        if (interceptorNames != null) {
            for (String str : interceptorNames) {
                arraySet.add(getInterceptorClz(str));
            }
        }
        PriorityQueue priorityQueue = new PriorityQueue(5, new InterceptorComparator());
        Iterator<E> it = arraySet.iterator();
        while (it.hasNext()) {
            priorityQueue.add(getInstance((Class) it.next()));
        }
        return priorityQueue;
    }

    public static class InterceptorComparator implements Comparator<IRouterInterceptor> {
        public InterceptorComparator() {
        }

        @Override // java.util.Comparator
        public int compare(IRouterInterceptor o1, IRouterInterceptor o2) {
            return RouterStore.getInterceptors().get(o2.getClass()).getPriority() - RouterStore.getInterceptors().get(o1.getClass()).getPriority();
        }
    }

    public static Class<? extends IRouterInterceptor> getInterceptorClz(String name) {
        RouterMeta routerMeta = RouterStore.getInterceptors().get(name);
        if (routerMeta != null) {
            return routerMeta.getRouterClass();
        }
        return null;
    }

    public static IRouterInterceptor getInstance(Class<? extends IRouterInterceptor> clz) {
        Map<Class<? extends IRouterInterceptor>, IRouterInterceptor> map = sStaticInstanceMap;
        IRouterInterceptor iRouterInterceptor = map.get(clz);
        if (iRouterInterceptor == null) {
            Map<Class<? extends IRouterInterceptor>, WeakReference<IRouterInterceptor>> map2 = sWeakInstanceMap;
            if (map2.containsKey(clz)) {
                iRouterInterceptor = map2.get(clz).get();
            }
        }
        if (iRouterInterceptor == null) {
            synchronized (InterceptorLoader.class) {
                try {
                    iRouterInterceptor = map.get(clz);
                    if (iRouterInterceptor == null) {
                        Map<Class<? extends IRouterInterceptor>, WeakReference<IRouterInterceptor>> map3 = sWeakInstanceMap;
                        if (map3.containsKey(clz)) {
                            iRouterInterceptor = map3.get(clz).get();
                        }
                    }
                    if (iRouterInterceptor == null) {
                        RouterMeta routerMetaAssembleInterceptor = RouterStore.getInterceptors().get(clz);
                        if (routerMetaAssembleInterceptor == null) {
                            routerMetaAssembleInterceptor = RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(clz, null, 0, false, 0);
                            RouterStore.getInterceptors().put(clz, routerMetaAssembleInterceptor);
                        }
                        IRouterInterceptor iRouterInterceptor2 = routerMetaAssembleInterceptor.getRouterProxy() != null ? (IRouterInterceptor) routerMetaAssembleInterceptor.getRouterProxy().newInstance(null) : null;
                        if (iRouterInterceptor2 == null) {
                            iRouterInterceptor2 = (IRouterInterceptor) ReflectUtil.getInstance(clz, new Object[0]);
                        }
                        if (routerMetaAssembleInterceptor.getCache() == 2) {
                            map.put(clz, iRouterInterceptor2);
                        } else if (routerMetaAssembleInterceptor.getCache() == 1) {
                            sWeakInstanceMap.put(clz, new WeakReference<>(iRouterInterceptor2));
                        }
                        iRouterInterceptor = iRouterInterceptor2;
                    }
                } finally {
                }
            }
        }
        return iRouterInterceptor;
    }
}
