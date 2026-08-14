package com.meizu.cloud.pushsdk.platform;

import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.platform.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16723a {

    /* JADX INFO: renamed from: a */
    public static Map<String, String> f62109a = m73213a();

    /* JADX INFO: renamed from: b */
    public static final List<String> f62110b = new ArrayList(f62109a.keySet());

    /* JADX INFO: renamed from: a */
    public static String m73212a(String str) {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            if (str.length() <= 3) {
                return str;
            }
            String strSubstring2 = str.substring(0, 3);
            if (!f62109a.containsKey(strSubstring2)) {
                return str;
            }
            String str2 = f62109a.get(strSubstring2);
            strSubstring = str.substring(3);
            try {
                char[] cArr = new char[strSubstring.length() / 2];
                int i = 0;
                int i2 = 0;
                while (i < strSubstring.length() / 2) {
                    if (i2 == str2.length()) {
                        i2 = 0;
                    }
                    int i3 = i * 2;
                    cArr[i] = (char) (((char) Integer.valueOf(strSubstring.substring(i3, i3 + 2), 16).intValue()) ^ str2.charAt(i2));
                    i++;
                    i2++;
                }
                return new String(String.valueOf(cArr).getBytes("iso-8859-1"), "UTF-8");
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            strSubstring = str;
        }
        DebugLogger.m72305e("PushIdEncryptUtils", "invalid pushId encryption " + strSubstring);
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m73213a() {
        if (m73214a(f62109a)) {
            synchronized (C16723a.class) {
                try {
                    if (m73214a(f62109a)) {
                        TreeMap treeMap = new TreeMap();
                        f62109a = treeMap;
                        treeMap.put("UCI", "v9tC0Myz1MGwXRFy");
                        f62109a.put("G3G", "XAsFqhhaf4gKpmAi");
                        f62109a.put("V5R", "cOqH18NXwBtZVkvz");
                        f62109a.put("0XC", "IgSEKZ3Ea6Pm4woS");
                        f62109a.put("Z9K", "pH6J9DMPNgqQp8m8");
                        f62109a.put("EIM", "K11Rs9HAKRXeNwq8");
                        f62109a.put("SO7", "T8LquL1DvwVcogiU");
                        f62109a.put("DDI", "d02F6ttOtV05MYCQ");
                        f62109a.put("ULY", "ToZZIhAywnUfHShN");
                        f62109a.put("0EV", "r5D5RRwQhfV0AYLb");
                        f62109a.put("N6A", "QAtSBFcXnQoUgHO2");
                        f62109a.put("S5Q", "sDWLrZINnum227am");
                        f62109a.put("RA5", "4Uq3Ruxo1FTBdHQE");
                        f62109a.put("J04", "N5hViUTdLCpN59H0");
                        f62109a.put("B68", "EY3sH1KKtalg5ZaT");
                        f62109a.put("9IW", "q1u0MiuFyim4pCYY");
                        f62109a.put("UU3", "syLnkkd8AqNykVV7");
                        f62109a.put("Z49", "V00FiWu124yE91sH");
                        f62109a.put("BNA", "rPP7AK1VWpKEry3p");
                        f62109a.put("WXG", "om8w5ahkJJgpAH9v");
                    }
                } finally {
                }
            }
        }
        return f62109a;
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> boolean m73214a(Map<K, V> map) {
        return map == null || map.isEmpty();
    }
}
