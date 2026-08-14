package com.mobile.auth;

import android.util.Log;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes5.dex */
public class O0000o00 {
    private static final String O000000o = "O0000o00";
    private static byte[] O00000Oo = "0000000000000000".getBytes();
    private static byte[] O00000o0 = "vrf5g7h0tededwx3".getBytes();

    public static String O000000o(String str, String str2) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(O00000Oo);
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] bytes = str.getBytes(SymbolExpUtil.CHARSET_UTF8);
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return O000o000.O000000o(cipher.doFinal(bytes));
        } catch (Throwable th) {
            try {
                Log.w(O000000o, "encryptAesNew error", th);
                return null;
            } catch (Throwable th2) {
                try {
                    ExceptionProcessor.processException(th2);
                    return null;
                } catch (Throwable th3) {
                    ExceptionProcessor.processException(th3);
                    return null;
                }
            }
        }
    }

    public static String O00000Oo(String str, String str2) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(O00000Oo);
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            byte[] bArrDoFinal = cipher.doFinal(O000o000.O000000o(str));
            if (bArrDoFinal != null) {
                return new String(bArrDoFinal);
            }
            Log.i(O000000o, "Aes decrypt result is empty");
            return "";
        } catch (Throwable th) {
            try {
                Log.w(O000000o, "decryptAesNew error", th);
                return "";
            } catch (Throwable th2) {
                try {
                    ExceptionProcessor.processException(th2);
                    return null;
                } catch (Throwable th3) {
                    ExceptionProcessor.processException(th3);
                    return null;
                }
            }
        }
    }
}
