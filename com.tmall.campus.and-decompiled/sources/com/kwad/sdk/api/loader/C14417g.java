package com.kwad.sdk.api.loader;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.sdk.api.C14399c;
import dalvik.system.DexClassLoader;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.g */
/* JADX INFO: loaded from: classes5.dex */
final class C14417g {
    private static final List<String> aIc;

    static {
        ArrayList arrayList = new ArrayList();
        aIc = arrayList;
        arrayList.add("com.kwad.sdk");
        arrayList.add("com.ksad");
        arrayList.add("com.kwai");
        arrayList.add("kwad.support");
        arrayList.add("android.support.rastermill");
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static ClassLoader m66462a(Context context, ClassLoader classLoader, String str, String str2, String str3) {
        if (C14412b.m66448b(context, "useContextClassLoader", false)) {
            classLoader = context.getClassLoader();
        }
        return new a(str, str2, str3, classLoader);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.g$a */
    public static class a extends DexClassLoader {
        private final ClassLoader aId;

        public a(String str, String str2, String str3, ClassLoader classLoader) {
            super(str, str2, str3, classLoader);
            this.aId = classLoader;
            classLoader.getClass();
        }

        /* JADX INFO: renamed from: da */
        private static boolean m66463da(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.startsWith("com.kwad.sdk.api") || str.startsWith("com.kwad.sdk.liteapi");
        }

        @Override // java.lang.ClassLoader
        public final Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
            Set<String> set;
            if (m66463da(str)) {
                return getParent().loadClass(str);
            }
            Class<?> clsFindLoadedClass = findLoadedClass(str);
            if (clsFindLoadedClass != null) {
                return clsFindLoadedClass;
            }
            try {
                clsFindLoadedClass = findClass(str);
            } catch (ClassNotFoundException unused) {
            }
            if (clsFindLoadedClass != null) {
                return clsFindLoadedClass;
            }
            try {
                clsFindLoadedClass = super.loadClass(str, z);
            } catch (ClassNotFoundException unused2) {
            }
            if (clsFindLoadedClass != null) {
                return clsFindLoadedClass;
            }
            try {
                clsFindLoadedClass = getParent().loadClass(str);
            } catch (ClassNotFoundException unused3) {
            }
            if (clsFindLoadedClass == null && (set = C14399c.aHB) != null && set.contains(str)) {
                throw new ClassNotFoundException(str);
            }
            return clsFindLoadedClass;
        }
    }
}
