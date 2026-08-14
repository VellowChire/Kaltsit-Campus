package com.anythink.core.common.p121h;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.h.al */
/* JADX INFO: loaded from: classes2.dex */
public final class C4613al {

    /* JADX INFO: renamed from: a */
    private String f12533a;

    /* JADX INFO: renamed from: b */
    private String f12534b;

    /* JADX INFO: renamed from: c */
    private String f12535c;

    /* JADX INFO: renamed from: d */
    private String f12536d;

    /* JADX INFO: renamed from: e */
    private int f12537e;

    /* JADX INFO: renamed from: f */
    private long f12538f;

    /* JADX INFO: renamed from: g */
    private long f12539g;

    /* JADX INFO: renamed from: h */
    private int f12540h;

    /* JADX INFO: renamed from: i */
    private String f12541i;

    /* JADX INFO: renamed from: j */
    private String f12542j;

    /* JADX INFO: renamed from: k */
    private C4672n f12543k;

    /* JADX INFO: renamed from: l */
    private boolean f12544l;

    private C4613al() {
    }

    /* JADX INFO: renamed from: a */
    public static C4613al m9002a(C4672n c4672n, String str, String str2, int i) {
        C4613al c4613al = new C4613al();
        c4613al.f12534b = c4672n.m10150M();
        c4613al.f12536d = c4672n.m9533aP();
        c4613al.f12533a = c4672n.m9532aO();
        c4613al.f12537e = c4672n.m10173Y();
        c4613al.f12538f = System.currentTimeMillis();
        c4613al.f12540h = i;
        c4613al.f12541i = str;
        c4613al.f12542j = str2;
        c4613al.f12543k = c4672n;
        return c4613al;
    }

    /* JADX INFO: renamed from: a */
    public final String m9003a() {
        return this.f12534b;
    }

    /* JADX INFO: renamed from: b */
    public final String m9007b() {
        String str = this.f12533a;
        return str != null ? str : "";
    }

    /* JADX INFO: renamed from: c */
    public final int m9008c() {
        return this.f12537e;
    }

    /* JADX INFO: renamed from: d */
    public final int m9009d() {
        return this.f12540h;
    }

    /* JADX INFO: renamed from: e */
    public final String m9010e() {
        return this.f12541i + SymbolExpUtil.SYMBOL_COMMA + this.f12542j;
    }

    /* JADX INFO: renamed from: a */
    public final void m9004a(long j) {
        this.f12539g = j;
    }

    /* JADX INFO: renamed from: a */
    public final void m9005a(String str) {
        this.f12535c = str;
    }

    /* JADX INFO: renamed from: f */
    public final long m9011f() {
        return this.f12538f + this.f12539g;
    }

    /* JADX INFO: renamed from: g */
    public final String m9012g() {
        return this.f12536d;
    }

    /* JADX INFO: renamed from: h */
    public final String m9013h() {
        return this.f12535c;
    }

    /* JADX INFO: renamed from: i */
    public final C4672n m9014i() {
        return this.f12543k;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m9015j() {
        return this.f12544l;
    }

    /* JADX INFO: renamed from: a */
    public final void m9006a(boolean z) {
        this.f12544l = z;
    }

    public final String toString() {
        return "DynWFAdSourceRecordEntity{placementId='" + this.f12533a + DinamicTokenizer.TokenSQ + ", adSourceId='" + this.f12534b + DinamicTokenizer.TokenSQ + ", requestId='" + this.f12536d + DinamicTokenizer.TokenSQ + ", networkFirmId=" + this.f12537e + DinamicTokenizer.TokenSQ + ", recordTimeStamp=" + this.f12538f + DinamicTokenizer.TokenSQ + ", recordTimeInterval=" + this.f12539g + DinamicTokenizer.TokenSQ + ", recordTimeType=" + this.f12540h + DinamicTokenizer.TokenSQ + ", networkErrorCode='" + this.f12541i + DinamicTokenizer.TokenSQ + ", networkErrorMsg='" + this.f12542j + DinamicTokenizer.TokenSQ + ", serverErrorCode='" + this.f12535c + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
