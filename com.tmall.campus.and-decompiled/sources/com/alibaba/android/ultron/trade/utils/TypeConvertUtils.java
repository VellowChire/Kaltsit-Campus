package com.alibaba.android.ultron.trade.utils;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class TypeConvertUtils {
    public static int string2int(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }
}
