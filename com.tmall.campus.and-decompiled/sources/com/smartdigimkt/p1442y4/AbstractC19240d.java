package com.smartdigimkt.p1442y4;

import android.text.TextUtils;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import kotlin.p1590io.encoding.Base64;

/* JADX INFO: renamed from: com.smartdigimkt.y4.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19240d {

    /* JADX INFO: renamed from: a */
    public static final char[] f70918a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', DXTemplateNamePathUtil.DIR};

    /* JADX INFO: renamed from: b */
    public static final byte[] f70919b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, InterfaceC5106c.f17082c, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: c */
    public static String f70920c = "";

    /* JADX INFO: renamed from: d */
    public static final HashMap f70921d = new HashMap();

    /* JADX INFO: renamed from: a */
    public static String m78247a(String str) {
        return TextUtils.isEmpty(str) ? "" : new String(m78250c(str));
    }

    /* JADX INFO: renamed from: b */
    public static String m78249b(String str) {
        return TextUtils.isEmpty(str) ? "" : m78248a(str.getBytes());
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m78250c(String str) {
        int i;
        byte b;
        int i2;
        byte b2;
        int i3;
        byte b3;
        int i4;
        byte b4;
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        int i5 = 0;
        while (i5 < length) {
            while (true) {
                i = i5 + 1;
                b = f70919b[bytes[i5]];
                if (i >= length || b != -1) {
                    break;
                }
                i5 = i;
            }
            if (b == -1) {
                break;
            }
            while (true) {
                i2 = i + 1;
                b2 = f70919b[bytes[i]];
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
                byte b5 = bytes[i2];
                if (b5 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                b3 = f70919b[b5];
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
                i4 = i3 + 1;
                byte b6 = bytes[i3];
                if (b6 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                b4 = f70919b[b6];
                if (i4 >= length || b4 != -1) {
                    break;
                }
                i3 = i4;
            }
            if (b4 == -1) {
                break;
            }
            byteArrayOutputStream.write(b4 | ((b3 & 3) << 6));
            i5 = i4;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: d */
    public static String m78251d(String str) {
        String str2 = "";
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            char[] charArray = str.toCharArray();
            if (charArray != null && charArray.length > 0) {
                char[] cArr = new char[charArray.length];
                for (int i = 0; i < charArray.length; i++) {
                    cArr[i] = m78246a(charArray[i]).charValue();
                }
                str2 = new String(cArr);
            }
            return new String(m78250c(str2));
        } catch (Exception unused) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m78252e(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strM78248a = m78248a(str.getBytes());
        if (TextUtils.isEmpty(f70920c)) {
            f70920c = m78247a("ZE1XbmhiZXlLcjBKSXZMTk94M0JGa0V1bWw5Mlk1ZmpTcUdUN1I4cFpWY2lQSEFzdEM0VVhhNlFEdzFnb3orLw==");
        }
        StringBuilder sb = new StringBuilder();
        for (char cCharAt : strM78248a.toCharArray()) {
            int i = 0;
            while (true) {
                char[] cArr = f70918a;
                if (i >= 64) {
                    break;
                }
                if (cArr[i] == cCharAt && i < f70920c.length()) {
                    cCharAt = f70920c.charAt(i);
                    break;
                }
                i++;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m78248a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = i + 1;
            byte b = bArr[i];
            int i3 = b & 255;
            if (i2 == length) {
                char[] cArr = f70918a;
                stringBuffer.append(cArr[i3 >>> 2]);
                stringBuffer.append(cArr[(b & 3) << 4]);
                stringBuffer.append("==");
                break;
            }
            int i4 = i + 2;
            byte b2 = bArr[i2];
            if (i4 == length) {
                char[] cArr2 = f70918a;
                stringBuffer.append(cArr2[i3 >>> 2]);
                stringBuffer.append(cArr2[((b & 3) << 4) | ((b2 & 240) >>> 4)]);
                stringBuffer.append(cArr2[(b2 & 15) << 2]);
                stringBuffer.append("=");
                break;
            }
            i += 3;
            byte b3 = bArr[i4];
            char[] cArr3 = f70918a;
            stringBuffer.append(cArr3[i3 >>> 2]);
            stringBuffer.append(cArr3[((b & 3) << 4) | ((b2 & 240) >>> 4)]);
            stringBuffer.append(cArr3[((b2 & 15) << 2) | ((b3 & 192) >>> 6)]);
            stringBuffer.append(cArr3[b3 & InterfaceC5106c.f17082c]);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized Character m78246a(char c) {
        String str = null;
        try {
            if (TextUtils.isEmpty(null)) {
                if (TextUtils.isEmpty(f70920c)) {
                    f70920c = m78247a("ZE1XbmhiZXlLcjBKSXZMTk94M0JGa0V1bWw5Mlk1ZmpTcUdUN1I4cFpWY2lQSEFzdEM0VVhhNlFEdzFnb3orLw==");
                }
                str = f70920c;
            }
            HashMap map = (HashMap) f70921d.get(str);
            if (map == null) {
                map = new HashMap();
                if (str.length() >= 64) {
                    int i = 0;
                    while (true) {
                        char[] cArr = f70918a;
                        if (i >= 64) {
                            break;
                        }
                        map.put(Character.valueOf(str.charAt(i)), Character.valueOf(cArr[i]));
                        i++;
                    }
                    f70921d.put(str, map);
                }
            }
            if (map.containsKey(Character.valueOf(c))) {
                return (Character) map.get(Character.valueOf(c));
            }
            return Character.valueOf(c);
        } catch (Throwable th) {
            throw th;
        }
    }
}
