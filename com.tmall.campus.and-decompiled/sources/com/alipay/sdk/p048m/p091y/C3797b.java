package com.alipay.sdk.p048m.p091y;

import com.alipay.sdk.p048m.p092z.C3799a;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.alipay.sdk.m.y.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3797b {
    /* JADX INFO: renamed from: a */
    public static String m3137a(String str) {
        try {
            if (C3799a.m3146a(str)) {
                return null;
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(str.getBytes("UTF-8"));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
