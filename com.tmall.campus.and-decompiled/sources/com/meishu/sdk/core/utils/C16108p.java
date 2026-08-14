package com.meishu.sdk.core.utils;

import android.util.Base64;
import com.google.gson.Gson;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.p */
/* JADX INFO: compiled from: EncryptUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16108p {

    /* JADX INFO: renamed from: a */
    public static Gson f60244a = new Gson();

    /* JADX INFO: renamed from: a */
    public static String m71938a(Map<String, Object> map) {
        String strM71939a = "";
        if (map.containsKey("msec")) {
            try {
                String str = (String) map.get("msec");
                try {
                    strM71939a = m71939a(str.getBytes());
                } catch (Exception unused) {
                    strM71939a = str;
                }
            } catch (Exception unused2) {
            }
        }
        byte[] bArrM71940a = m71940a("884942f0e6454745814d5042ef23f4a6");
        byte[] bArrM71940a2 = m71940a(strM71939a);
        try {
            String json = f60244a.toJson(map);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.getBlockSize();
            byte[] bytes = json.getBytes();
            cipher.init(1, new SecretKeySpec(bArrM71940a, "AES"), new IvParameterSpec(bArrM71940a2));
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            byte[] bArr = new byte[bArrM71940a2.length + bArrDoFinal.length];
            System.arraycopy(bArrM71940a2, 0, bArr, 0, bArrM71940a2.length);
            System.arraycopy(bArrDoFinal, 0, bArr, bArrM71940a2.length, bArrDoFinal.length);
            return Base64.encodeToString(bArr, 2).trim();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m71940a(String str) {
        byte[] bArr;
        int length = str.length();
        if (length % 2 == 1) {
            length++;
            bArr = new byte[length / 2];
            str = C16105o.m71935a("0", str);
        } else {
            bArr = new byte[length / 2];
        }
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 2;
            bArr[i2] = (byte) Integer.parseInt(str.substring(i, i3), 16);
            i2++;
            i = i3;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static String m71939a(byte[] bArr) throws Exception {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.update(bArr);
        String string = new BigInteger(1, messageDigest.digest()).toString(16);
        return new String(new char[32 - string.length()]).replace("\u0000", "0") + string;
    }
}
