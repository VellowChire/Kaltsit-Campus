package com.taobao.android.weex_ability.utils;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URLDecoder;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class WXUriUtil {
    public static String getRealNameFromNameOrUrl(String str, boolean z) {
        int i;
        try {
            String strDealUrl = str.startsWith("http") ? dealUrl(str, z) : str;
            if (strDealUrl != null) {
                return strDealUrl;
            }
            if (str.startsWith("https:")) {
                i = 8;
            } else {
                i = str.startsWith("http:") ? 7 : 0;
            }
            return str.substring(i);
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    private static String dealUrl(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8));
            String queryParameter = uri.getQueryParameter("_wx_tpl");
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("weex_original_url");
            }
            if (queryParameter != null) {
                uri = Uri.parse(queryParameter);
            }
            if (!z) {
                return uri.toString();
            }
            return uri.getHost() + uri.getPath();
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }
}
