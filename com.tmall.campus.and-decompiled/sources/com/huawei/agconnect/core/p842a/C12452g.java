package com.huawei.agconnect.core.p842a;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.core.Service;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.agconnect.core.a.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C12452g {

    /* JADX INFO: renamed from: a */
    private Map<Class<?>, Service> f52800a = new HashMap();

    /* JADX INFO: renamed from: b */
    private Map<Class<?>, Object> f52801b = new HashMap();

    public C12452g(List<Service> list) {
        if (list == null) {
            return;
        }
        for (Service service : list) {
            this.f52800a.put(service.getInterface(), service);
        }
    }

    /* JADX INFO: renamed from: a */
    private Object m56108a(AGConnectInstance aGConnectInstance, Service service) {
        StringBuilder sb;
        Class<?> type = service.getType();
        if (type == null) {
            return null;
        }
        try {
            Constructor constructorM56109a = m56109a(type, Context.class, AGConnectInstance.class);
            if (constructorM56109a != null) {
                return constructorM56109a.newInstance(aGConnectInstance.getContext(), aGConnectInstance);
            }
            Constructor constructorM56109a2 = m56109a(type, Context.class);
            return constructorM56109a2 != null ? constructorM56109a2.newInstance(aGConnectInstance.getContext()) : type.newInstance();
        } catch (IllegalAccessException e) {
            e = e;
            sb = new StringBuilder();
            sb.append("Instantiate service exception ");
            sb.append(e.getLocalizedMessage());
            Log.e("ServiceRepository", sb.toString());
            return null;
        } catch (InstantiationException e2) {
            e = e2;
            sb = new StringBuilder();
            sb.append("Instantiate service exception ");
            sb.append(e.getLocalizedMessage());
            Log.e("ServiceRepository", sb.toString());
            return null;
        } catch (InvocationTargetException e3) {
            e = e3;
            sb = new StringBuilder();
            sb.append("Instantiate service exception ");
            sb.append(e.getLocalizedMessage());
            Log.e("ServiceRepository", sb.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Constructor m56109a(Class cls, Class... clsArr) {
        boolean z = false;
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes.length == clsArr.length) {
                for (int i = 0; i < clsArr.length; i++) {
                    z = parameterTypes[i] == clsArr[i];
                }
                if (z) {
                    return constructor;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public <T> T m56110a(AGConnectInstance aGConnectInstance, Class<?> cls) {
        T t;
        Service service = this.f52800a.get(cls);
        if (service == null) {
            return null;
        }
        if (service.isSingleton() && (t = (T) this.f52801b.get(cls)) != null) {
            return t;
        }
        T t2 = (T) m56108a(aGConnectInstance, service);
        if (t2 != null && service.isSingleton()) {
            this.f52801b.put(cls, t2);
        }
        return t2;
    }
}
