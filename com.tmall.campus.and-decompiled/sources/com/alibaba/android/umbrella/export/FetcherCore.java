package com.alibaba.android.umbrella.export;

import androidx.annotation.NonNull;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class FetcherCore<T> {
    public volatile T _serviceIMP;

    /* JADX INFO: renamed from: t */
    public volatile Class<T> f4367t;

    public interface FetchCallback<V> {
        @NonNull
        V call();
    }

    public FetcherCore(Class<T> cls) {
        this.f4367t = cls;
    }

    public T get(FetchCallback<T> fetchCallback) {
        if (this._serviceIMP == null) {
            synchronized (FetcherCore.class) {
                try {
                    if (this._serviceIMP == null) {
                        this._serviceIMP = (T) getDefaultServiceIMP(this.f4367t);
                        if (this._serviceIMP == null) {
                            this._serviceIMP = fetchCallback.call();
                        }
                    }
                } finally {
                }
            }
        }
        return this._serviceIMP;
    }

    public static <T> T getDefaultServiceIMP(Class<T> cls) {
        String strReplace;
        String name = cls.getName();
        if (name.endsWith("Interface")) {
            strReplace = name.replace("Interface", "Imp");
        } else {
            strReplace = name + "Imp";
        }
        try {
            Class<?> cls2 = Class.forName(strReplace);
            try {
                Method declaredMethod = cls2.getDeclaredMethod("getInstance", new Class[0]);
                if (declaredMethod != null) {
                    return (T) declaredMethod.invoke(null, new Object[0]);
                }
                return null;
            } catch (Exception unused) {
                System.out.println("UmbrellaServiceFetcher, error when use getInstance() -> " + strReplace + "interface name = " + name);
                try {
                    return (T) cls2.newInstance();
                } catch (Exception unused2) {
                    System.out.println("UmbrellaServiceFetcher, error when use constructor -> " + strReplace + "interface name = " + name);
                    return null;
                }
            }
        } catch (Exception unused3) {
            System.out.println("UmbrellaServiceFetcher, error when Class.forName(" + strReplace + "), interface name = " + name);
            return null;
        }
    }
}
