package com.varbto.internal;

import android.text.TextUtils;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import kotlin.p1590io.encoding.Base64;

/* JADX INFO: renamed from: com.varbto.internal.d */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC23960d {

    /* JADX INFO: renamed from: a */
    public static final byte[] f75518a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, InterfaceC5106c.f17082c, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, -1, -1, -1, -1, -1};

    static {
        new HashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r5 != (-1)) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0078, code lost:
    
        r2.write(((r4 & 15) << 4) | ((r5 & 60) >>> 2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0084, code lost:
    
        r4 = r3 + 1;
        r3 = r10[r3] & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008a, code lost:
    
        if (r3 != 61) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008c, code lost:
    
        r10 = r2.toByteArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0091, code lost:
    
        r9 = com.varbto.internal.AbstractC23960d.f75518a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0093, code lost:
    
        if (r3 >= 128) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0095, code lost:
    
        r3 = r9[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
    
        r3 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0099, code lost:
    
        if (r4 >= r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009b, code lost:
    
        if (r3 == (-1)) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009e, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a0, code lost:
    
        if (r3 != (-1)) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
    
        r2.write(r3 | ((r5 & 3) << 6));
        r3 = r4;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m83321a(String str) {
        byte[] byteArray;
        int i;
        byte b;
        int i2;
        byte b2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        int i3 = 0;
        loop0: while (i3 < length) {
            while (true) {
                i = i3 + 1;
                int i4 = bytes[i3] & 255;
                b = i4 < 128 ? f75518a[i4] : (byte) -1;
                if (i >= length || b != -1) {
                    break;
                }
                i3 = i;
            }
            if (b == -1) {
                break;
            }
            while (true) {
                i2 = i + 1;
                int i5 = bytes[i] & 255;
                b2 = i5 < 128 ? f75518a[i5] : (byte) -1;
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
                int i6 = i2 + 1;
                int i7 = bytes[i2] & 255;
                if (i7 == 61) {
                    byteArray = byteArrayOutputStream.toByteArray();
                    break loop0;
                }
                byte b3 = i7 < 128 ? f75518a[i7] : (byte) -1;
                if (i6 >= length || b3 != -1) {
                    break;
                }
                i2 = i6;
            }
        }
        byteArray = byteArrayOutputStream.toByteArray();
        return new String(byteArray);
    }
}
