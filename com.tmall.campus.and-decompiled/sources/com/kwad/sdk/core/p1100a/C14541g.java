package com.kwad.sdk.core.p1100a;

import com.kwad.sdk.core.p1107d.C14994c;
import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: renamed from: com.kwad.sdk.core.a.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C14541g {
    /* JADX INFO: renamed from: e */
    public static byte[] m67050e(byte[] bArr, String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        if (str == null || str.isEmpty()) {
            return null;
        }
        RSAPublicKey rSAPublicKeyM67051eH = m67051eH(str);
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(1, rSAPublicKeyM67051eH);
        return m67049a(bArr, cipher, (rSAPublicKeyM67051eH.getModulus().bitLength() / 8) - 66);
    }

    /* JADX INFO: renamed from: eH */
    private static RSAPublicKey m67051eH(String str) {
        return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(C14537c.m67040LP().decode(str)));
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m67049a(byte[] bArr, Cipher cipher, int i) {
        ByteArrayOutputStream byteArrayOutputStream;
        int length;
        int i2;
        int i3;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                length = bArr.length;
                i2 = 0;
                i3 = 0;
            } finally {
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            return new byte[0];
        }
        while (true) {
            int i4 = length - i2;
            if (i4 > 0) {
                byte[] bArrDoFinal = cipher.doFinal(bArr, i2, Math.min(i4, i));
                byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                i3++;
                i2 = i3 * i;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
            C14994c.printStackTrace(e);
            return new byte[0];
        }
    }
}
