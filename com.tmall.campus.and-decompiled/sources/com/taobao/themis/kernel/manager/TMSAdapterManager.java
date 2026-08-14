package com.taobao.themis.kernel.manager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.themis.kernel.basic.DefaultAdapterImpl;
import com.taobao.themis.kernel.basic.TMSAdapter;
import com.taobao.themis.kernel.basic.TMSAdapterFactory;
import com.taobao.themis.kernel.basic.TMSLogger;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class TMSAdapterManager {
    public static TMSLogger.Adapter sLogAdapter;
    public static final Map<Class<?>, Object> sAdapterMap = new ConcurrentHashMap();
    public static final Map<Class<?>, TMSAdapterFactory<?>> sAdapterFactoryMap = new ConcurrentHashMap();

    public static TMSLogger.Adapter getLogAdapter() {
        return sLogAdapter;
    }

    public static <T> void register(@NonNull Class<? super T> cls, @NonNull T t) {
        if (!cls.isInterface() || !TMSAdapter.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException(cls.getSimpleName() + " must be interface and extend TMSAdapter!");
        }
        TMSLogger.m78602d("TMSAdapterManager", "register Adapter " + cls.getSimpleName());
        sAdapterMap.put(cls, t);
    }

    public static <T> void lazyRegister(@NonNull Class<T> cls, @NonNull TMSAdapterFactory<T> tMSAdapterFactory) {
        if (!cls.isInterface() || !TMSAdapter.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException(cls.getSimpleName() + "must be interface and extend TMSAdapter!");
        }
        TMSLogger.m78602d("TMSAdapterManager", "register adapterFactory " + cls.getSimpleName());
        sAdapterFactoryMap.put(cls, tMSAdapterFactory);
    }

    @NonNull
    public static <T> T getNotNull(@NonNull Class<? super T> cls) {
        return (T) getInternal(cls, false);
    }

    @Nullable
    public static <T> T get(@NonNull Class<? super T> cls) {
        return (T) getInternal(cls, true);
    }

    public static <T> T getInternal(@NonNull Class<? super T> cls, boolean z) {
        T t = (T) sAdapterMap.get(cls);
        if (t != null) {
            return t;
        }
        T t2 = (T) getFromFactory(cls);
        if (t2 != null) {
            return t2;
        }
        T t3 = (T) getFromDefaultImpl(cls);
        if (t3 != null) {
            return t3;
        }
        if (z) {
            return null;
        }
        TMSLogger.m78603e("TMSAdapterManager", "get unimplemented adapter with notNull mode! return with mock dynamic proxy");
        return (T) createDynamicProxy(cls);
    }

    @Nullable
    public static synchronized <T> T getFromFactory(@NonNull Class<? super T> cls) {
        Map<Class<?>, Object> map = sAdapterMap;
        T t = (T) map.get(cls);
        if (t != null) {
            return t;
        }
        TMSAdapterFactory<?> tMSAdapterFactory = sAdapterFactoryMap.get(cls);
        if (tMSAdapterFactory == null) {
            return null;
        }
        T t2 = (T) tMSAdapterFactory.get();
        map.put(cls, t2);
        return t2;
    }

    @Nullable
    public static <T> T getFromDefaultImpl(@NonNull Class<? super T> cls) {
        DefaultAdapterImpl defaultAdapterImpl = (DefaultAdapterImpl) cls.getAnnotation(DefaultAdapterImpl.class);
        if (defaultAdapterImpl != null) {
            try {
                Class<?> cls2 = Class.forName(defaultAdapterImpl.value());
                if (cls.isAssignableFrom(cls2)) {
                    T t = (T) cls2.newInstance();
                    sAdapterMap.put(cls, t);
                    return t;
                }
                TMSLogger.m78603e("TMSAdapterManager", "Default impl " + defaultAdapterImpl.value() + " is not instance of " + cls);
            } catch (Throwable th) {
                TMSLogger.m78603e("TMSAdapterManager", "DefaultImpl instantiate exception!" + th);
            }
        }
        return null;
    }

    @NonNull
    public static <T> T createDynamicProxy(@NonNull final Class<? super T> cls) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.taobao.themis.kernel.manager.TMSAdapterManager.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                Class<?> returnType = method.getReturnType();
                TMSLogger.m78603e("TMSAdapterManager", "unimplemented proxy:" + cls.getSimpleName() + "." + method.getName());
                if (!returnType.isPrimitive()) {
                    return null;
                }
                Class<?> cls2 = Boolean.TYPE;
                if (returnType == cls2 || returnType == cls2) {
                    return Boolean.FALSE;
                }
                return 0;
            }
        });
    }
}
