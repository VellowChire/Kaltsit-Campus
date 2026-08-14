package com.yxcorp.kuaishou.addfp.p1588c.p1589a;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.taobao.android.dinamic.DinamicConstant;
import com.yxcorp.kuaishou.addfp.KWEGIDDFP;
import com.yxcorp.kuaishou.addfp.android.p1586a.C24564d;
import com.yxcorp.kuaishou.addfp.android.p1587b.C24566a;
import com.yxcorp.kuaishou.addfp.android.p1587b.C24571f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.yxcorp.kuaishou.addfp.c.a.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C24573a {
    /* JADX INFO: renamed from: a */
    public static String m86414a() {
        String str = Build.MANUFACTURER;
        if (!str.equalsIgnoreCase("XIAOMI")) {
            String str2 = Build.BRAND;
            if (!str2.equalsIgnoreCase("XIAOMI") && !str2.equalsIgnoreCase("REDMI") && !str2.equalsIgnoreCase("MEITU") && TextUtils.isEmpty(m86418a("ro.miui.ui.version.name", "")) && !str.equalsIgnoreCase("BLACKSHARK") && !str2.equalsIgnoreCase("BLACKSHARK")) {
                return (str.equalsIgnoreCase("SAMSUNG") || str2.equalsIgnoreCase("SAMSUNG")) ? "3" : (str.equalsIgnoreCase("VIVO") || str2.equalsIgnoreCase("VIVO") || str2.equalsIgnoreCase("IQOO") || !TextUtils.isEmpty(m86418a("ro.vivo.os.version", ""))) ? "2" : m86419b() ? "1" : (str.equalsIgnoreCase("OPPO") || str2.equalsIgnoreCase("OPPO") || str2.equalsIgnoreCase("REALME") || !TextUtils.isEmpty(m86418a("ro.build.version.opporom", "")) || str.equalsIgnoreCase("ONEPLUS") || str2.equalsIgnoreCase("ONEPLUS")) ? "5" : str2.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR) ? "7" : "0";
            }
        }
        return "4";
    }

    /* JADX INFO: renamed from: a */
    public static String m86415a(int i, String str) {
        String strM86397a;
        Context paramContext = KWEGIDDFP.instance().getParamContext();
        if (paramContext == null) {
            return "";
        }
        String[] strArrSplit = new String(Base64.decode("U3lzdGVtQFNlY3VyZUBHbG9iYWw=", 0)).split(DinamicConstant.DINAMIC_PREFIX_AT);
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        String str4 = strArrSplit[2];
        if (i == 0) {
            strM86397a = C24566a.m86397a(paramContext, str2, str);
            if (TextUtils.isEmpty(strM86397a)) {
                strM86397a = Settings.System.getString(paramContext.getContentResolver(), str);
            }
        } else if (i == 1) {
            strM86397a = C24566a.m86397a(paramContext, str3, str);
            if (TextUtils.isEmpty(strM86397a)) {
                strM86397a = Settings.Secure.getString(paramContext.getContentResolver(), str);
            }
        } else if (i == 2) {
            strM86397a = C24566a.m86397a(paramContext, str4, str);
            if (TextUtils.isEmpty(strM86397a)) {
                strM86397a = Settings.Global.getString(paramContext.getContentResolver(), str);
            }
        } else {
            strM86397a = "";
        }
        return strM86397a == null ? "" : strM86397a;
    }

    /* JADX INFO: renamed from: a */
    public static String m86417a(Context context, String str) {
        try {
            return Settings.System.getString(context.getContentResolver(), str);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m86418a(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception unused) {
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m86419b() {
        return Build.MANUFACTURER.equalsIgnoreCase("HUAWEI") || Build.BRAND.equalsIgnoreCase("HUAWEI") || !TextUtils.isEmpty(m86418a(C3657a.f4932a, ""));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091 A[Catch: all -> 0x0046, TryCatch #1 {all -> 0x0046, blocks: (B:3:0x0002, B:6:0x0019, B:8:0x0023, B:10:0x002f, B:24:0x0074, B:26:0x007a, B:29:0x0081, B:31:0x008b, B:35:0x009b, B:37:0x00a1, B:38:0x00b7, B:46:0x00d9, B:48:0x00df, B:33:0x0091, B:17:0x004c, B:19:0x0056, B:21:0x0062, B:23:0x0070), top: B:57:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c9 A[Catch: all -> 0x00b7, TRY_LEAVE, TryCatch #2 {all -> 0x00b7, blocks: (B:42:0x00c1, B:44:0x00c9), top: B:59:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #1 {all -> 0x0046, blocks: (B:3:0x0002, B:6:0x0019, B:8:0x0023, B:10:0x002f, B:24:0x0074, B:26:0x007a, B:29:0x0081, B:31:0x008b, B:35:0x009b, B:37:0x00a1, B:38:0x00b7, B:46:0x00d9, B:48:0x00df, B:33:0x0091, B:17:0x004c, B:19:0x0056, B:21:0x0062, B:23:0x0070), top: B:57:0x0002 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m86416a(Context context) {
        String str;
        LinkedHashMap linkedHashMapM86392b;
        ListIterator listIterator;
        JSONObject jSONObject;
        Map.Entry entry;
        try {
            String strM86417a = m86417a(context, "k_w_o_d_out_dtt");
            int i = 0;
            String strM86390a = "";
            if (TextUtils.isEmpty(strM86417a)) {
                if (!C24564d.m86386a(context).m86393b()) {
                    if (C24571f.m86412a(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})) {
                        strM86390a = C24564d.m86386a(context).m86390a("Lm91a2R0ZnQ=");
                        if (!TextUtils.isEmpty(strM86390a)) {
                            try {
                                Settings.System.putString(context.getContentResolver(), "k_w_o_d_out_dtt", strM86390a);
                            } catch (Throwable unused) {
                            }
                        }
                    } else {
                        str = "KWE_PN";
                    }
                }
                if (!TextUtils.isEmpty(strM86417a) && TextUtils.isEmpty(strM86390a)) {
                    return "KWE_N";
                }
                linkedHashMapM86392b = C24564d.m86386a(context).m86392b(strM86417a);
                if (linkedHashMapM86392b != null || linkedHashMapM86392b.size() == 0) {
                    linkedHashMapM86392b = C24564d.m86386a(context).m86392b(strM86390a);
                }
                if (linkedHashMapM86392b != null && linkedHashMapM86392b.size() > 0) {
                    listIterator = new ArrayList(linkedHashMapM86392b.entrySet()).listIterator(linkedHashMapM86392b.size());
                    jSONObject = new JSONObject();
                    while (listIterator.hasPrevious() && i < 10) {
                        try {
                            entry = (Map.Entry) listIterator.previous();
                            if (entry != null) {
                                jSONObject.put((String) entry.getKey(), entry.getValue());
                            }
                            i++;
                        } catch (Throwable unused2) {
                        }
                    }
                    if (jSONObject.length() > 0) {
                        return jSONObject.toString();
                    }
                }
                return str;
            }
            if (!C24564d.m86386a(context).m86393b() && C24571f.m86412a(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})) {
                strM86390a = C24564d.m86386a(context).m86390a("Lm91a2R0ZnQ=");
                if (TextUtils.isEmpty(strM86390a)) {
                    C24564d.m86388a(context, strM86417a);
                }
            }
            str = "KWE_N";
            if (!TextUtils.isEmpty(strM86417a)) {
            }
            linkedHashMapM86392b = C24564d.m86386a(context).m86392b(strM86417a);
            if (linkedHashMapM86392b != null) {
                linkedHashMapM86392b = C24564d.m86386a(context).m86392b(strM86390a);
            }
            if (linkedHashMapM86392b != null) {
                listIterator = new ArrayList(linkedHashMapM86392b.entrySet()).listIterator(linkedHashMapM86392b.size());
                jSONObject = new JSONObject();
                while (listIterator.hasPrevious()) {
                    entry = (Map.Entry) listIterator.previous();
                    if (entry != null) {
                    }
                    i++;
                }
                if (jSONObject.length() > 0) {
                }
            }
            return str;
        } catch (Throwable th) {
            th.printStackTrace();
            return "KWE_PE";
        }
    }
}
