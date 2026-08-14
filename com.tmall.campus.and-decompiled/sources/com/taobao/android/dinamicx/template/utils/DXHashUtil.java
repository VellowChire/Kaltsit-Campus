package com.taobao.android.dinamicx.template.utils;

import android.R;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public class DXHashUtil {
    public static long hash(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        int length = str.length();
        long jCharAt = length;
        if (length > 96) {
            return hashValue(str);
        }
        int i = length & (-4);
        int i2 = 0;
        while (i2 < i) {
            jCharAt = (jCharAt * 67503105) + ((long) (str.charAt(i2) * R.style.AlertDialogWithEmergencyButton)) + ((long) (str.charAt(i2 + 1) * 513)) + ((long) (str.charAt(i2 + 2) * 257)) + ((long) str.charAt(i2 + 3));
            i2 += 4;
        }
        while (i2 < length) {
            jCharAt = (jCharAt * 257) + ((long) str.charAt(i2));
            i2++;
        }
        return jCharAt + (jCharAt << (length & 31));
    }

    public static long hashValue(String str) {
        int length = str.length();
        int i = 0;
        if (length > 0) {
            int iCharAt = 0;
            while (i < length) {
                iCharAt = (iCharAt * 199) + str.charAt(i);
                i++;
            }
            i = iCharAt;
        }
        return i;
    }
}
