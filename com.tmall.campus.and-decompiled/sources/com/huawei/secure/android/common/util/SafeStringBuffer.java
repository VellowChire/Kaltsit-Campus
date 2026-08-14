package com.huawei.secure.android.common.util;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class SafeStringBuffer {
    private static final String TAG = "SafeStringBuffer";

    /* JADX INFO: renamed from: i */
    private static final String f53940i = "";

    public static String substring(StringBuffer stringBuffer, int i) {
        if (stringBuffer != null && stringBuffer.length() >= i && i >= 0) {
            try {
                return stringBuffer.substring(i);
            } catch (Exception e) {
                Log.e(TAG, "substring exception: " + e.getMessage());
            }
        }
        return "";
    }

    public static String substring(StringBuffer stringBuffer, int i, int i2) {
        if (stringBuffer != null && i >= 0 && i2 <= stringBuffer.length() && i2 >= i) {
            try {
                return stringBuffer.substring(i, i2);
            } catch (Exception e) {
                Log.e(TAG, "substring: " + e.getMessage());
            }
        }
        return "";
    }
}
