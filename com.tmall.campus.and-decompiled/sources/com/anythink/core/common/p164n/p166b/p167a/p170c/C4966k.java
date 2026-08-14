package com.anythink.core.common.p164n.p166b.p167a.p170c;

import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.EnumC5000ab;
import java.net.ProtocolException;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.c.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C4966k {

    /* JADX INFO: renamed from: a */
    public static final int f15703a = 307;

    /* JADX INFO: renamed from: b */
    public static final int f15704b = 308;

    /* JADX INFO: renamed from: c */
    public static final int f15705c = 100;

    /* JADX INFO: renamed from: d */
    public final EnumC5000ab f15706d;

    /* JADX INFO: renamed from: e */
    public final int f15707e;

    /* JADX INFO: renamed from: f */
    public final String f15708f;

    public C4966k(EnumC5000ab enumC5000ab, int i, String str) {
        this.f15706d = enumC5000ab;
        this.f15707e = i;
        this.f15708f = str;
    }

    /* JADX INFO: renamed from: a */
    private static C4966k m12169a(C5004af c5004af) {
        return new C4966k(c5004af.m12566b(), c5004af.m12567c(), c5004af.m12568d());
    }

    /* JADX INFO: renamed from: a */
    public static C4966k m12170a(String str) throws ProtocolException {
        EnumC5000ab enumC5000ab;
        int i;
        String strSubstring;
        if (str.startsWith("HTTP/1.")) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt == 0) {
                enumC5000ab = EnumC5000ab.HTTP_1_0;
            } else if (iCharAt == 1) {
                enumC5000ab = EnumC5000ab.HTTP_1_1;
            } else {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        } else if (str.startsWith("ICY ")) {
            enumC5000ab = EnumC5000ab.HTTP_1_0;
            i = 4;
        } else {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i + 4);
            }
            return new C4966k(enumC5000ab, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f15706d == EnumC5000ab.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f15707e);
        if (this.f15708f != null) {
            sb.append(' ');
            sb.append(this.f15708f);
        }
        return sb.toString();
    }
}
