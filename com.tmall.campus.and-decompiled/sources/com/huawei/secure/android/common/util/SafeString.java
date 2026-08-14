package com.huawei.secure.android.common.util;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class SafeString {
    private static final String TAG = "SafeString";

    /* JADX INFO: renamed from: i */
    private static final String f53939i = "";

    public static String substring(String str, int i) {
        if (str != null && str.length() >= i && i >= 0) {
            try {
                return str.substring(i);
            } catch (Exception e) {
                Log.e(TAG, "substring exception: " + e.getMessage());
            }
        }
        return "";
    }

    public static String substring(String str, int i, int i2) {
        if (str != null && i >= 0 && i2 <= str.length() && i2 >= i) {
            try {
                return str.substring(i, i2);
            } catch (Exception e) {
                Log.e(TAG, "substring: " + e.getMessage());
            }
        }
        return "";
    }

    public static String replace(String str, CharSequence charSequence, CharSequence charSequence2) {
        if (str != null && charSequence != null && charSequence2 != null) {
            try {
                return str.replace(charSequence, charSequence2);
            } catch (Exception e) {
                Log.e(TAG, "replace: " + e.getMessage());
            }
        }
        return str;
    }
}
