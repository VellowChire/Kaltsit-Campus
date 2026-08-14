package com.amap.api.col.p094s;

import android.content.Context;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.amap.api.services.core.AMapException;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.s.as */
/* JADX INFO: compiled from: StatisticsUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4135as {

    /* JADX INFO: renamed from: a */
    public static C4224ea f8147a;

    /* JADX INFO: renamed from: a */
    public static void m5795a(Context context, String str, long j, boolean z) {
        try {
            String strM5793a = m5793a(str, j, z);
            if (strM5793a != null && strM5793a.length() > 0) {
                if (f8147a == null) {
                    f8147a = new C4224ea(context, "sea", "9.5.0", "O002");
                }
                f8147a.m6531a(strM5793a);
                C4225eb.m6537a(f8147a, context);
            }
        } catch (Throwable th) {
            C4249j.m6618a(th, "StatisticsUtil", "recordResponseAction");
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m5793a(String str, long j, boolean z) {
        try {
            return "{\"RequestPath\":\"" + str + "\"" + SymbolExpUtil.SYMBOL_COMMA + "\"ResponseTime\":" + j + SymbolExpUtil.SYMBOL_COMMA + "\"Success\":" + z + C3781i.f5608d;
        } catch (Throwable th) {
            C4249j.m6618a(th, "StatisticsUtil", "generateNetWorkResponseStatisticsEntity");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5797a(String str, String str2, AMapException aMapException) {
        if (str != null) {
            String errorType = aMapException.getErrorType();
            String strM5792a = m5792a(aMapException);
            if (strM5792a == null || strM5792a.length() <= 0) {
                return;
            }
            C4198da.m6316a(C4248i.m6603a(true), str, errorType, str2, strM5792a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m5792a(AMapException aMapException) {
        if (aMapException == null) {
            return null;
        }
        if (aMapException.getErrorLevel() == 0) {
            int errorCode = aMapException.getErrorCode();
            if (errorCode == 0) {
                return "4";
            }
            int iPow = (int) Math.pow(10.0d, Math.floor(Math.log10(errorCode)));
            return String.valueOf((errorCode % iPow) + (iPow * 4));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(aMapException.getErrorCode());
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m5796a(Context context, String str, boolean z) {
        try {
            String strM5794a = m5794a(str, z);
            if (strM5794a != null && strM5794a.length() > 0) {
                C4224ea c4224ea = new C4224ea(context, "sea", "9.5.0", "O006");
                c4224ea.m6531a(strM5794a);
                C4225eb.m6537a(c4224ea, context);
            }
        } catch (Throwable th) {
            C4249j.m6618a(th, "StatisticsUtil", "recordResponseAction");
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m5794a(String str, boolean z) {
        try {
            String strSubstring = "";
            int iIndexOf = str.indexOf("?");
            int length = str.length();
            if (iIndexOf > 0) {
                String strSubstring2 = str.substring(0, iIndexOf);
                int i = iIndexOf + 1;
                if (i < length) {
                    strSubstring = str.substring(i);
                }
                str = strSubstring2;
            }
            return "{\"RequestPath\":\"" + str + "\"" + SymbolExpUtil.SYMBOL_COMMA + "\"RequestParm\":\"" + strSubstring + "\"" + SymbolExpUtil.SYMBOL_COMMA + "\"IsCacheRequest\":" + z + C3781i.f5608d;
        } catch (Throwable th) {
            C4249j.m6618a(th, "StatisticsUtil", "generateNetWorkResponseStatisticsEntity");
            return null;
        }
    }
}
