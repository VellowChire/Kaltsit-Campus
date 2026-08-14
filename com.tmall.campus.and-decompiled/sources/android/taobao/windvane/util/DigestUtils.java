package android.taobao.windvane.util;

import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes.dex */
public class DigestUtils {
    public static String md5ToHex(String str) {
        if (str == null) {
            return null;
        }
        try {
            return digest(str.getBytes(SymbolExpUtil.CHARSET_UTF8), "MD5");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String sha256ToHex(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return digest(bArr, "SHA-256");
    }

    public static byte[] digest2byte(byte[] bArr, String str) {
        try {
            return MessageDigest.getInstance(str).digest(bArr);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Security exception", e);
        }
    }

    public static String digest(byte[] bArr, String str) {
        return HexUtil.bytesToHexString(digest2byte(bArr, str));
    }
}
