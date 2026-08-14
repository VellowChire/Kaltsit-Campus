package com.anythink.core.common.p164n.p166b.p167a.p178k;

import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5040f;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.k.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4996b {

    /* JADX INFO: renamed from: a */
    static final String f16059a = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";

    /* JADX INFO: renamed from: b */
    static final int f16060b = 128;

    /* JADX INFO: renamed from: c */
    static final int f16061c = 64;

    /* JADX INFO: renamed from: d */
    static final int f16062d = 32;

    /* JADX INFO: renamed from: e */
    static final int f16063e = 16;

    /* JADX INFO: renamed from: f */
    static final int f16064f = 15;

    /* JADX INFO: renamed from: g */
    static final int f16065g = 8;

    /* JADX INFO: renamed from: h */
    static final int f16066h = 128;

    /* JADX INFO: renamed from: i */
    static final int f16067i = 127;

    /* JADX INFO: renamed from: j */
    static final int f16068j = 0;

    /* JADX INFO: renamed from: k */
    static final int f16069k = 1;

    /* JADX INFO: renamed from: l */
    static final int f16070l = 2;

    /* JADX INFO: renamed from: m */
    static final int f16071m = 8;

    /* JADX INFO: renamed from: n */
    static final int f16072n = 9;

    /* JADX INFO: renamed from: o */
    static final int f16073o = 10;

    /* JADX INFO: renamed from: p */
    static final long f16074p = 125;

    /* JADX INFO: renamed from: q */
    static final long f16075q = 123;

    /* JADX INFO: renamed from: r */
    static final int f16076r = 126;

    /* JADX INFO: renamed from: s */
    static final long f16077s = 65535;

    /* JADX INFO: renamed from: t */
    static final int f16078t = 127;

    /* JADX INFO: renamed from: u */
    static final int f16079u = 1001;

    /* JADX INFO: renamed from: v */
    static final int f16080v = 1005;

    /* JADX INFO: renamed from: a */
    public static void m12480a(C5037c.a aVar, byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = aVar.f16586d;
            int i2 = aVar.f16587e;
            int i3 = aVar.f16588f;
            while (i2 < i3) {
                int i4 = i % length;
                bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                i2++;
                i = i4 + 1;
            }
        } while (aVar.m13149a() != -1);
    }

    /* JADX INFO: renamed from: a */
    public static String m12478a(int i) {
        if (i < 1000 || i >= 5000) {
            return "Code must be in range [1000,5000): ".concat(String.valueOf(i));
        }
        if ((i < 1004 || i > 1006) && (i < 1012 || i > 2999)) {
            return null;
        }
        return "Code " + i + " is reserved and may not be used.";
    }

    /* JADX INFO: renamed from: b */
    public static void m12481b(int i) {
        String strM12478a = m12478a(i);
        if (strM12478a != null) {
            throw new IllegalArgumentException(strM12478a);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m12479a(String str) {
        return C5040f.m13154a(str + f16059a).mo13193d().mo13190b();
    }

    private C4996b() {
        throw new AssertionError("No instances.");
    }
}
