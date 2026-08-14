package com.byazt.p341eb;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.p613qr.C9653t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.eb.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 462, 63})
public class C7612a {
    /* JADX INFO: renamed from: vf */
    public static boolean m32973vf() {
        return C9653t.getContext() != null;
    }

    /* JADX INFO: renamed from: a */
    private static ContentResolver m32955a() {
        try {
            if (m32973vf()) {
                return C9653t.getContext().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Context getContext() {
        return C9653t.getContext();
    }

    /* JADX INFO: renamed from: t */
    private static String m32960t() {
        return C7614i.f32450a + "/t_sp/";
    }

    /* JADX INFO: renamed from: t */
    private static String m32961t(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return "?sp_file_name=".concat(String.valueOf(str));
    }

    /* JADX INFO: renamed from: t */
    private static String m32962t(String str, String str2, String str3) {
        return m32960t() + str + "/" + str2 + m32961t(str3);
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m32967vf(String str, String str2, Boolean bool) {
        if (m32973vf()) {
            try {
                ContentResolver contentResolverM32955a = m32955a();
                if (contentResolverM32955a != null) {
                    Uri uri = Uri.parse(m32962t("boolean", str2, str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", bool);
                    contentResolverM32955a.update(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m32971vf(String str, String str2, String str3) {
        if (m32973vf()) {
            try {
                ContentResolver contentResolverM32955a = m32955a();
                if (contentResolverM32955a != null) {
                    Uri uri = Uri.parse(m32962t("string", str2, str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", str3);
                    contentResolverM32955a.update(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m32969vf(String str, String str2, Integer num) {
        if (m32973vf()) {
            try {
                ContentResolver contentResolverM32955a = m32955a();
                if (contentResolverM32955a != null) {
                    Uri uri = Uri.parse(m32962t(IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL, str2, str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", num);
                    contentResolverM32955a.update(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m32970vf(String str, String str2, Long l) {
        if (m32973vf()) {
            try {
                ContentResolver contentResolverM32955a = m32955a();
                if (contentResolverM32955a != null) {
                    Uri uri = Uri.parse(m32962t("long", str2, str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", l);
                    contentResolverM32955a.update(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m32968vf(String str, String str2, Float f) {
        if (m32973vf()) {
            try {
                ContentResolver contentResolverM32955a = m32955a();
                if (contentResolverM32955a != null) {
                    Uri uri = Uri.parse(m32962t(TypedValues.Custom.S_FLOAT, str2, str));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", f);
                    contentResolverM32955a.update(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m32972vf(String str, String str2, Set<String> set) {
        if (m32973vf()) {
            try {
                ContentResolver contentResolverM32955a = m32955a();
                if (contentResolverM32955a != null) {
                    Uri uri = Uri.parse(m32962t("string_set", str2, str));
                    ContentValues contentValues = new ContentValues();
                    HashSet hashSet = new HashSet();
                    Iterator<String> it = set.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next().replace(SymbolExpUtil.SYMBOL_COMMA, "__COMMA__"));
                    }
                    contentValues.put("value", hashSet.toString());
                    contentResolverM32955a.update(uri, contentValues, null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m32956a(String str, String str2, String str3) {
        String type;
        if (!m32973vf()) {
            return str3;
        }
        try {
            ContentResolver contentResolverM32955a = m32955a();
            if (contentResolverM32955a != null && (type = contentResolverM32955a.getType(Uri.parse(m32962t("string", str2, str)))) != null && !type.equals("null")) {
                if (!TextUtils.isEmpty(type)) {
                    return type;
                }
            }
        } catch (Throwable unused) {
        }
        return str3;
    }

    /* JADX INFO: renamed from: vf */
    public static int m32964vf(String str, String str2, int i) {
        String type;
        if (!m32973vf()) {
            return i;
        }
        try {
            ContentResolver contentResolverM32955a = m32955a();
            if (contentResolverM32955a != null && (type = contentResolverM32955a.getType(Uri.parse(m32962t(IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL, str2, str)))) != null && !type.equals("null") && !TextUtils.isEmpty(type)) {
                return Integer.parseInt(type);
            }
        } catch (Throwable unused) {
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    public static float m32963vf(String str, String str2, float f) {
        String type;
        if (!m32973vf()) {
            return f;
        }
        try {
            ContentResolver contentResolverM32955a = m32955a();
            if (contentResolverM32955a != null && (type = contentResolverM32955a.getType(Uri.parse(m32962t(TypedValues.Custom.S_FLOAT, str2, str)))) != null && !type.equals("null") && !TextUtils.isEmpty(type)) {
                return Float.parseFloat(type);
            }
        } catch (Throwable unused) {
        }
        return f;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m32975vf(String str, String str2, boolean z) {
        String type;
        if (!m32973vf()) {
            return z;
        }
        try {
            ContentResolver contentResolverM32955a = m32955a();
            if (contentResolverM32955a != null && (type = contentResolverM32955a.getType(Uri.parse(m32962t("boolean", str2, str)))) != null && !type.equals("null") && !TextUtils.isEmpty(type)) {
                return Boolean.parseBoolean(type);
            }
        } catch (Throwable unused) {
        }
        return z;
    }

    /* JADX INFO: renamed from: vf */
    public static long m32965vf(String str, String str2, long j) {
        String type;
        if (!m32973vf()) {
            return j;
        }
        try {
            ContentResolver contentResolverM32955a = m32955a();
            if (contentResolverM32955a != null && (type = contentResolverM32955a.getType(Uri.parse(m32962t("long", str2, str)))) != null && !type.equals("null") && !TextUtils.isEmpty(type)) {
                return Long.parseLong(type);
            }
        } catch (Throwable unused) {
        }
        return j;
    }

    @TargetApi(11)
    /* JADX INFO: renamed from: a */
    public static Set<String> m32958a(String str, String str2, Set<String> set) {
        String type;
        if (!m32973vf()) {
            return set;
        }
        try {
            ContentResolver contentResolverM32955a = m32955a();
            if (contentResolverM32955a == null || (type = contentResolverM32955a.getType(Uri.parse(m32962t("string_set", str2, str)))) == null || type.equals("null") || TextUtils.isEmpty(type) || !type.matches("\\[.*\\]")) {
                return set;
            }
            String strSubstring = type.substring(1, type.length() - 1);
            String[] strArrSplit = strSubstring.split(", ");
            HashSet hashSet = new HashSet();
            if (!TextUtils.isEmpty(strSubstring)) {
                for (String str3 : strArrSplit) {
                    hashSet.add(str3.replace("__COMMA__", ", "));
                }
            }
            return hashSet;
        } catch (Throwable unused) {
        }
        return set;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m32974vf(String str, String str2) {
        String type;
        if (!m32973vf()) {
            return false;
        }
        try {
            ContentResolver contentResolverM32955a = m32955a();
            if (contentResolverM32955a != null && (type = contentResolverM32955a.getType(Uri.parse(m32962t(AtomString.ATOM_EXT_contain, str2, str)))) != null && !type.equals("null") && !TextUtils.isEmpty(type)) {
                return Boolean.parseBoolean(type);
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m32959a(String str, String str2) {
        if (m32973vf()) {
            try {
                ContentResolver contentResolverM32955a = m32955a();
                if (contentResolverM32955a != null) {
                    contentResolverM32955a.delete(Uri.parse(m32962t("long", str2, str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m32966vf(String str) {
        if (m32973vf()) {
            try {
                ContentResolver contentResolverM32955a = m32955a();
                if (contentResolverM32955a != null) {
                    contentResolverM32955a.delete(Uri.parse(m32960t() + "clean" + m32961t(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, ?> m32957a(String str) {
        Cursor cursorQuery;
        Object string;
        if (!m32973vf()) {
            return null;
        }
        try {
            ContentResolver contentResolverM32955a = m32955a();
            if (contentResolverM32955a != null) {
                cursorQuery = contentResolverM32955a.query(Uri.parse(m32960t() + "get_all" + m32961t(str)), null, null, null, null);
                try {
                    HashMap map = new HashMap();
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        int columnIndex = cursorQuery.getColumnIndex("cursor_name");
                        int columnIndex2 = cursorQuery.getColumnIndex("cursor_type");
                        int columnIndex3 = cursorQuery.getColumnIndex("cursor_value");
                        do {
                            String string2 = cursorQuery.getString(columnIndex);
                            String string3 = cursorQuery.getString(columnIndex2);
                            if (string3.equalsIgnoreCase("string")) {
                                String string4 = cursorQuery.getString(columnIndex3);
                                boolean zContains = string4.contains("__COMMA__");
                                string = string4;
                                if (zContains) {
                                    boolean zMatches = string4.matches("\\[.*\\]");
                                    string = string4;
                                    if (zMatches) {
                                        String strSubstring = string4.substring(1, string4.length() - 1);
                                        String[] strArrSplit = strSubstring.split(", ");
                                        HashSet hashSet = new HashSet();
                                        if (!TextUtils.isEmpty(strSubstring)) {
                                            for (String str2 : strArrSplit) {
                                                hashSet.add(str2.replace("__COMMA__", ", "));
                                            }
                                        }
                                        string = hashSet;
                                    }
                                }
                            } else if (string3.equalsIgnoreCase("boolean")) {
                                string = cursorQuery.getString(columnIndex3);
                            } else if (string3.equalsIgnoreCase(IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL)) {
                                string = Integer.valueOf(cursorQuery.getInt(columnIndex3));
                            } else if (string3.equalsIgnoreCase("long")) {
                                string = Long.valueOf(cursorQuery.getLong(columnIndex3));
                            } else if (string3.equalsIgnoreCase(TypedValues.Custom.S_FLOAT)) {
                                string = Float.valueOf(cursorQuery.getFloat(columnIndex3));
                            } else {
                                string = string3.equalsIgnoreCase("string_set") ? cursorQuery.getString(columnIndex3) : null;
                            }
                            map.put(string2, string);
                        } while (cursorQuery.moveToNext());
                    }
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return map;
                } catch (Throwable unused) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return null;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        return null;
    }
}
