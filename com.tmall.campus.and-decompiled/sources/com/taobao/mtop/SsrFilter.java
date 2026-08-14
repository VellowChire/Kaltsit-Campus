package com.taobao.mtop;

import android.text.TextUtils;
import android.util.Log;
import com.taobao.accs.common.Constants;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class SsrFilter {
    public static boolean validate(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String config = SsrOrange.getConfigInstance().getConfig(Constants.KEY_MODE, "1");
            String config2 = SsrOrange.getConfigInstance().getConfig("list", "");
            if (TextUtils.isEmpty(config2) || config2.split(SymbolExpUtil.SYMBOL_COMMA).length == 0) {
                if (TextUtils.equals(config, "2")) {
                    return str.contains("x-ssr=true");
                }
                if (TextUtils.equals(config, "1")) {
                    return false;
                }
            } else {
                if (str.startsWith("//")) {
                    i = 2;
                } else {
                    int iIndexOf = str.indexOf("://");
                    i = iIndexOf < 0 ? 0 : iIndexOf + 3;
                }
                if (i >= str.length()) {
                    return false;
                }
                String strSubstring = str.substring(i);
                String[] strArrSplit = config2.split(SymbolExpUtil.SYMBOL_COMMA);
                if (TextUtils.equals(config, "2")) {
                    for (String str2 : strArrSplit) {
                        if (!TextUtils.isEmpty(str2) && strSubstring.startsWith(str2)) {
                            return false;
                        }
                    }
                } else if (TextUtils.equals(config, "1")) {
                    for (String str3 : strArrSplit) {
                        if (TextUtils.isEmpty(str3) || !strSubstring.startsWith(str3)) {
                        }
                    }
                    return false;
                }
            }
            return str.contains("x-ssr=true");
        } catch (Throwable th) {
            Log.d("SsrFilter", "validate url throwable", th);
            return false;
        }
    }
}
