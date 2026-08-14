package com.alibaba.sdk.android.oss.common.utils;

import com.taobao.android.weex_framework.util.AtomString;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes2.dex */
public class HttpUtil {
    public static String urlEncode(String str, String str2) {
        if (str == null) {
            return "";
        }
        try {
            return URLEncoder.encode(str, str2).replace("+", "%20").replace(AtomString.ATOM__star_, "%2A").replace("%7E", "~").replace("%2F", "/");
        } catch (Exception e) {
            throw new IllegalArgumentException("failed to encode url!", e);
        }
    }
}
