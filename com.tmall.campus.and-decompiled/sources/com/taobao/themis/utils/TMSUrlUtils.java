package com.taobao.themis.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.LruCache;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class TMSUrlUtils {
    public static final LruCache<String, Uri> sCachedUriMap = new LruCache<>(20);
    public static final LruCache<String, String> sCachedPurifyUrlMap = new LruCache<>(20);

    public static String getUrlParamByKey(String str, String str2) {
        return getUrlParamByKey(str, str2, false);
    }

    public static String getUrlParamByKey(String str, String str2, boolean z) {
        Map<String, String> urlParams = getUrlParams(str, z);
        if (urlParams == null) {
            return null;
        }
        return urlParams.get(str2);
    }

    public static Map<String, String> getUrlParams(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return getUrlParams(str, false);
    }

    public static Map<String, String> getUrlParams(String str, boolean z) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            return map;
        }
        if (z) {
            try {
                str = URLDecoder.decode(str, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
        }
        try {
            String[] strArrSplit = str.split("\\?");
            if (strArrSplit.length < 2) {
                return map;
            }
            String str2 = strArrSplit[1];
            String[] strArrSplit2 = str2.split("#");
            if (strArrSplit2.length > 1) {
                str2 = strArrSplit2[0];
            }
            for (String str3 : str2.split("&")) {
                String[] strArrSplit3 = str3.split("=");
                if (strArrSplit3.length == 2) {
                    map.put(strArrSplit3[0], strArrSplit3[1]);
                } else if (strArrSplit3.length >= 2) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 1; i < strArrSplit3.length; i++) {
                        sb.append(strArrSplit3[i]);
                        if (i != strArrSplit3.length - 1) {
                            sb.append("=");
                        }
                    }
                    map.put(strArrSplit3[0], sb.toString());
                }
            }
        } catch (Exception e) {
            Log.e("URLUtils", "parse URL param error " + e.getMessage());
        }
        return map;
    }

    public static Uri parseUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LruCache<String, Uri> lruCache = sCachedUriMap;
        Uri uri = lruCache.get(str);
        if (uri != null) {
            return uri;
        }
        try {
            uri = Uri.parse(str);
            lruCache.put(str, uri);
            return uri;
        } catch (Exception e) {
            Log.e("URLUtils", "parse url exception.", e);
            return uri;
        }
    }

    public static boolean compareUrl(String str, String str2) {
        Uri url = parseUrl(str);
        Uri url2 = parseUrl(str2);
        if (!TextUtils.equals(url.getHost(), url2.getHost()) || !TextUtils.equals(url.getPath(), url2.getPath()) || !TextUtils.equals(url.getFragment(), url2.getFragment())) {
            return false;
        }
        Map<String, String> urlParams = getUrlParams(str);
        Map<String, String> urlParams2 = getUrlParams(str2);
        if (urlParams.size() != urlParams2.size()) {
            return false;
        }
        for (String str3 : urlParams.keySet()) {
            if (!urlParams2.containsKey(str3) || !urlParams.get(str3).equals(urlParams2.get(str3))) {
                return false;
            }
        }
        return true;
    }
}
