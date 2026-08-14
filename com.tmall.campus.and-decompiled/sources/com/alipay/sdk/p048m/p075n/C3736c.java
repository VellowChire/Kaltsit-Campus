package com.alipay.sdk.p048m.p075n;

import android.text.TextUtils;
import com.mxchip.nordicscanner.ScanResult;
import java.security.SecureRandom;
import javax.crypto.Cipher;

/* JADX INFO: renamed from: com.alipay.sdk.m.n.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3736c {
    /* JADX INFO: renamed from: a */
    public static byte[] m2741a(Cipher cipher, String str) {
        SecureRandom secureRandom = new SecureRandom();
        int blockSize = cipher.getBlockSize();
        if (TextUtils.isEmpty(str)) {
            str = String.valueOf(secureRandom.nextDouble());
        }
        int i = blockSize * 2;
        byte[] bArr = new byte[i];
        byte[] bArr2 = new byte[blockSize];
        secureRandom.nextBytes(bArr2);
        for (int i2 = 1; i2 < i; i2++) {
            byte bCodePointAt = (byte) (str.codePointAt(i2 % str.length()) & ScanResult.TX_POWER_NOT_PRESENT);
            bArr[i2] = bCodePointAt;
            if (i2 >= blockSize) {
                bArr[i2] = (byte) (bArr[0] & bCodePointAt);
            }
        }
        System.arraycopy(bArr, blockSize, bArr2, 0, blockSize);
        return bArr2;
    }
}
