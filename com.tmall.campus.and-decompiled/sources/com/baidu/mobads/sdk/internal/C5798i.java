package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.i */
/* JADX INFO: loaded from: classes2.dex */
public class C5798i {

    /* JADX INFO: renamed from: a */
    private static final byte[] f21637a = {48, 75, 97, 106, 68, 55, 65, 90, 99, 70, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 81, 110, 80, 114, 53, 102, 119, 105, 72, 82, 78, 121, 103, 109, 117, 112, 85, 84, 73, 88, 120, 54, 57, 66, 87, 98, 45, 104, 77, 67, 71, 74, 111, 95, 86, 56, 69, 115, 107, 122, DXNanoExpressionOPCode.OP_LOAD, 89, 100, 118, 76, DXNanoExpressionOPCode.MAX_COUNT, 52, 108, 101, 116, 113, 83, 79};

    /* JADX INFO: renamed from: b */
    private static final byte[] f21638b = new byte[128];

    static {
        int i = 0;
        while (true) {
            byte[] bArr = f21637a;
            if (i >= bArr.length) {
                return;
            }
            f21638b[bArr[i]] = (byte) i;
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m18563a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (int length = str.getBytes().length % 3; length > 0 && length < 3; length++) {
            str = str + "$";
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[(bytes.length / 3) * 4];
        int i = 0;
        int i2 = 0;
        while (i < bytes.length) {
            byte[] bArr2 = f21637a;
            bArr[i2] = bArr2[(bytes[i] & 252) >> 2];
            int i3 = i + 1;
            bArr[i2 + 1] = bArr2[((bytes[i] & 3) << 4) + ((bytes[i3] & 240) >> 4)];
            int i4 = (bytes[i3] & 15) << 2;
            int i5 = i + 2;
            bArr[i2 + 2] = bArr2[i4 + ((bytes[i5] & 192) >> 6)];
            bArr[i2 + 3] = bArr2[bytes[i5] & InterfaceC5106c.f17082c];
            i += 3;
            i2 += 4;
        }
        return new String(bArr);
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m18561c(String str) {
        byte[] bArr;
        if (m18562d(str) || str == null || str.length() < 4) {
            return null;
        }
        if (str.charAt(str.length() - 2) == '$') {
            bArr = new byte[(((str.length() / 4) - 1) * 3) + 1];
        } else if (str.charAt(str.length() - 1) == '$') {
            bArr = new byte[(((str.length() / 4) - 1) * 3) + 2];
        } else {
            bArr = new byte[(str.length() / 4) * 3];
        }
        int i = 0;
        int i2 = 0;
        while (i < str.length() - 4) {
            byte[] bArr2 = f21638b;
            byte b = bArr2[str.charAt(i)];
            byte b2 = bArr2[str.charAt(i + 1)];
            byte b3 = bArr2[str.charAt(i + 2)];
            byte b4 = bArr2[str.charAt(i + 3)];
            bArr[i2] = (byte) ((b << 2) | (b2 >> 4));
            bArr[i2 + 1] = (byte) ((b2 << 4) | (b3 >> 2));
            bArr[i2 + 2] = (byte) (b4 | (b3 << 6));
            i += 4;
            i2 += 3;
        }
        if (str.charAt(str.length() - 2) == '$') {
            byte[] bArr3 = f21638b;
            bArr[bArr.length - 1] = (byte) ((bArr3[str.charAt(str.length() - 3)] >> 4) | (bArr3[str.charAt(str.length() - 4)] << 2));
        } else if (str.charAt(str.length() - 1) == '$') {
            byte[] bArr4 = f21638b;
            byte b5 = bArr4[str.charAt(str.length() - 4)];
            byte b6 = bArr4[str.charAt(str.length() - 3)];
            byte b7 = bArr4[str.charAt(str.length() - 2)];
            bArr[bArr.length - 2] = (byte) ((b5 << 2) | (b6 >> 4));
            bArr[bArr.length - 1] = (byte) ((b7 >> 2) | (b6 << 4));
        } else {
            byte[] bArr5 = f21638b;
            byte b8 = bArr5[str.charAt(str.length() - 4)];
            byte b9 = bArr5[str.charAt(str.length() - 3)];
            byte b10 = bArr5[str.charAt(str.length() - 2)];
            byte b11 = bArr5[str.charAt(str.length() - 1)];
            bArr[bArr.length - 3] = (byte) ((b8 << 2) | (b9 >> 4));
            bArr[bArr.length - 2] = (byte) ((b9 << 4) | (b10 >> 2));
            bArr[bArr.length - 1] = (byte) (b11 | (b10 << 6));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static String m18560b(String str) {
        if (str == null || str.length() < 4) {
            return null;
        }
        try {
            String str2 = new String(m18561c(str));
            while (str2.endsWith("$")) {
                str2 = str2.substring(0, str2.length() - 1);
            }
            return str2;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m18562d(String str) {
        if (str == null) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!m18559a((byte) str.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m18559a(byte b) {
        if (b == 36) {
            return true;
        }
        return b >= 0 && b < 128 && f21638b[b] != -1;
    }
}
