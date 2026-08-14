package com.taobao.update.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.taobao.update.datasource.UpdateDataSource;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes7.dex */
public class CpuArchUtils {
    public static int currentRuntimeValue = -1;

    public static int getCurrentCpuArchValue() {
        String str = Build.SUPPORTED_ABIS[0];
        if (str.toLowerCase().startsWith("arm64") || str.toLowerCase().startsWith("x86_64") || str.toLowerCase().startsWith("mips64")) {
            return 8;
        }
        return (str.toLowerCase().startsWith("armeabi") || str.toLowerCase().startsWith("armeabi-v7a") || str.toLowerCase().startsWith("x86")) ? 7 : -1;
    }

    @NonNull
    public static int getCpuArch() {
        if (getCurrentRuntimeCpuArchValue(UpdateDataSource.sContext) == 8) {
            return 8;
        }
        return getCurrentCpuArchValue();
    }

    public static int getCurrentRuntimeCpuArchValue(Context context) throws Throwable {
        int i = currentRuntimeValue;
        if (i != -1) {
            return i;
        }
        int cpuArchValueFromNativeLibraryDir = getCpuArchValueFromNativeLibraryDir(context.getApplicationInfo().nativeLibraryDir);
        if (cpuArchValueFromNativeLibraryDir == -1) {
            cpuArchValueFromNativeLibraryDir = getCpuArchValueFromApk(context);
        }
        currentRuntimeValue = cpuArchValueFromNativeLibraryDir;
        Log.d("CpuArch", "getCpuArchValue " + cpuArchValueFromNativeLibraryDir);
        return cpuArchValueFromNativeLibraryDir;
    }

    public static int getCpuArchValueFromNativeLibraryDir(String str) {
        if (str == null) {
            return -1;
        }
        File file = new File(str);
        if (file.isDirectory()) {
            return file.getName().toLowerCase().startsWith("arm64") ? 8 : 7;
        }
        return -1;
    }

    public static Set<String> getSupportedAbis(ApplicationInfo applicationInfo) throws Throwable {
        ZipFile zipFile;
        HashSet hashSet = new HashSet();
        hashSet.add(applicationInfo.sourceDir);
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null) {
            hashSet.addAll(Arrays.asList(strArr));
        }
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ZipFile zipFile2 = null;
            try {
                try {
                    zipFile = new ZipFile((String) it.next());
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                e = e;
            }
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    File parentFile = new File(enumerationEntries.nextElement().getName()).getParentFile();
                    if (parentFile != null && parentFile.getPath().startsWith("lib/")) {
                        hashSet2.add(parentFile.getName());
                    }
                }
                try {
                    zipFile.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (IOException e3) {
                e = e3;
                zipFile2 = zipFile;
                e.printStackTrace();
                if (zipFile2 != null) {
                    zipFile2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                zipFile2 = zipFile;
                if (zipFile2 != null) {
                    try {
                        zipFile2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        }
        return hashSet2;
    }

    public static int getCpuArchValueFromApk(Context context) throws Throwable {
        Set<String> supportedAbis = getSupportedAbis(context.getApplicationInfo());
        if (Build.SUPPORTED_64_BIT_ABIS.length == 0) {
            return 7;
        }
        if (supportedAbis == null || supportedAbis.isEmpty()) {
            return 8;
        }
        for (String str : supportedAbis) {
            if ("arm64-v8a".endsWith(str) || "x86_64".equals(str) || "mips64".equals(str)) {
                return 8;
            }
        }
        return 7;
    }
}
