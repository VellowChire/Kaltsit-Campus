package com.octopus.p1218ad.internal;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.octopus.ad.internal.x */
/* JADX INFO: compiled from: Validator.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17323x {
    /* JADX INFO: renamed from: a */
    public static String m75625a(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m75624a(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* JADX INFO: renamed from: a */
    public static void m75626a(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75627a(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }
}
