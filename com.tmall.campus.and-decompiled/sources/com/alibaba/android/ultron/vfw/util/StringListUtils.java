package com.alibaba.android.ultron.vfw.util;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class StringListUtils {
    public static String toString(List<String> list, String str) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : list) {
            if (str2 != null) {
                sb.append(str2);
                sb.append(str);
            }
        }
        if (sb.length() > 0 && sb.lastIndexOf(str) > 0) {
            sb.deleteCharAt(sb.lastIndexOf(str));
        }
        return sb.toString();
    }
}
