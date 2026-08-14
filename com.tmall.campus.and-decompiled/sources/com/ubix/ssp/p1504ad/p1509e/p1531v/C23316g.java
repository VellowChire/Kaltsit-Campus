package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.text.TextUtils;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.g */
/* JADX INFO: loaded from: classes7.dex */
public class C23316g {
    /* JADX INFO: renamed from: a */
    public static String m80083a(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals("")) {
            try {
                String str2 = "";
                for (byte b : MessageDigest.getInstance("MD5").digest(str.getBytes())) {
                    String hexString = Integer.toHexString(b & 255);
                    if (hexString.length() == 1) {
                        hexString = "0" + hexString;
                    }
                    str2 = str2 + hexString;
                }
                return str2;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static String m80084a(String str, String str2) {
        try {
            if (str2 == null) {
                System.out.print("Key为空null");
                return null;
            }
            if (str2.length() != 16) {
                System.out.print("Key长度不是16位");
                return null;
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(SymbolExpUtil.CHARSET_UTF8), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(1, secretKeySpec);
            return m80085a(cipher.doFinal(str.getBytes(SymbolExpUtil.CHARSET_UTF8)));
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m80085a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        for (int i = 0; i <= length - 1; i++) {
            char cForDigit = Character.forDigit((bArr[i] >> 4) & 15, 16);
            char cForDigit2 = Character.forDigit(bArr[i] & 15, 16);
            sb.append(cForDigit);
            sb.append(cForDigit2);
        }
        return sb.toString();
    }
}
