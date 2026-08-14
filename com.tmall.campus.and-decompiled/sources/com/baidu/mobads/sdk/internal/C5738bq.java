package com.baidu.mobads.sdk.internal;

import dalvik.system.DexClassLoader;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bq */
/* JADX INFO: loaded from: classes2.dex */
public class C5738bq extends DexClassLoader {
    public C5738bq(String str, String str2, String str3, ClassLoader classLoader) {
        super(str, str2, str3, classLoader);
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        Class<?> clsFindLoadedClass = findLoadedClass(str);
        if (clsFindLoadedClass != null) {
            return clsFindLoadedClass;
        }
        try {
            Class<?> clsFindClass = findClass(str);
            if (clsFindClass != null) {
                return clsFindClass;
            }
        } catch (ClassNotFoundException e) {
            C5719az.m18105e("XAdDexClassLoader", "loadClass failed: " + e.getMessage());
        }
        return super.loadClass(str, z);
    }
}
