package com.alipay.sdk.p048m.p055d;

import android.util.Log;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.alipay.sdk.m.d.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3670a {

    /* JADX INFO: renamed from: a */
    public static final String f4961a = "OpenId";

    /* JADX INFO: renamed from: b */
    public static boolean f4962b = false;

    /* JADX INFO: renamed from: a */
    public static void m2490a(boolean z) {
        Log.d(f4961a, "setDebug:" + z);
        f4962b = z;
    }

    /* JADX INFO: renamed from: b */
    public static void m2491b(String str, Object... objArr) {
        if (f4962b) {
            Log.d(f4961a, m2489a(str, objArr));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m2492c(String str, Object... objArr) {
        if (f4962b) {
            Log.e(f4961a, m2489a(str, objArr));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m2493d(String str, Object... objArr) {
        if (f4962b) {
            Log.i(f4961a, m2489a(str, objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m2494e(String str, Object... objArr) {
        if (f4962b) {
            Log.w(f4961a, m2489a(str, objArr));
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2489a(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        if (str == null) {
            str = "-";
        }
        int i = 0;
        objArr2[0] = str;
        sb.append(String.format("[%s] ", objArr2));
        if (objArr != null) {
            int length = objArr.length;
            while (true) {
                int i2 = i + 1;
                if (i2 >= objArr.length) {
                    break;
                }
                sb.append(m2488a(objArr[i], objArr[i2]));
                if (i2 < length - 1) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
                i += 2;
            }
            if (i == objArr.length - 1) {
                sb.append(objArr[i]);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m2488a(Object obj, Object obj2) {
        Object[] objArr = new Object[2];
        if (obj == null) {
            obj = "";
        }
        objArr[0] = obj;
        if (obj2 == null) {
            obj2 = "";
        }
        objArr[1] = obj2;
        return String.format("%s:%s", objArr);
    }
}
