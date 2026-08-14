package com.vivo.push.util;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.vivo.push.util.f */
/* JADX INFO: compiled from: CryptographicTool.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24068f {
    /* JADX INFO: renamed from: a */
    public static String m83605a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = (char) (bArr[i] ^ 16);
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m83606a(String str, String str2, byte[] bArr) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(SymbolExpUtil.CHARSET_UTF8), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(str.getBytes(SymbolExpUtil.CHARSET_UTF8)));
        return cipher.doFinal(bArr);
    }
}
