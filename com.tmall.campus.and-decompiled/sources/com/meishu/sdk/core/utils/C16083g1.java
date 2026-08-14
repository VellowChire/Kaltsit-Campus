package com.meishu.sdk.core.utils;

import android.util.Base64;
import com.kuaishou.weapon.p887p0.C12923b;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.g1 */
/* JADX INFO: compiled from: SecurityHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16083g1 {
    /* JADX INFO: renamed from: a */
    public static byte[] m71890a(String str) {
        try {
            return Base64.decode(str, 0);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m71891b(String str) throws Exception {
        try {
            byte[] bArrM71890a = m71890a(str);
            Cipher cipher = Cipher.getInstance(C12923b.f54237a);
            cipher.init(2, new SecretKeySpec("MS2VN#SDKAL147L*".getBytes(), "AES"), new IvParameterSpec("2398DHY433UGFKL1".getBytes()));
            return new String(cipher.doFinal(bArrM71890a)).trim();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m71892c(String str) throws Exception {
        try {
            Cipher cipher = Cipher.getInstance(C12923b.f54237a);
            int blockSize = cipher.getBlockSize();
            byte[] bytes = str.getBytes();
            int length = bytes.length;
            if (length % blockSize != 0) {
                length += blockSize - (length % blockSize);
            }
            byte[] bArr = new byte[length];
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            cipher.init(1, new SecretKeySpec("MS2VN#SDKAL147L*".getBytes(), "AES"), new IvParameterSpec("2398DHY433UGFKL1".getBytes()));
            return Base64.encodeToString(cipher.doFinal(bArr), 2).trim();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
