package com.alipay.sdk.p048m.p052b0;

import android.os.Environment;
import java.io.File;

/* JADX INFO: renamed from: com.alipay.sdk.m.b0.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3653c {
    /* JADX INFO: renamed from: a */
    public static String m2467a(String str) {
        try {
            if (!m2468a()) {
                return null;
            }
            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath(), str);
            if (!file.exists()) {
                return null;
            }
            file.delete();
            return "";
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2468a() {
        String externalStorageState = Environment.getExternalStorageState();
        if (externalStorageState == null || externalStorageState.length() <= 0) {
            return false;
        }
        return (externalStorageState.equals("mounted") || externalStorageState.equals("mounted_ro")) && Environment.getExternalStorageDirectory() != null;
    }
}
