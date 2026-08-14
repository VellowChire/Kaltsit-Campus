package com.p1574uc.webview.export.multiprocess;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.p1574uc.webview.export.multiprocess.helper.C23740c;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.uc.webview.export.multiprocess.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
class C23736a extends BaseDexClassLoader {

    /* JADX INFO: renamed from: a */
    private DexFile f74252a;

    /* JADX INFO: renamed from: a */
    public static ClassLoader m81738a(String str, String str2, String str3, ClassLoader classLoader, ParcelFileDescriptor parcelFileDescriptor, String str4, DexFile dexFile, boolean z) throws Throwable {
        ClassLoader classLoaderM81737a = m81737a(str, str3, classLoader, parcelFileDescriptor, z);
        return classLoaderM81737a == null ? new C23736a(str, str2, str3, classLoader, parcelFileDescriptor, str4, dexFile) : classLoaderM81737a;
    }

    /* JADX INFO: renamed from: a */
    private static ClassLoader m81737a(String str, String str2, ClassLoader classLoader, ParcelFileDescriptor parcelFileDescriptor, boolean z) {
        if (parcelFileDescriptor != null || Build.VERSION.SDK_INT < 27 || !z) {
            return null;
        }
        try {
            Constructor<?> constructor = Class.forName("dalvik.system.DelegateLastClassLoader", true, C23736a.class.getClassLoader()).getConstructor(String.class, String.class, ClassLoader.class);
            constructor.setAccessible(true);
            m81739a(str);
            return (ClassLoader) constructor.newInstance(str, str2, classLoader);
        } catch (Throwable th) {
            C23740c.m81749a("UCMPLoader", "failed", th);
            return null;
        }
    }

    private C23736a(String str, String str2, String str3, ClassLoader classLoader, ParcelFileDescriptor parcelFileDescriptor, String str4, DexFile dexFile) throws Exception {
        super(m81739a(parcelFileDescriptor != null ? str4 : str), parcelFileDescriptor == null ? new File(str2) : null, str3, classLoader);
        if (parcelFileDescriptor != null) {
            dexFile = dexFile == null ? new DexFile(str4) : dexFile;
            Object objLoadDexByFd = DexLoader.loadDexByFd(parcelFileDescriptor.detachFd());
            if (objLoadDexByFd != null) {
                Field declaredField = dexFile.getClass().getDeclaredField("mCookie");
                declaredField.setAccessible(true);
                declaredField.set(dexFile, objLoadDexByFd);
                this.f74252a = dexFile;
                return;
            }
            throw new Exception("cannot load DexFile!");
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m81739a(String str) {
        if (Build.VERSION.SDK_INT >= 34 && !TextUtils.isEmpty(str)) {
            try {
                new File(str).setReadOnly();
            } catch (Throwable unused) {
            }
        }
        return str;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public String findLibrary(String str) {
        String strFindLibrary = super.findLibrary(str);
        return (strFindLibrary == null && (getParent() instanceof BaseDexClassLoader)) ? ((BaseDexClassLoader) getParent()).findLibrary(str) : strFindLibrary;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    @SuppressLint({"NewApi"})
    public Class<?> findClass(String str) throws ClassNotFoundException {
        Class<?> clsLoadClass;
        DexFile dexFile = this.f74252a;
        return (dexFile == null || (clsLoadClass = dexFile.loadClass(str, this)) == null) ? super.findClass(str) : clsLoadClass;
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        Class clsFindLoadedClass;
        DexFile dexFile = this.f74252a;
        if (dexFile != null) {
            clsFindLoadedClass = dexFile.loadClass(str, this);
        } else {
            clsFindLoadedClass = findLoadedClass(str);
        }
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
