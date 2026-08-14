package org.apache.commons.p1597io;

import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes8.dex */
public class Java7Support {
    public static final boolean IS_JAVA7;
    public static Method createSymlink;
    public static Method delete;
    public static Object emptyFileAttributes;
    public static Object emptyLinkOpts;
    public static Method exists;
    public static Method isSymbolicLink;
    public static Method readSymlink;
    public static Method toFile;
    public static Method toPath;

    static {
        boolean z = false;
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            Class<?> clsLoadClass = contextClassLoader.loadClass("java.nio.file.Files");
            Class<?> clsLoadClass2 = contextClassLoader.loadClass("java.nio.file.Path");
            Class<?> clsLoadClass3 = contextClassLoader.loadClass("java.nio.file.attribute.FileAttribute");
            Class<?> clsLoadClass4 = contextClassLoader.loadClass("java.nio.file.LinkOption");
            isSymbolicLink = clsLoadClass.getMethod("isSymbolicLink", clsLoadClass2);
            delete = clsLoadClass.getMethod(AtomString.ATOM_delete, clsLoadClass2);
            readSymlink = clsLoadClass.getMethod("readSymbolicLink", clsLoadClass2);
            Object objNewInstance = Array.newInstance(clsLoadClass3, 0);
            emptyFileAttributes = objNewInstance;
            createSymlink = clsLoadClass.getMethod("createSymbolicLink", clsLoadClass2, clsLoadClass2, objNewInstance.getClass());
            Object objNewInstance2 = Array.newInstance(clsLoadClass4, 0);
            emptyLinkOpts = objNewInstance2;
            exists = clsLoadClass.getMethod("exists", clsLoadClass2, objNewInstance2.getClass());
            toPath = File.class.getMethod("toPath", new Class[0]);
            toFile = clsLoadClass2.getMethod("toFile", new Class[0]);
            z = true;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
        IS_JAVA7 = z;
    }

    public static boolean isSymLink(File file) {
        try {
            return ((Boolean) isSymbolicLink.invoke(null, toPath.invoke(file, new Object[0]))).booleanValue();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static boolean isAtLeastJava7() {
        return IS_JAVA7;
    }
}
