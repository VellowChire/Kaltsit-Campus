package com.alibaba.analytics.core.logbuilder;

import com.alibaba.analytics.utils.Logger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class FieldCheck {
    public static Pattern mPattern = Pattern.compile("(\\|\\||[\t\r\n]|\u0001|\u0000)+");

    public static String _getStringNoBlankAndDLine(String str) {
        return (str == null || "".equals(str)) ? str : mPattern.matcher(str).replaceAll("");
    }

    public static String _checkField(String str) {
        return _getStringNoBlankAndDLine(str);
    }

    public static Map<String, String> checkMapFields(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        Iterator<String> it = map.keySet().iterator();
        if (it != null) {
            while (it.hasNext()) {
                try {
                    String next = it.next();
                    if (next != null) {
                        map2.put(next, _checkField(map.get(next)));
                    }
                } catch (Throwable th) {
                    Logger.m1867e("[_checkMapFields]", th, new Object[0]);
                }
            }
        }
        return map2;
    }
}
