package com.taobao.zcache.core;

import android.util.Base64;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes7.dex */
public class RSAUtil {
    public static PublicKey publicKeyV1;
    public static PublicKey publicKeyV2;

    public static boolean verifySignV1(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null || bArr2 == null) {
            return false;
        }
        if (publicKeyV1 == null) {
            publicKeyV1 = getPublickKey("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAr4QTVnTHJ/W1hfBkEfTdWMMAxsQHW22gK0JProk3hmdwwal+Up7Ty/8NUXs+8SKufik2ASXQLFkqeoZu60sXmtlQGZJ+kAezC8pS9MboHZWywO9VJwxRUQuXI/Hn0jjZsA8tZPpN6Ty9wkz80GrQJrRuhjEjT0JAjElhpZUxTXMKIIPqM+ndgcfF55f9wWYFKW+o/Z0Nil0yP1crvLryq3sbSbDTnz7+j4zUE7aCGb0ECyS/ii1o53C08YKyhzpSTICSzILvHMdHFHGeuH1LfrinuLYdyORlC0f6qoSODBSaXO7UI+uHxhb6K3e1YzUYsMRuEjyDUTETeT/b07LIgwIDAQAB");
        }
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, publicKeyV1);
        return Arrays.equals(cipher.doFinal(bArr2), bArr);
    }

    public static boolean verifySignV2(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null || bArr2 == null) {
            return false;
        }
        if (publicKeyV2 == null) {
            publicKeyV2 = getPublickKey("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAxDKsqG4wGhpSeHlU6yVjSNUTUe+k4BthLWIrYWzLqw4YO7jSzZ94oVnaL6qr42bWACuYE3/VzNBdnoxQccv9RcFOiP9LtbsrKEp679zbsPBRc1Kunb/UNoYgEYr5A6in7GuHr0NiZiRcWzyX6niHXTXEpe654C4G9ZZBFM5JnrS5zBScsf7p+fsFvvvbGziRPHwyCthaQrMQXAHfVcMaTkTvUoqbXiJs+me2bk5LPQaTPAwTM6pzp6kSAKyuE6eV9sPIkMFOnXhoJnhfZexg4Sf7GiRa8ODc3qHEQVnKYFJIHd5xg3bb5b0Ja8LOAFxgui5d72kmShc37HzjNa97gwIDAQAB");
        }
        Signature signature = Signature.getInstance("SHA256WithRSA");
        signature.initVerify(publicKeyV2);
        signature.update(bArr);
        return signature.verify(bArr2);
    }

    public static PublicKey getPublickKey(String str) throws InvalidKeySpecException, NoSuchAlgorithmException {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
    }
}
