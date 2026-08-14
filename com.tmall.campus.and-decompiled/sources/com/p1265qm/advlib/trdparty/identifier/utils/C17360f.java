package com.p1265qm.advlib.trdparty.identifier.utils;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.p1590io.encoding.Base64;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.f */
/* JADX INFO: loaded from: classes6.dex */
public class C17360f {

    /* JADX INFO: renamed from: a */
    private static final byte[] f64511a = {0, -43, ByteCompanionObject.MAX_VALUE, -86, -2, 43, -127, 84, 41, -4, 86, -125, -41, 2, -88, 125, 82, -121, 45, -8, -84, 121, -45, 6, 123, -82, 4, -47, -123, 80, -6, 47, -92, 113, -37, 14, 90, -113, 37, -16, -115, 88, -14, 39, 115, -90, 12, -39, -10, 35, -119, 92, 8, -35, 119, -94, -33, 10, -96, 117, 33, -12, 94, -117, -99, 72, -30, 55, 99, -74, 28, -55, -76, 97, -53, 30, 74, -97, 53, -32, -49, 26, -80, 101, DXNanoExpressionOPCode.OP_LOAD, -28, 78, -101, -26, DXNanoExpressionOPCode.MAX_COUNT, -103, 76, 24, -51, 103, -78, 57, -20, 70, -109, -57, 18, -72, 109, 16, -59, 111, -70, -18, 59, -111, 68, 107, -66, 20, -63, -107, InterfaceC5106c.f17081b, -22, InterfaceC5106c.f17082c, 66, -105, Base64.padSymbol, -24, -68, 105, -61, 22, -17, 58, -112, 69, 17, -60, 110, -69, -58, 19, -71, 108, 56, -19, 71, -110, -67, 104, -62, 23, 67, -106, 60, -23, -108, 65, -21, 62, 106, -65, 21, -64, 75, -98, 52, -31, -75, 96, -54, 31, 98, -73, 29, -56, -100, 73, -29, 54, 25, -52, 102, -77, -25, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, -104, 77, 48, -27, 79, -102, -50, 27, -79, 100, 114, -89, 13, -40, -116, 89, -13, 38, 91, -114, 36, -15, -91, 112, -38, 15, 32, -11, 95, -118, -34, 11, -95, 116, 9, -36, 118, -93, -9, 34, -120, 93, -42, 3, -87, 124, 40, -3, 87, -126, -1, 42, -128, 85, 1, -44, 126, -85, -124, 81, -5, 46, 122, -81, 5, -48, -83, 120, -46, 7, 83, -122, 44, -7};

    /* JADX INFO: renamed from: a */
    public static String m75981a() {
        try {
            byte[] bArrM75982a = m75982a(C17369o.m76036a());
            byte[] bArr = new byte[18];
            bArr[0] = 68;
            System.arraycopy(bArrM75982a, 0, bArr, 1, 16);
            bArr[17] = (byte) m75980a(bArrM75982a, 16);
            return android.util.Base64.encodeToString(bArr, 11);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return BiddingConst.ADN_ID.OTHER;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte[] m75982a(String str) {
        int i;
        byte[] bArr = new byte[16];
        byte[] bytes = str.getBytes();
        boolean z = true;
        byte b = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            byte b2 = bytes[i3];
            if (b2 != 45) {
                if (b2 >= 48 && b2 <= 57) {
                    i = b2 - 48;
                } else if (b2 < 97 || b2 > 102) {
                    if (b2 >= 65 && b2 <= 70) {
                        i = b2 - 55;
                    }
                    if (z) {
                        bArr[i2] = (byte) (b2 + b);
                        i2++;
                    } else {
                        b = (byte) (b2 << 4);
                    }
                    z = !z;
                } else {
                    i = b2 - 87;
                }
                b2 = (byte) i;
                if (z) {
                }
                z = !z;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    private static int m75980a(byte[] bArr, int i) {
        byte b = 0;
        for (int i2 = 0; i2 < i; i2++) {
            b = f64511a[(b ^ bArr[i2]) & 255];
        }
        return b;
    }
}
