package p007cj.mobile.p013jt.common.cryptor;

import android.text.TextUtils;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;

/* JADX INFO: renamed from: cj.mobile.jt.common.cryptor.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2148d {

    /* JADX INFO: renamed from: a */
    public static final byte[] f3011a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: b */
    public static final byte[] f3012b = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: c */
    public static final byte[] f3013c = new byte[128];

    static {
        int i = 0;
        while (true) {
            byte[] bArr = f3013c;
            if (i >= bArr.length) {
                break;
            }
            bArr[i] = -1;
            i++;
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            f3013c[i2] = (byte) (i2 - 65);
        }
        for (int i3 = 97; i3 <= 122; i3++) {
            f3013c[i3] = (byte) (i3 - 71);
        }
        for (int i4 = 48; i4 <= 57; i4++) {
            f3013c[i4] = (byte) (i4 + 4);
        }
        byte[] bArr2 = f3013c;
        bArr2[43] = 62;
        bArr2[47] = InterfaceC5106c.f17082c;
        bArr2[45] = 62;
        bArr2[95] = InterfaceC5106c.f17082c;
    }

    /* JADX INFO: renamed from: a */
    public static String m1315a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return new String(AbstractC2146b.m1313a(str));
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m1316b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return new C2147c(false, true).m1314a(str.getBytes());
        } catch (Exception unused) {
            return "";
        }
    }
}
