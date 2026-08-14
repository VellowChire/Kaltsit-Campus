package com.autonavi.aps.amapapi.security;

import com.amap.api.col.p0933l.C3952fn;
import com.amap.api.col.p0933l.C3957fs;
import com.amap.api.col.p0933l.C4096kw;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.p1590io.encoding.Base64;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.security.a */
/* JADX INFO: compiled from: Encrypt.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5617a {

    /* JADX INFO: renamed from: a */
    private static final char[] f20708a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b */
    private static final byte[] f20709b = {Base64.padSymbol, Base64.padSymbol, 81, 65, 65, 69, 119, 65, 67, 48, 74, 80, 115, 116, 54, 75, 104, 76, 122, 97, 88, 99, 53, 71, DXNanoExpressionOPCode.OP_LOAD, 122, 68, 70, 79, 104, 113, 113, 65, 97, 76, 54, 65, 66, 87, 53, 103, 85, 84, 113, 71, 68, 69, 76, 80, 82, 106, DXNanoExpressionOPCode.MAX_COUNT, 66, 75, 75, 69, 98, 55, 84, 108, 115, 122, DXNanoExpressionOPCode.MAX_COUNT, 106, 76, 55, 88, 122, 70, 121, 73, 75, 52, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 43, 101, 70, 121, 56, 105, 115, 105, 89, 120, 117, 112, 53, 48, 76, 81, 70, 86, 108, 110, 73, 65, 66, 74, 65, 83, 119, 65, 119, 83, 68, 65, 81, 66, 66, 69, 81, 65, 78, 99, 118, 104, 73, 90, 111, 75, 74, 89, 81, 68, 119, 119, 70, 77};

    /* JADX INFO: renamed from: c */
    private static final byte[] f20710c;

    /* JADX INFO: renamed from: d */
    private static final IvParameterSpec f20711d;

    static {
        byte[] bArr = {0, 1, 1, 2, 3, 5, 8, 13, 8, 7, 6, 5, 4, 3, 2, 1};
        f20710c = bArr;
        f20711d = new IvParameterSpec(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m17508a(byte[] bArr) throws Exception {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(C4096kw.m5432a(new StringBuilder(new String(f20709b)).reverse().toString().getBytes())));
        Cipher cipher = Cipher.getInstance(C3957fs.m4543c("WUlNBL0VDQi9PQUVQV0lUSFNIQS0xQU5ETUdGMVBBRERJTkc"));
        cipher.init(1, publicKeyGeneratePublic);
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m17509a(byte[] bArr, String str) {
        try {
            SecretKeySpec secretKeySpecM17510b = m17510b(str);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(m17507a());
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpecM17510b, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Throwable th) {
            C5628b.m17647a(th, "Encrypt", "aesEncrypt");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m17512b(byte[] bArr, String str) {
        try {
            SecretKeySpec secretKeySpecM17510b = m17510b(str);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(m17507a());
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpecM17510b, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Throwable th) {
            C5628b.m17647a(th, "Encrypt", "aesDecrypt");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static SecretKeySpec m17510b(String str) {
        byte[] bytes;
        if (str == null) {
            str = "";
        }
        StringBuffer stringBuffer = new StringBuffer(16);
        stringBuffer.append(str);
        while (stringBuffer.length() < 16) {
            stringBuffer.append("0");
        }
        if (stringBuffer.length() > 16) {
            stringBuffer.setLength(16);
        }
        try {
            bytes = stringBuffer.toString().getBytes("UTF-8");
        } catch (Throwable th) {
            C5628b.m17647a(th, "Encrypt", "createKey");
            bytes = null;
        }
        return new SecretKeySpec(bytes, "AES");
    }

    /* JADX INFO: renamed from: a */
    public static String m17505a(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    return m17506a("MD5", m17506a("SHA1", str) + str);
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "Encrypt", "generatorKey");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m17506a(String str, String str2) {
        if (str2 == null) {
            return null;
        }
        try {
            return m17513c(C3952fn.m4466a(str2.getBytes("UTF-8"), str));
        } catch (Throwable th) {
            C5628b.m17647a(th, "Encrypt", "encode");
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m17513c(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length * 2);
        for (int i = 0; i < length; i++) {
            char[] cArr = f20708a;
            sb.append(cArr[(bArr[i] >> 4) & 15]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m17507a() {
        return C3957fs.m4544c();
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m17511b(byte[] bArr) {
        try {
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[bArr.length - 16];
            System.arraycopy(bArr, 0, bArr2, 0, 16);
            System.arraycopy(bArr, 16, bArr3, 0, bArr.length - 16);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(C3957fs.m4544c()));
            return cipher.doFinal(bArr3);
        } catch (Throwable th) {
            C5628b.m17647a(th, "Encrypt", "decryptRsponse length = ".concat(String.valueOf(bArr != null ? bArr.length : 0)));
            return null;
        }
    }
}
