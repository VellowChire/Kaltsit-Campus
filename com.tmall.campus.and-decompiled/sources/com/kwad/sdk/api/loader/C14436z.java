package com.kwad.sdk.api.loader;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.z */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"LongLogTag"})
final class C14436z {
    /* JADX INFO: renamed from: c */
    public static Field m66566c(Object obj, String str) {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized String m66565b(ClassLoader classLoader) {
        String strM66569c;
        try {
            strM66569c = d.m66573g(classLoader);
        } catch (Throwable th) {
            Log.e("ShareLibraryGetter", String.format("installNativeLibraryPath, v25 fail, sdk: %d, error: %s, try to fallback to V23", Integer.valueOf(Build.VERSION.SDK_INT), th.getMessage()));
            strM66569c = b.m66569c(classLoader);
        }
        return strM66569c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static String m66563A(List<File> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).getAbsolutePath());
            if (i < list.size() - 1) {
                sb.append(File.pathSeparator);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.z$e */
    public static final class e {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static String m66575c(ClassLoader classLoader) {
            return String.valueOf(C14436z.m66566c(classLoader, "libPath").get(classLoader));
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.z$a */
    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static String m66567c(ClassLoader classLoader) throws IllegalAccessException {
            Object obj = C14436z.m66566c(classLoader, "pathList").get(classLoader);
            return C14436z.m66563A(Arrays.asList((File[]) C14436z.m66566c(obj, "nativeLibraryDirectories").get(obj)));
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.z$b */
    public static final class b {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static String m66569c(ClassLoader classLoader) throws IllegalAccessException {
            Object obj = C14436z.m66566c(classLoader, "pathList").get(classLoader);
            return C14436z.m66563A((List) C14436z.m66566c(obj, "nativeLibraryDirectories").get(obj));
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.z$c */
    public static final class c {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static String m66571c(ClassLoader classLoader) throws IllegalAccessException {
            Object obj = C14436z.m66566c(classLoader, "pathList").get(classLoader);
            return C14436z.m66563A((List) C14436z.m66566c(obj, "nativeLibraryDirectories").get(obj));
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.z$d */
    public static final class d {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static String m66573g(ClassLoader classLoader) throws IllegalAccessException {
            Object obj = C14436z.m66566c(classLoader, "pathList").get(classLoader);
            return C14436z.m66563A((List) C14436z.m66566c(obj, "nativeLibraryDirectories").get(obj));
        }
    }
}
