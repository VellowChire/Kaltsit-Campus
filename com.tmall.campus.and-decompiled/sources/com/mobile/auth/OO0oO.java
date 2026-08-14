package com.mobile.auth;

import android.text.TextUtils;
import com.byazt.p549nr.BaseConstants;
import com.cmic.sso.sdk.C11513a;
import java.security.SecureRandom;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class OO0oO {
    private static final char[] O000000o = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String O000000o(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = O000000o;
            cArr[i] = cArr2[(b >>> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static void O000000o(C11513a c11513a, String str) {
        if (!TextUtils.isEmpty(c11513a.m55690b("interfaceType", ""))) {
            str = c11513a.m55689b("interfaceType") + ";" + str;
        }
        c11513a.m55682a("interfaceType", str);
    }

    public static boolean O000000o(O000o o000o) {
        return O0OO0O.O000000o("logCloseTime", 0L) + ((long) (o000o.O0000Ooo() * BaseConstants.Time.HOUR)) >= System.currentTimeMillis();
    }

    public static byte[] O000000o() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    public static String O00000Oo() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }

    public static void O00000Oo(C11513a c11513a, String str) {
        if (!TextUtils.isEmpty(c11513a.m55690b("interfaceCode", ""))) {
            str = c11513a.m55689b("interfaceCode") + ";" + str;
        }
        c11513a.m55682a("interfaceCode", str);
    }

    private static String O00000o() {
        return UUID.randomUUID().toString();
    }

    public static String O00000o0() {
        return O00000o().replace("-", "");
    }

    public static void O00000o0(C11513a c11513a, String str) {
        if (!TextUtils.isEmpty(c11513a.m55690b("interfaceElasped", ""))) {
            str = c11513a.m55689b("interfaceElasped") + ";" + str;
        }
        c11513a.m55682a("interfaceElasped", str);
    }
}
