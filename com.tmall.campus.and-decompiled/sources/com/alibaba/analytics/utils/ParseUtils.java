package com.alibaba.analytics.utils;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class ParseUtils {
    public static int parseInteger(String str) {
        if (!StringUtils.isNotBlank(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }
}
