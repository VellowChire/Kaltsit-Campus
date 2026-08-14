package org.libpag;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import org.extra.tools.AbstractC25671a;

/* JADX INFO: loaded from: classes8.dex */
public class PAGDiskCache {
    static {
        AbstractC25671a.m86683b("pag");
    }

    private static String GetCacheDir() {
        Context contextM86679a = AbstractC25671a.m86679a();
        if (contextM86679a == null) {
            return "";
        }
        File externalCacheDir = ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) ? contextM86679a.getExternalCacheDir() : null;
        if (externalCacheDir == null) {
            externalCacheDir = contextM86679a.getCacheDir();
        }
        return externalCacheDir == null ? "" : externalCacheDir.getPath();
    }

    public static native long MaxDiskSize();

    public static native byte[] ReadFile(String str);

    public static native void RemoveAll();

    public static native void SetMaxDiskSize(long j);

    public static native boolean WriteFile(String str, byte[] bArr);
}
