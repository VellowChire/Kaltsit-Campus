package com.anythink.core.common.p202v;

import android.text.TextUtils;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import kotlin.p1590io.encoding.Base64;

/* JADX INFO: renamed from: com.anythink.core.common.v.j */
/* JADX INFO: loaded from: classes2.dex */
public class C5196j {

    /* JADX INFO: renamed from: a */
    public static final String f17673a = "czZQYTNDVjhJUWZMTmNPWUR4aWVXKzFuRzRGRW1iNS8yTVhKd2g3UlNvenZyQXFCWlVqOXlIbGcwa3VwS2R0VA==";

    /* JADX INFO: renamed from: c */
    public static final String f17675c = "+3MtanYVQs8GK7W/rSpiz9FCBUEDdbqxmhgcIRH4loTvuZw20XfO51JPN6jeLkyA";

    /* JADX INFO: renamed from: d */
    private static final String f17676d = "j";

    /* JADX INFO: renamed from: g */
    private static final String f17679g = "ZE1XbmhiZXlLcjBKSXZMTk94M0JGa0V1bWw5Mlk1ZmpTcUdUN1I4cFpWY2lQSEFzdEM0VVhhNlFEdzFnb3orLw==";

    /* JADX INFO: renamed from: e */
    private static final char[] f17677e = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', DXTemplateNamePathUtil.DIR};

    /* JADX INFO: renamed from: f */
    private static final byte[] f17678f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, InterfaceC5106c.f17082c, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: h */
    private static String f17680h = "";

    /* JADX INFO: renamed from: b */
    static HashMap<String, HashMap<Character, Character>> f17674b = new HashMap<>();

    /* JADX INFO: renamed from: i */
    private static Map<Character, Character> f17681i = null;

    /* JADX INFO: renamed from: j */
    private static String f17682j = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";

    private C5196j() {
    }

    /* JADX INFO: renamed from: a */
    public static String m14469a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return m14471a(str.getBytes());
    }

    /* JADX INFO: renamed from: b */
    public static String m14472b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return new String(m14475e(str));
    }

    /* JADX INFO: renamed from: a */
    public static String m14471a(byte[] bArr) {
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
                char[] cArr = f17677e;
                stringBuffer.append(cArr[i3 >>> 2]);
                stringBuffer.append(cArr[(b & 3) << 4]);
                stringBuffer.append("==");
                break;
            }
            int i4 = i + 2;
            byte b2 = bArr[i2];
            if (i4 == length) {
                char[] cArr2 = f17677e;
                stringBuffer.append(cArr2[i3 >>> 2]);
                stringBuffer.append(cArr2[((b & 3) << 4) | ((b2 & 240) >>> 4)]);
                stringBuffer.append(cArr2[(b2 & 15) << 2]);
                stringBuffer.append("=");
                break;
            }
            i += 3;
            byte b3 = bArr[i4];
            char[] cArr3 = f17677e;
            stringBuffer.append(cArr3[i3 >>> 2]);
            stringBuffer.append(cArr3[((b & 3) << 4) | ((b2 & 240) >>> 4)]);
            stringBuffer.append(cArr3[((b2 & 15) << 2) | ((b3 & 192) >>> 6)]);
            stringBuffer.append(cArr3[b3 & InterfaceC5106c.f17082c]);
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
    
        if (r2 == (-1)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0078, code lost:
    
        r1.write(r2 | ((r5 & 3) << 6));
        r2 = r4;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte[] m14475e(String str) {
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
                b = f17678f[bytes[i4]];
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
                b2 = f17678f[bytes[i]];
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
                b3 = f17678f[b4];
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
                byte b6 = f17678f[b5];
                if (i5 >= length || b6 != -1) {
                    break;
                }
                i3 = i5;
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: a */
    private static synchronized Character m14468a(char c, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(f17680h)) {
                    f17680h = m14472b(f17679g);
                }
                str = f17680h;
            }
            HashMap<Character, Character> map = f17674b.get(str);
            if (map == null) {
                map = new HashMap<>();
                if (str.length() >= f17677e.length) {
                    int i = 0;
                    while (true) {
                        char[] cArr = f17677e;
                        if (i >= cArr.length) {
                            break;
                        }
                        map.put(Character.valueOf(str.charAt(i)), Character.valueOf(cArr[i]));
                        i++;
                    }
                    f17674b.put(str, map);
                }
            }
            if (map.containsKey(Character.valueOf(c))) {
                return map.get(Character.valueOf(c));
            }
            return Character.valueOf(c);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m14473c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strM14471a = m14471a(str.getBytes());
        if (TextUtils.isEmpty(f17680h)) {
            f17680h = m14472b(f17679g);
        }
        StringBuilder sb = new StringBuilder();
        for (char cCharAt : strM14471a.toCharArray()) {
            int i = 0;
            while (true) {
                char[] cArr = f17677e;
                if (i >= cArr.length) {
                    break;
                }
                if (cArr[i] == cCharAt && i < f17680h.length()) {
                    cCharAt = f17680h.charAt(i);
                    break;
                }
                i++;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    private static String m14476f(String str) {
        return m14470a(str, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public static String m14470a(String str, String str2) {
        String str3 = "";
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            char[] charArray = str.toCharArray();
            if (charArray != null && charArray.length > 0) {
                char[] cArr = new char[charArray.length];
                for (int i = 0; i < charArray.length; i++) {
                    cArr[i] = m14468a(charArray[i], str2).charValue();
                }
                str3 = new String(cArr);
            }
            return new String(m14475e(str3));
        } catch (Exception unused) {
            return str3;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m14474d(String str) {
        char[] charArray;
        Character chValueOf;
        try {
            if (TextUtils.isEmpty(str) || (charArray = m14471a(str.getBytes()).toCharArray()) == null || charArray.length <= 0) {
                return "";
            }
            char[] cArr = new char[charArray.length];
            for (int i = 0; i < charArray.length; i++) {
                char c = charArray[i];
                if (f17681i == null) {
                    f17681i = new HashMap();
                    for (int i2 = 0; i2 < f17682j.length(); i2++) {
                        f17681i.put(Character.valueOf(f17682j.charAt(i2)), Character.valueOf(f17675c.charAt(i2)));
                    }
                }
                if (f17681i.containsKey(Character.valueOf(c))) {
                    chValueOf = f17681i.get(Character.valueOf(c));
                } else {
                    chValueOf = Character.valueOf(c);
                }
                cArr[i] = chValueOf.charValue();
            }
            return new String(cArr);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static Character m14467a(char c) {
        if (f17681i == null) {
            f17681i = new HashMap();
            for (int i = 0; i < f17682j.length(); i++) {
                f17681i.put(Character.valueOf(f17682j.charAt(i)), Character.valueOf(f17675c.charAt(i)));
            }
        }
        if (f17681i.containsKey(Character.valueOf(c))) {
            return f17681i.get(Character.valueOf(c));
        }
        return Character.valueOf(c);
    }
}
