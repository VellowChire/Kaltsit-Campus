package com.kuaishou.weapon.p887p0;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.dm */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"LongLogTag"})
public class C12990dm {
    /* JADX INFO: renamed from: a */
    public static synchronized void m58548a(ClassLoader classLoader, File file) {
        if (file != null) {
            if (file.exists()) {
                try {
                    d.m58556b(classLoader, file);
                } catch (Throwable unused) {
                    b.m58552b(classLoader, file);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.dm$e */
    public static final class e {
        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m58558b(ClassLoader classLoader, File file) throws IllegalAccessException, NoSuchFieldException {
            String str;
            String path = file.getPath();
            Field fieldM58569a = C12992do.m58569a(classLoader, "libPath");
            String strValueOf = String.valueOf(fieldM58569a.get(classLoader));
            if (TextUtils.isEmpty(strValueOf)) {
                str = path;
            } else {
                str = strValueOf + SymbolExpUtil.SYMBOL_COLON + path;
            }
            fieldM58569a.set(classLoader, str);
            Field fieldM58569a2 = C12992do.m58569a(classLoader, "libraryPathElements");
            List list = (List) fieldM58569a2.get(classLoader);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (path.equals((String) it.next())) {
                    return;
                }
            }
            list.add(path);
            fieldM58569a2.set(classLoader, list);
        }
    }

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.dm$a */
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m58550b(ClassLoader classLoader, File file) throws IllegalAccessException, NoSuchFieldException {
            Object obj = C12992do.m58569a(classLoader, "pathList").get(classLoader);
            Field fieldM58569a = C12992do.m58569a(obj, "nativeLibraryDirectories");
            File[] fileArr = (File[]) fieldM58569a.get(obj);
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArr) {
                if (!file.equals(file2)) {
                    arrayList.add(file2);
                }
            }
            arrayList.add(file);
            fieldM58569a.set(obj, arrayList.toArray(new File[0]));
        }
    }

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.dm$b */
    public static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m58552b(ClassLoader classLoader, File file) throws IllegalAccessException, NoSuchFieldException {
            Object obj = C12992do.m58569a(classLoader, "pathList").get(classLoader);
            Field fieldM58569a = C12992do.m58569a(obj, "nativeLibraryDirectories");
            Collection arrayList = (List) fieldM58569a.get(obj);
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
            fieldM58569a.set(obj, arrayList2);
            if (fieldM58569a.get(obj) != arrayList2) {
                C12992do.m58571b(obj, "nativeLibraryDirectories").set(obj, arrayList2);
            }
            List arrayList3 = (List) C12992do.m58569a(obj, "systemNativeLibraryDirectories").get(obj);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList(2);
            }
            ArrayList arrayList4 = new ArrayList(arrayList2.size() + arrayList3.size() + 1);
            arrayList4.addAll(arrayList2);
            arrayList4.addAll(arrayList3);
            Object obj2 = (Object[]) C12992do.m58570a(obj, "makePathElements", List.class, File.class, List.class).invoke(obj, arrayList4, null, new ArrayList());
            Field fieldM58569a2 = C12992do.m58569a(obj, "nativeLibraryPathElements");
            fieldM58569a2.set(obj, obj2);
            if (fieldM58569a2.get(obj) != obj2) {
                C12992do.m58571b(obj, "nativeLibraryPathElements").set(obj, obj2);
            }
        }
    }

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.dm$c */
    public static final class c {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m58554b(ClassLoader classLoader, File file) throws IllegalAccessException {
            Object obj = C12992do.m58569a(classLoader, "pathList").get(classLoader);
            List arrayList = (List) C12992do.m58569a(obj, "nativeLibraryDirectories").get(obj);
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
            List arrayList2 = (List) C12992do.m58569a(obj, "systemNativeLibraryDirectories").get(obj);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList(2);
            }
            ArrayList arrayList3 = new ArrayList(arrayList.size() + arrayList2.size() + 1);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            C12992do.m58569a(obj, "nativeLibraryPathElements").set(obj, (Object[]) C12992do.m58570a(obj, "makePathElements", List.class, File.class, List.class).invoke(obj, arrayList3, null, new ArrayList()));
        }
    }

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.dm$d */
    public static final class d {
        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m58556b(ClassLoader classLoader, File file) throws IllegalAccessException {
            Object obj = C12992do.m58569a(classLoader, "pathList").get(classLoader);
            List arrayList = (List) C12992do.m58569a(obj, "nativeLibraryDirectories").get(obj);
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
            List arrayList2 = (List) C12992do.m58569a(obj, "systemNativeLibraryDirectories").get(obj);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList(2);
            }
            ArrayList arrayList3 = new ArrayList(arrayList.size() + arrayList2.size() + 1);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            C12992do.m58569a(obj, "nativeLibraryPathElements").set(obj, (Object[]) C12992do.m58570a(obj, "makePathElements", List.class).invoke(obj, arrayList3));
        }
    }
}
