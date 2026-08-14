package anet.channel.security;

import android.util.Base64;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.util.ALog;
import anet.channel.util.StringUtils;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class SecurityHelper {
    public static String decryptNoDeps(String str, String str2, String str3, String str4) {
        String str5;
        try {
            byte[] keyAndIvBytes = getKeyAndIvBytes(str);
            SecretKeySpec secretKeySpec = new SecretKeySpec(keyAndIvBytes, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(keyAndIvBytes);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            str5 = new String(cipher.doFinal(Base64.decode(str2.getBytes(Charset.forName("UTF-8")), 0)), Charset.forName("UTF-8"));
            try {
                ALog.m356e("awcn.SecurityHelper", str4 + " [decryptNoDeps] success! ", str3, "decrypt", str5);
            } catch (Throwable th) {
                th = th;
                ALog.m356e("awcn.SecurityHelper", str4 + " [decryptNoDeps] fail!  error=" + th.toString(), null, new Object[0]);
            }
        } catch (Throwable th2) {
            th = th2;
            str5 = null;
        }
        return str5;
    }

    public static String encryptNoDeps(String str, String str2, String str3, String str4) {
        String strEncodeToString = null;
        try {
            byte[] keyAndIvBytes = getKeyAndIvBytes(str);
            SecretKeySpec secretKeySpec = new SecretKeySpec(keyAndIvBytes, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(keyAndIvBytes);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            strEncodeToString = Base64.encodeToString(cipher.doFinal(str2.getBytes(Charset.forName("UTF-8"))), 0);
            ALog.m356e("awcn.SecurityHelper", str4 + " [encryptNoDeps] success! ", str3, "encrypt", strEncodeToString);
            return strEncodeToString;
        } catch (Throwable th) {
            ALog.m356e("awcn.SecurityHelper", str4 + " [encryptNoDeps] fail!  error=" + th.toString(), str3, new Object[0]);
            return strEncodeToString;
        }
    }

    public static String getSecretKey(String str) {
        return StringUtils.md5ToHex(GlobalAppRuntimeInfo.getAppkey() + str);
    }

    public static byte[] getKeyAndIvBytes(String str) {
        return StringUtils.md5ToHex(str).substring(0, 16).getBytes();
    }
}
