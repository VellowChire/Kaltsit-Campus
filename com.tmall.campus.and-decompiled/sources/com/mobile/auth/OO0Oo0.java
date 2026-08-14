package com.mobile.auth;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.ByteArrayOutputStream;
import kotlin.p1590io.encoding.Base64;

/* JADX INFO: loaded from: classes5.dex */
public final class OO0Oo0 {
    private static char[] O000000o = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', DXTemplateNamePathUtil.DIR};
    private static byte[] O00000Oo = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, InterfaceC5106c.f17082c, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, -1, -1, -1, -1, -1};

    public static String O000000o(String str) {
        try {
            return str.replaceAll("\\+", "%2B");
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static String O000000o(byte[] bArr) {
        String str;
        try {
            StringBuffer stringBuffer = new StringBuffer();
            int length = bArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                byte b = bArr[i];
                int i3 = b & 255;
                if (i2 == length) {
                    stringBuffer.append(O000000o[i3 >>> 2]);
                    stringBuffer.append(O000000o[(b & 3) << 4]);
                    str = "==";
                } else {
                    int i4 = i + 2;
                    byte b2 = bArr[i2];
                    if (i4 == length) {
                        stringBuffer.append(O000000o[i3 >>> 2]);
                        stringBuffer.append(O000000o[((b & 3) << 4) | ((b2 & 240) >>> 4)]);
                        stringBuffer.append(O000000o[(b2 & 15) << 2]);
                        str = "=";
                    } else {
                        i += 3;
                        byte b3 = bArr[i4];
                        stringBuffer.append(O000000o[i3 >>> 2]);
                        stringBuffer.append(O000000o[((b & 3) << 4) | ((b2 & 240) >>> 4)]);
                        stringBuffer.append(O000000o[((b2 & 15) << 2) | ((b3 & 192) >>> 6)]);
                        stringBuffer.append(O000000o[b3 & InterfaceC5106c.f17082c]);
                    }
                }
                stringBuffer.append(str);
                break;
            }
            return stringBuffer.toString();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
    
        if (r2 == (-1)) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007a, code lost:
    
        r1.write(r2 | ((r5 & 3) << 6));
        r2 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] O00000Oo(String str) {
        int i;
        byte b;
        int i2;
        byte b2;
        int i3;
        byte b3;
        try {
            byte[] bytes = str.getBytes();
            int length = bytes.length;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
            int i4 = 0;
            while (i4 < length) {
                while (true) {
                    i = i4 + 1;
                    b = O00000Oo[bytes[i4]];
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
                    b2 = O00000Oo[bytes[i]];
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
                    if (b4 != 61) {
                        b3 = O00000Oo[b4];
                        if (i3 >= length || b3 != -1) {
                            break;
                        }
                        i2 = i3;
                    } else {
                        return byteArrayOutputStream.toByteArray();
                    }
                }
                if (b3 == -1) {
                    break;
                }
                byteArrayOutputStream.write(((b2 & 15) << 4) | ((b3 & 60) >>> 2));
                while (true) {
                    int i5 = i3 + 1;
                    byte b5 = bytes[i3];
                    if (b5 != 61) {
                        byte b6 = O00000Oo[b5];
                        if (i5 >= length || b6 != -1) {
                            break;
                        }
                        i3 = i5;
                    } else {
                        return byteArrayOutputStream.toByteArray();
                    }
                }
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }
}
