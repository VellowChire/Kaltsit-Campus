package com.anythink.core.common.p182q;

import android.text.TextUtils;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.anythink.core.common.p202v.C5196j;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import kotlin.p1590io.encoding.Base64;

/* JADX INFO: renamed from: com.anythink.core.common.q.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5072a {

    /* JADX INFO: renamed from: a */
    private static final String f16733a = "UTF-8";

    /* JADX INFO: renamed from: b */
    private static Map<Character, Character> f16734b;

    /* JADX INFO: renamed from: c */
    private static char[] f16735c = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', DXTemplateNamePathUtil.DIR};

    /* JADX INFO: renamed from: d */
    private static char[] f16736d = {'5', 'P', 'V', 'u', '3', 'J', 'j', 'l', 'e', 'Q', 'b', 'H', '9', 'A', 'v', 'h', 't', 's', 'g', 'W', 'I', 'C', 'U', 'i', 'F', '2', 'a', 'd', 'M', '8', 'D', 'y', 'Z', 'O', 'N', 'k', DXTemplateNamePathUtil.DIR, '4', 'R', '7', '0', 'f', 'n', '+', 'z', 'G', 'Y', 'L', 'X', 'p', 'm', '1', 'E', 'K', 'S', 'T', 'o', 'x', '6', 'q', 'w', 'r', 'c', 'B'};

    /* JADX INFO: renamed from: e */
    private static byte[] f16737e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, InterfaceC5106c.f17082c, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: f */
    private static String f16738f;

    /* JADX INFO: renamed from: g */
    private static String f16739g;

    /* JADX INFO: renamed from: h */
    private static String f16740h;

    /* JADX INFO: renamed from: a */
    public static C5073b m13341a(String str, String str2) {
        return m13348c(str, str2);
    }

    /* JADX INFO: renamed from: c */
    private static C5073b m13348c(String str, String str2) {
        byte[] bArrDoFinal;
        C5073b c5073b = new C5073b();
        try {
            if (TextUtils.isEmpty(f16739g)) {
                f16739g = C5196j.m14472b("UlNB");
            }
            KeyFactory keyFactory = KeyFactory.getInstance(f16739g);
            str.getBytes();
            PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(android.util.Base64.decode(str.getBytes(), 2)));
            int iBitLength = publicKeyGeneratePublic instanceof RSAPublicKey ? ((RSAPublicKey) publicKeyGeneratePublic).getModulus().bitLength() : 0;
            if (TextUtils.isEmpty(f16740h)) {
                f16740h = C5196j.m14472b("UlNBL0VDQi9QS0NTMVBhZGRpbmc=");
            }
            Cipher cipher = Cipher.getInstance(f16740h);
            cipher.init(1, publicKeyGeneratePublic);
            int i = (iBitLength / 8) - 11;
            if (i > 0) {
                bArrDoFinal = m13345a(cipher, str2.getBytes(), i);
            } else {
                bArrDoFinal = cipher.doFinal(str2.getBytes());
            }
            c5073b.m13350a(new String(android.util.Base64.encode(bArrDoFinal, 2)));
        } catch (Throwable th) {
            c5073b.m13352b(th.getMessage());
        }
        return c5073b;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m13345a(Cipher cipher, byte[] bArr, int i) throws BadPaddingException, IllegalBlockSizeException, IOException {
        byte[] bArrDoFinal;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = length - i2;
            if (i4 > 0) {
                if (i4 > i) {
                    bArrDoFinal = cipher.doFinal(bArr, i2, i);
                } else {
                    bArrDoFinal = cipher.doFinal(bArr, i2, i4);
                }
                byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                i3++;
                i2 = i3 * i;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m13344a(String str) {
        Character chValueOf;
        String str2 = "";
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            char[] charArray = str.toCharArray();
            if (charArray != null && charArray.length > 0) {
                char[] cArr = new char[charArray.length];
                for (int i = 0; i < charArray.length; i++) {
                    char c = charArray[i];
                    if (f16734b == null) {
                        f16734b = new HashMap();
                        for (int i2 = 0; i2 < f16735c.length; i2++) {
                            f16734b.put(Character.valueOf(f16736d[i2]), Character.valueOf(f16735c[i2]));
                        }
                    }
                    if (f16734b.containsKey(Character.valueOf(c))) {
                        chValueOf = f16734b.get(Character.valueOf(c));
                    } else {
                        chValueOf = Character.valueOf(c);
                    }
                    cArr[i] = chValueOf.charValue();
                }
                str2 = new String(cArr);
            }
            return new String(m13347b(str2));
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Character m13343a(char c) {
        if (f16734b == null) {
            f16734b = new HashMap();
            for (int i = 0; i < f16735c.length; i++) {
                f16734b.put(Character.valueOf(f16736d[i]), Character.valueOf(f16735c[i]));
            }
        }
        if (f16734b.containsKey(Character.valueOf(c))) {
            return f16734b.get(Character.valueOf(c));
        }
        return Character.valueOf(c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
    
        if (r2 == (-1)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0078, code lost:
    
        r1.write(r2 | ((r5 & 3) << 6));
        r2 = r4;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte[] m13347b(String str) {
        int i;
        byte b;
        int i2;
        byte b2;
        int i3;
        byte b3;
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        int i4 = 0;
        while (i4 < length) {
            while (true) {
                i = i4 + 1;
                b = f16737e[bytes[i4]];
                if (i >= length || b != -1) {
                    break;
                }
                i4 = i;
            }
            if (b == -1) {
                break;
            }
            while (true) {
                i2 = i + 1;
                b2 = f16737e[bytes[i]];
                if (i2 >= length || b2 != -1) {
                    break;
                }
                i = i2;
            }
            if (b2 == -1) {
                break;
            }
            byteArrayOutputStream.write((b << 2) | ((b2 & 48) >>> 4));
            while (true) {
                i3 = i2 + 1;
                byte b4 = bytes[i2];
                if (b4 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                b3 = f16737e[b4];
                if (i3 >= length || b3 != -1) {
                    break;
                }
                i2 = i3;
            }
            if (b3 == -1) {
                break;
            }
            byteArrayOutputStream.write(((b2 & 15) << 4) | ((b3 & 60) >>> 2));
            while (true) {
                int i5 = i3 + 1;
                byte b5 = bytes[i3];
                if (b5 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                byte b6 = f16737e[b5];
                if (i5 >= length || b6 != -1) {
                    break;
                }
                i3 = i5;
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: b */
    public static C5073b m13346b(String str, String str2) {
        return m13342a(str, str2, true);
    }

    /* JADX INFO: renamed from: a */
    public static C5073b m13342a(String str, String str2, boolean z) {
        if (z) {
            if (TextUtils.isEmpty(f16738f)) {
                f16738f = C5196j.m14472b(C5196j.f17673a);
            }
            str = C5196j.m14470a(str, f16738f);
        }
        return m13348c(str.replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "").replaceAll("\\s", ""), str2);
    }
}
