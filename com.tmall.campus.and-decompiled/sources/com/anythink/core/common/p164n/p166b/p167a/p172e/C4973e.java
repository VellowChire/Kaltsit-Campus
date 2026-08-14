package com.anythink.core.common.p164n.p166b.p167a.p172e;

import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import java.io.IOException;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4973e {

    /* JADX INFO: renamed from: b */
    static final int f15796b = 16384;

    /* JADX INFO: renamed from: c */
    static final byte f15797c = 0;

    /* JADX INFO: renamed from: d */
    static final byte f15798d = 1;

    /* JADX INFO: renamed from: e */
    static final byte f15799e = 2;

    /* JADX INFO: renamed from: f */
    static final byte f15800f = 3;

    /* JADX INFO: renamed from: g */
    static final byte f15801g = 4;

    /* JADX INFO: renamed from: h */
    static final byte f15802h = 5;

    /* JADX INFO: renamed from: i */
    static final byte f15803i = 6;

    /* JADX INFO: renamed from: j */
    static final byte f15804j = 7;

    /* JADX INFO: renamed from: k */
    static final byte f15805k = 8;

    /* JADX INFO: renamed from: l */
    static final byte f15806l = 9;

    /* JADX INFO: renamed from: m */
    static final byte f15807m = 0;

    /* JADX INFO: renamed from: n */
    static final byte f15808n = 1;

    /* JADX INFO: renamed from: o */
    static final byte f15809o = 1;

    /* JADX INFO: renamed from: p */
    static final byte f15810p = 4;

    /* JADX INFO: renamed from: q */
    static final byte f15811q = 4;

    /* JADX INFO: renamed from: r */
    static final byte f15812r = 8;

    /* JADX INFO: renamed from: s */
    static final byte f15813s = 32;

    /* JADX INFO: renamed from: t */
    static final byte f15814t = 32;

    /* JADX INFO: renamed from: a */
    static final C5040f f15795a = C5040f.m13154a("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: w */
    private static final String[] f15817w = {SecureSignatureDefine.SG_KEY_SIGN_DATA, "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: u */
    static final String[] f15815u = new String[64];

    /* JADX INFO: renamed from: v */
    static final String[] f15816v = new String[256];

    static {
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = f15816v;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = C4955c.m12074a("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = f15815u;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i3 = 0; i3 <= 0; i3++) {
            int i4 = iArr[i3];
            String[] strArr3 = f15815u;
            strArr3[i4 | 8] = strArr3[i4] + "|PADDED";
        }
        String[] strArr4 = f15815u;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = iArr2[i5];
            for (int i7 = 0; i7 <= 0; i7++) {
                int i8 = iArr[i7];
                String[] strArr5 = f15815u;
                int i9 = i8 | i6;
                strArr5[i9] = strArr5[i8] + '|' + strArr5[i6];
                strArr5[i9 | 8] = strArr5[i8] + '|' + strArr5[i6] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr6 = f15815u;
            if (i >= strArr6.length) {
                return;
            }
            if (strArr6[i] == null) {
                strArr6[i] = f15816v[i];
            }
            i++;
        }
    }

    private C4973e() {
    }

    /* JADX INFO: renamed from: a */
    public static IllegalArgumentException m12226a(String str, Object... objArr) {
        throw new IllegalArgumentException(C4955c.m12074a(str, objArr));
    }

    /* JADX INFO: renamed from: b */
    public static IOException m12229b(String str, Object... objArr) throws IOException {
        throw new IOException(C4955c.m12074a(str, objArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m12228a(boolean z, int i, int i2, byte b, byte b2) {
        String strReplace;
        String[] strArr = f15817w;
        String strM12074a = b < strArr.length ? strArr[b] : C4955c.m12074a("0x%02x", Byte.valueOf(b));
        if (b2 == 0) {
            strReplace = "";
        } else if (b == 2 || b == 3) {
            strReplace = f15816v[b2];
        } else if (b == 4 || b == 6) {
            strReplace = b2 == 1 ? "ACK" : f15816v[b2];
        } else if (b != 7 && b != 8) {
            String[] strArr2 = f15815u;
            String str = b2 < strArr2.length ? strArr2[b2] : f15816v[b2];
            if (b == 5 && (b2 & 4) != 0) {
                strReplace = str.replace("HEADERS", "PUSH_PROMISE");
            } else {
                strReplace = (b != 0 || (b2 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
            }
        }
        Object[] objArr = new Object[5];
        objArr[0] = z ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(i2);
        objArr[3] = strM12074a;
        objArr[4] = strReplace;
        return C4955c.m12074a("%s 0x%08x %5d %-13s %s", objArr);
    }

    /* JADX INFO: renamed from: a */
    private static String m12227a(byte b, byte b2) {
        if (b2 == 0) {
            return "";
        }
        if (b != 2 && b != 3) {
            if (b == 4 || b == 6) {
                return b2 == 1 ? "ACK" : f15816v[b2];
            }
            if (b != 7 && b != 8) {
                String[] strArr = f15815u;
                String str = b2 < strArr.length ? strArr[b2] : f15816v[b2];
                if (b != 5 || (b2 & 4) == 0) {
                    return (b != 0 || (b2 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
            }
        }
        return f15816v[b2];
    }
}
