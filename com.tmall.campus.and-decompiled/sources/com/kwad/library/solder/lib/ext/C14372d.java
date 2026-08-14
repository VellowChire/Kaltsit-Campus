package com.kwad.library.solder.lib.ext;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import com.kwad.library.solder.lib.C14350a;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.ext.d */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"LongLogTag"})
public final class C14372d {
    /* JADX INFO: renamed from: c */
    public static synchronized void m66249c(ClassLoader classLoader, File file) {
        if (file != null) {
            if (file.exists()) {
                try {
                    d.m66256d(classLoader, file);
                    return;
                } catch (Throwable th) {
                    C14350a.m66137e("Sodler.ShareLibraryLoader", String.format("installNativeLibraryPath, v25 fail, sdk: %d, error: %s, try to fallback to V23", Integer.valueOf(Build.VERSION.SDK_INT), th.getMessage()));
                    b.m66252d(classLoader, file);
                    return;
                }
            }
        }
        C14350a.m66137e("Sodler.ShareLibraryLoader", String.format("installNativeLibraryPath, folder %s is illegal", file));
    }

    /* JADX INFO: renamed from: com.kwad.library.solder.lib.ext.d$e */
    public static final class e {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static void m66258d(ClassLoader classLoader, File file) throws IllegalAccessException, NoSuchFieldException {
            String str;
            String path = file.getPath();
            Field fieldM66261c = C14373e.m66261c(classLoader, "libPath");
            String strValueOf = String.valueOf(fieldM66261c.get(classLoader));
            if (TextUtils.isEmpty(strValueOf)) {
                str = path;
            } else {
                str = strValueOf + SymbolExpUtil.SYMBOL_COLON + path;
            }
            fieldM66261c.set(classLoader, str);
            Field fieldM66261c2 = C14373e.m66261c(classLoader, "libraryPathElements");
            List list = (List) fieldM66261c2.get(classLoader);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (path.equals((String) it.next())) {
                    return;
                }
            }
            list.add(path);
            fieldM66261c2.set(classLoader, list);
        }
    }

    /* JADX INFO: renamed from: com.kwad.library.solder.lib.ext.d$a */
    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static void m66250d(ClassLoader classLoader, File file) throws IllegalAccessException, NoSuchFieldException {
            Object obj = C14373e.m66261c(classLoader, "pathList").get(classLoader);
            Field fieldM66261c = C14373e.m66261c(obj, "nativeLibraryDirectories");
            File[] fileArr = (File[]) fieldM66261c.get(obj);
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArr) {
                if (!file.equals(file2)) {
                    arrayList.add(file2);
                }
            }
            arrayList.add(file);
            fieldM66261c.set(obj, arrayList.toArray(new File[0]));
        }
    }

    /* JADX INFO: renamed from: com.kwad.library.solder.lib.ext.d$b */
    public static final class b {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static void m66252d(ClassLoader classLoader, File file) throws IllegalAccessException, NoSuchFieldException {
            Object obj = C14373e.m66261c(classLoader, "pathList").get(classLoader);
            Field fieldM66261c = C14373e.m66261c(obj, "nativeLibraryDirectories");
            Collection arrayList = (List) fieldM66261c.get(obj);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (file.equals((File) it.next())) {
                    return;
                }
            }
            arrayList2.add(file);
            fieldM66261c.set(obj, arrayList2);
            if (fieldM66261c.get(obj) != arrayList2) {
                C14373e.m66262d(obj, "nativeLibraryDirectories").set(obj, arrayList2);
            }
            List arrayList3 = (List) C14373e.m66261c(obj, "systemNativeLibraryDirectories").get(obj);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList(2);
            }
            ArrayList arrayList4 = new ArrayList(arrayList2.size() + arrayList3.size() + 1);
            arrayList4.addAll(arrayList2);
            arrayList4.addAll(arrayList3);
            Object obj2 = (Object[]) C14373e.m66260b(obj, "makePathElements", List.class, File.class, List.class).invoke(obj, arrayList4, null, new ArrayList());
            Field fieldM66261c2 = C14373e.m66261c(obj, "nativeLibraryPathElements");
            fieldM66261c2.set(obj, obj2);
            if (fieldM66261c2.get(obj) != obj2) {
                C14373e.m66262d(obj, "nativeLibraryPathElements").set(obj, obj2);
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.library.solder.lib.ext.d$c */
    public static final class c {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static void m66254d(ClassLoader classLoader, File file) throws IllegalAccessException {
            Object obj = C14373e.m66261c(classLoader, "pathList").get(classLoader);
            List arrayList = (List) C14373e.m66261c(obj, "nativeLibraryDirectories").get(obj);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (file.equals((File) it.next())) {
                    return;
                }
            }
            arrayList.add(file);
            List arrayList2 = (List) C14373e.m66261c(obj, "systemNativeLibraryDirectories").get(obj);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList(2);
            }
            ArrayList arrayList3 = new ArrayList(arrayList.size() + arrayList2.size() + 1);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            C14373e.m66261c(obj, "nativeLibraryPathElements").set(obj, (Object[]) C14373e.m66260b(obj, "makePathElements", List.class, File.class, List.class).invoke(obj, arrayList3, null, new ArrayList()));
        }
    }

    /* JADX INFO: renamed from: com.kwad.library.solder.lib.ext.d$d */
    public static final class d {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static void m66256d(ClassLoader classLoader, File file) throws IllegalAccessException {
            Object obj = C14373e.m66261c(classLoader, "pathList").get(classLoader);
            List arrayList = (List) C14373e.m66261c(obj, "nativeLibraryDirectories").get(obj);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (file.equals((File) it.next())) {
                    return;
                }
            }
            arrayList.add(file);
            List arrayList2 = (List) C14373e.m66261c(obj, "systemNativeLibraryDirectories").get(obj);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList(2);
            }
            ArrayList arrayList3 = new ArrayList(arrayList.size() + arrayList2.size() + 1);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            C14373e.m66261c(obj, "nativeLibraryPathElements").set(obj, (Object[]) C14373e.m66260b(obj, "makePathElements", List.class).invoke(obj, arrayList3));
        }
    }
}
