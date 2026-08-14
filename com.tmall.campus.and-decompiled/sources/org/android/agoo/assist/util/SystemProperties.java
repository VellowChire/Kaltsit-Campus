package org.android.agoo.assist.util;

import android.util.Log;

/* JADX INFO: loaded from: classes8.dex */
public class SystemProperties {
    public static String get(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls.newInstance(), str);
        } catch (Exception e) {
            Log.e("SystemProperties", "get() ERROR!!! Exception!", e);
            return "";
        }
    }
}
