package com.ubixnow.ooooo;

import android.text.TextUtils;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: EncryptionUtil.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO000o00 {
    public static String OooO00o(String str, String str2) {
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
            return OooO0O0(cipher.doFinal(str.getBytes(SymbolExpUtil.CHARSET_UTF8)));
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return str;
        }
    }

    private static String OooO0O0(byte[] bArr) {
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

    public static String OooO0O0(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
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
            oO00o00O.OooO00o(e);
            return "";
        }
    }

    public static byte[] OooO00o(byte[] bArr) {
        return oO00O0oO.OooO0O0().OooO00o(bArr);
    }

    public static String OooO00o(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            int i = Integer.parseInt(o0O0o.OooO0O0);
            int i2 = 0;
            while (i2 < str.length()) {
                int i3 = i2 + 8;
                String strSubstring = str.substring(i2, i3);
                i2 += 16;
                String strSubstring2 = str.substring(i3, i2);
                byte b = (byte) Integer.parseInt(strSubstring, 2);
                sb.append((char) ((((byte) (((byte) Integer.parseInt(strSubstring2, 2)) ^ i)) & 255) | ((((byte) (b ^ i)) << 8) & 65535)));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static void OooO00o() {
        if (o0O0o.o000ooo.equals(o0O0o.o000oooO)) {
            o0O0o.o000oooO = OooO00o(o0O0o.o000oooO);
            o0O0o.o000ooO0 = OooO00o(o0O0o.o000ooO0);
            o0O0o.o000ooO = OooO00o(o0O0o.o000ooO);
            o0O0o.o000Oo00 = OooO00o(o0O0o.o000Oo00);
            o000O0o.OooO00o = OooO00o(o000O0o.OooO00o);
            o000O0o.OooO0O0 = OooO00o(o000O0o.OooO0O0);
            o000O0o.OooO0OO = OooO00o(o000O0o.OooO0OO);
            o000O0o.OooO0Oo = OooO00o(o000O0o.OooO0Oo);
            o000O0o.OooO0o0 = OooO00o(o000O0o.OooO0o0);
            o000O0o.OooO0o = OooO00o(o000O0o.OooO0o);
            o000O0o.OooO0oO = OooO00o(o000O0o.OooO0oO);
            o0O0o.o000OO0O = OooO00o(o0O0o.o000OO0O);
            o0O00o0.OooO0O0 = OooO00o(o0O00o0.OooO0O0);
        }
    }
}
