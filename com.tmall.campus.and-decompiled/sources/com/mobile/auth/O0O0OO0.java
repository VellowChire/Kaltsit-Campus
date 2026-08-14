package com.mobile.auth;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes5.dex */
public class O0O0OO0 {
    public static String O000000o(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return O000000o(str.getBytes(SymbolExpUtil.CHARSET_UTF8));
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public static String O000000o(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return OO0oO.O000000o(messageDigest.digest());
        } catch (Exception unused) {
            return "";
        }
    }
}
