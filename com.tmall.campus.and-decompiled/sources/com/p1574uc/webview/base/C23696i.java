package com.p1574uc.webview.base;

import android.os.Build;
import com.p1574uc.webview.base.p1576io.C23700d;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: com.uc.webview.base.i */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23696i extends DexClassLoader {
    /* JADX INFO: renamed from: a */
    public static ClassLoader m81592a(File file, File file2, File file3, ClassLoader classLoader) {
        String absolutePath = file.getAbsolutePath();
        String absolutePath2 = file2.getAbsolutePath();
        String absolutePath3 = file3.getAbsolutePath();
        ClassLoader classLoaderM81593a = m81593a(absolutePath, absolutePath2, absolutePath3, classLoader);
        return classLoaderM81593a == null ? new C23696i(absolutePath, absolutePath2, absolutePath3, classLoader) : classLoaderM81593a;
    }

    /* JADX INFO: renamed from: a */
    private static ClassLoader m81593a(String str, String str2, String str3, ClassLoader classLoader) {
        if (Build.VERSION.SDK_INT < 27 || !GlobalSettings.getBoolValue(79)) {
            return null;
        }
        try {
            Constructor<?> constructor = Class.forName("dalvik.system.DelegateLastClassLoader", true, C23696i.class.getClassLoader()).getConstructor(String.class, String.class, ClassLoader.class);
            constructor.setAccessible(true);
            return (ClassLoader) constructor.newInstance(m81594a(str, str2), str3, classLoader);
        } catch (Throwable th) {
            Log.m81522w("UCLoader", "failed", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m81595a(String str, String str2, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (z) {
            File file = new File(str2);
            if (i == 29 && "vivo".equalsIgnoreCase(Build.MANUFACTURER)) {
                File file2 = new File(file, "oat");
                Log.rInfo("UCLoader", "maybeCleanOptimizedFile 2 odexDir:".concat(String.valueOf(file2)));
                if (file2.isDirectory()) {
                    C23700d.m81637a("UCLoader", file2);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    private static String m81594a(String str, String str2) {
        m81595a(str, str2, true);
        int i = Build.VERSION.SDK_INT;
        if (i == 30 || i == 31 || i == 32) {
            return C23701j.m81651a(str);
        }
        if (i < 34) {
            return str;
        }
        try {
            new File(str).setReadOnly();
            return str;
        } catch (Throwable unused) {
            return str;
        }
    }

    private C23696i(String str, String str2, String str3, ClassLoader classLoader) {
        super(m81594a(str, str2), str2, str3, classLoader);
        m81595a(str, str2, false);
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        Class<?> clsFindLoadedClass = findLoadedClass(str);
        if (clsFindLoadedClass != null) {
            return clsFindLoadedClass;
        }
        try {
            try {
                return Object.class.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException e) {
                try {
                    return getParent().loadClass(str);
                } catch (ClassNotFoundException unused) {
                    throw e;
                }
            }
        } catch (ClassNotFoundException unused2) {
            return findClass(str);
        }
    }
}
