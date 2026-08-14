package com.anythink.core.common.p164n.p166b.p167a.p172e;

import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p179c.C5040f;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4971c {

    /* JADX INFO: renamed from: b */
    public static final String f15756b = ":status";

    /* JADX INFO: renamed from: c */
    public static final String f15757c = ":method";

    /* JADX INFO: renamed from: d */
    public static final String f15758d = ":path";

    /* JADX INFO: renamed from: e */
    public static final String f15759e = ":scheme";

    /* JADX INFO: renamed from: f */
    public static final String f15760f = ":authority";

    /* JADX INFO: renamed from: l */
    public final C5040f f15766l;

    /* JADX INFO: renamed from: m */
    public final C5040f f15767m;

    /* JADX INFO: renamed from: n */
    final int f15768n;

    /* JADX INFO: renamed from: a */
    public static final C5040f f15755a = C5040f.m13154a(SymbolExpUtil.SYMBOL_COLON);

    /* JADX INFO: renamed from: g */
    public static final C5040f f15761g = C5040f.m13154a(":status");

    /* JADX INFO: renamed from: h */
    public static final C5040f f15762h = C5040f.m13154a(":method");

    /* JADX INFO: renamed from: i */
    public static final C5040f f15763i = C5040f.m13154a(":path");

    /* JADX INFO: renamed from: j */
    public static final C5040f f15764j = C5040f.m13154a(":scheme");

    /* JADX INFO: renamed from: k */
    public static final C5040f f15765k = C5040f.m13154a(":authority");

    public C4971c(String str, String str2) {
        this(C5040f.m13154a(str), C5040f.m13154a(str2));
    }

    public C4971c(C5040f c5040f, String str) {
        this(c5040f, C5040f.m13154a(str));
    }

    public C4971c(C5040f c5040f, C5040f c5040f2) {
        this.f15766l = c5040f;
        this.f15767m = c5040f2;
        this.f15768n = c5040f.mo13199j() + 32 + c5040f2.mo13199j();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4971c) {
            C4971c c4971c = (C4971c) obj;
            if (this.f15766l.equals(c4971c.f15766l) && this.f15767m.equals(c4971c.f15767m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f15766l.hashCode() + 527) * 31) + this.f15767m.hashCode();
    }

    public final String toString() {
        return C4955c.m12074a("%s: %s", this.f15766l.mo13181a(), this.f15767m.mo13181a());
    }
}
