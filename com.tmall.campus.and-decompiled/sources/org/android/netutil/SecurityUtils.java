package org.android.netutil;

import android.util.Base64;
import com.anythink.core.common.p115b.C4541e;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.spdy.spduLog;

/* JADX INFO: loaded from: classes8.dex */
public class SecurityUtils {
    public static String decrypt(String str, String str2) {
        try {
            byte[] keyAndIvBytes = getKeyAndIvBytes(str);
            SecretKeySpec secretKeySpec = new SecretKeySpec(keyAndIvBytes, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(keyAndIvBytes);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str2.getBytes(Charset.forName("UTF-8")), 0)), Charset.forName("UTF-8"));
        } catch (Throwable th) {
            spduLog.Tloge("tnetsdk.SecurityHelper", null, "decrypt fail", C4541e.f11120a, th);
            return null;
        }
    }

    public static String encrypt(String str, String str2) {
        try {
            byte[] keyAndIvBytes = getKeyAndIvBytes(str);
            SecretKeySpec secretKeySpec = new SecretKeySpec(keyAndIvBytes, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(keyAndIvBytes);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return Base64.encodeToString(cipher.doFinal(str2.getBytes(Charset.forName("UTF-8"))), 0);
        } catch (Throwable th) {
            spduLog.Tloge("tnetsdk.SecurityHelper", null, "encrypt fail", C4541e.f11120a, th);
            return null;
        }
    }

    public static byte[] getKeyAndIvBytes(String str) {
        return md5ToHex(str).substring(0, 16).getBytes();
    }

    public static String md5ToHex(String str) {
        if (str == null) {
            return null;
        }
        try {
            return bytesToHexString(MessageDigest.getInstance("MD5").digest(str.getBytes(SymbolExpUtil.CHARSET_UTF8)));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String bytesToHexString(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder("");
        for (byte b : bArr) {
            if (Integer.toHexString(b & 255).length() < 2) {
                sb.append('0');
            }
            sb.append((int) b);
        }
        return sb.toString();
    }
}
