package com.p1450ta.utdid2.android.utils;

import com.p1450ta.audid.utils.UtdidLogger;

/* JADX INFO: loaded from: classes6.dex */
public class SystemProperties {
    public static String get(String str) {
        return get(str, "");
    }

    public static String get(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            UtdidLogger.m78452se("", e, new Object[0]);
            return str2;
        }
    }
}
