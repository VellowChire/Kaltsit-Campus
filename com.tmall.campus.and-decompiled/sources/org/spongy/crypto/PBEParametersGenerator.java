package org.spongy.crypto;

import org.spongy.util.Strings;

/* JADX INFO: loaded from: classes.dex */
public abstract class PBEParametersGenerator {
    public static byte[] PKCS5PasswordToBytes(char[] cArr) {
        if (cArr != null) {
            int length = cArr.length;
            byte[] bArr = new byte[length];
            for (int i = 0; i != length; i++) {
                bArr[i] = (byte) cArr[i];
            }
            return bArr;
        }
        return new byte[0];
    }

    public static byte[] PKCS5PasswordToUTF8Bytes(char[] cArr) {
        if (cArr != null) {
            return Strings.toUTF8ByteArray(cArr);
        }
        return new byte[0];
    }

    public static byte[] PKCS12PasswordToBytes(char[] cArr) {
        if (cArr != null && cArr.length > 0) {
            byte[] bArr = new byte[(cArr.length + 1) * 2];
            for (int i = 0; i != cArr.length; i++) {
                int i2 = i * 2;
                char c = cArr[i];
                bArr[i2] = (byte) (c >>> '\b');
                bArr[i2 + 1] = (byte) c;
            }
            return bArr;
        }
        return new byte[0];
    }
}
