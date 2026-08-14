package com.alipay.sdk.p048m.p079p;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.taobao.android.dinamicx.template.p1454db.DXFileDataBaseEntry;

/* JADX INFO: renamed from: com.alipay.sdk.m.p.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3749a {
    /* JADX INFO: renamed from: a */
    public static String m2790a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("&");
        if (strArrSplit.length == 0) {
            return "";
        }
        String strM2794e = null;
        String strM2793d = null;
        String strM2795f = null;
        String strM2792c = null;
        for (String str2 : strArrSplit) {
            if (TextUtils.isEmpty(strM2794e)) {
                strM2794e = m2794e(str2);
            }
            if (TextUtils.isEmpty(strM2793d)) {
                strM2793d = m2793d(str2);
            }
            if (TextUtils.isEmpty(strM2795f)) {
                strM2795f = m2795f(str2);
            }
            if (TextUtils.isEmpty(strM2792c)) {
                strM2792c = m2792c(str2);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(strM2794e)) {
            sb.append("biz_type=" + strM2794e + ";");
        }
        if (!TextUtils.isEmpty(strM2793d)) {
            sb.append("biz_no=" + strM2793d + ";");
        }
        if (!TextUtils.isEmpty(strM2795f)) {
            sb.append("trade_no=" + strM2795f + ";");
        }
        if (!TextUtils.isEmpty(strM2792c)) {
            sb.append("app_userid=" + strM2792c + ";");
        }
        String string = sb.toString();
        return string.endsWith(";") ? string.substring(0, string.length() - 1) : string;
    }

    /* JADX INFO: renamed from: b */
    public static String m2791b(String str) {
        String[] strArrSplit = str.split("=");
        if (strArrSplit.length <= 1) {
            return null;
        }
        String str2 = strArrSplit[1];
        return str2.contains("\"") ? str2.replaceAll("\"", "") : str2;
    }

    /* JADX INFO: renamed from: c */
    public static String m2792c(String str) {
        if (str.contains("app_userid")) {
            return m2791b(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static String m2793d(String str) {
        if (str.contains("biz_no")) {
            return m2791b(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static String m2794e(String str) {
        if (str.contains(DXFileDataBaseEntry.Columns.BIZ_TYPE)) {
            return m2791b(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static String m2795f(String str) {
        if (!str.contains(C3719b.f5092B0) || str.startsWith(C3719b.f5090A0)) {
            return null;
        }
        return m2791b(str);
    }
}
