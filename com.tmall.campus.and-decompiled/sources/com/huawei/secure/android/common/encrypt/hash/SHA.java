package com.huawei.secure.android.common.encrypt.hash;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.C12763b;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes5.dex */
public final class SHA {
    private static final String TAG = "SHA";

    /* JADX INFO: renamed from: i */
    private static final String f53758i = "";

    /* JADX INFO: renamed from: B */
    private static final String f53757B = "SHA-256";

    /* JADX INFO: renamed from: r */
    private static final String[] f53759r = {f53757B, "SHA-384", "SHA-512"};

    private SHA() {
    }

    public static String sha256Encrypt(String str) {
        return shaEncrypt(str, f53757B);
    }

    public static String shaEncrypt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C12763b.m57457f(TAG, "content or algorithm is null.");
            return "";
        }
        if (!m57415d(str2)) {
            C12763b.m57457f(TAG, "algorithm is not safe or legal");
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            messageDigest.update(str.getBytes("UTF-8"));
            return HexUtil.byteArray2HexStr(messageDigest.digest());
        } catch (UnsupportedEncodingException unused) {
            C12763b.m57457f(TAG, "Error in generate SHA UnsupportedEncodingException");
            return "";
        } catch (NoSuchAlgorithmException unused2) {
            C12763b.m57457f(TAG, "Error in generate SHA NoSuchAlgorithmException");
            return "";
        }
    }

    public static boolean validateSHA256(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return str2.equals(sha256Encrypt(str));
    }

    public static boolean validateSHA(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return false;
        }
        return str2.equals(shaEncrypt(str, str3));
    }

    /* JADX INFO: renamed from: d */
    private static boolean m57415d(String str) {
        for (String str2 : f53759r) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }
}
