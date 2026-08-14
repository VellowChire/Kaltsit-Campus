package com.alibaba.analytics.utils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class MapUtils {
    public static Map<String, String> convertObjectMapToStringMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        if (map == null || map.size() <= 0 || (r1 = map.keySet().iterator()) == null) {
            return null;
        }
        for (String str : map.keySet()) {
            String strConvertObjectToString = StringUtils.convertObjectToString(map.get(str));
            if (str != null) {
                map2.put(str, strConvertObjectToString);
            }
        }
        return map2;
    }

    public static Map<String, String> convertToUrlEncodedMap(Map<String, String> map) {
        if (map == null) {
            return map;
        }
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            if (str instanceof String) {
                String str2 = map.get(str);
                if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
                    try {
                        map2.put(URLEncoder.encode(str, "UTF-8"), URLEncoder.encode(str2, "UTF-8"));
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return map2;
    }

    public static Map<String, String> convertPropertiesToMap(Properties properties) {
        if (properties == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (Object obj : properties.keySet()) {
            if (obj instanceof String) {
                String strConvertObjectToString = StringUtils.convertObjectToString(obj);
                String strConvertObjectToString2 = StringUtils.convertObjectToString(properties.get(obj));
                if (!StringUtils.isEmpty(strConvertObjectToString) && !StringUtils.isEmpty(strConvertObjectToString2)) {
                    map.put(strConvertObjectToString, strConvertObjectToString2);
                }
            }
        }
        return map;
    }
}
