package com.ali.user.mobile.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes.dex */
public class StringUtil {
    public static final String CALLBACK = "https://www.alipay.com/webviewbridge";

    public static boolean checkWebviewBridge(String str) {
        Uri uri = Uri.parse(str);
        StringBuilder sb = new StringBuilder();
        sb.append(uri.getAuthority());
        sb.append(uri.getPath());
        return CALLBACK.contains(sb.toString());
    }

    public static boolean contains(String str, String str2) {
        return (str == null || str2 == null || !str.contains(str2)) ? false : true;
    }

    public static String dataMasking(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains(DinamicConstant.DINAMIC_PREFIX_AT)) {
            int iIndexOf = str.indexOf(DinamicConstant.DINAMIC_PREFIX_AT);
            String strSubstring = str.substring(0, iIndexOf);
            String strSubstring2 = str.substring(iIndexOf, str.length());
            if (strSubstring.length() >= 3) {
                return strSubstring.substring(0, 3) + "***" + strSubstring2;
            }
            return strSubstring + "***" + strSubstring2;
        }
        if (str.matches("1\\d{10}")) {
            return str.substring(0, 3) + "****" + str.substring(7, str.length());
        }
        if (str.length() <= 1) {
            return str;
        }
        return str.substring(0, 1) + "***" + str.substring(str.length() - 1, str.length());
    }
}
