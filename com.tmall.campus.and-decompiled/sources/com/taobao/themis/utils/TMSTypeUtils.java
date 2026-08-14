package com.taobao.themis.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public class TMSTypeUtils {
    public static long parseLong(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (Throwable th) {
            Log.e("TypeUtils", "parse long exception.", th);
            return 0L;
        }
    }
}
