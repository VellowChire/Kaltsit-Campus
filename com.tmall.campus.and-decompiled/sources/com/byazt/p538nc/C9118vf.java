package com.byazt.p538nc;

import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.nc.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, 16})
public class C9118vf {

    /* JADX INFO: renamed from: a */
    public String f40433a;

    /* JADX INFO: renamed from: dt */
    public String f40434dt;

    /* JADX INFO: renamed from: t */
    public long f40435t;

    /* JADX INFO: renamed from: vf */
    public String f40436vf;

    public C9118vf(String str, String str2, long j) {
        this(str, str2, j, null);
    }

    public C9118vf(String str, String str2, long j, String str3) {
        this.f40436vf = str2;
        this.f40433a = str;
        this.f40435t = j;
        this.f40434dt = str3;
    }

    /* JADX INFO: renamed from: vf */
    public long m42823vf() {
        return this.f40435t;
    }

    /* JADX INFO: renamed from: a */
    public String m42822a() {
        return this.f40434dt;
    }

    public String toString() {
        return "AdnLoadFailShowBean{slotId='" + this.f40436vf + DinamicTokenizer.TokenSQ + ", adnName='" + this.f40433a + DinamicTokenizer.TokenSQ + ", effectiveTime=" + this.f40435t + DinamicTokenizer.TokenRBR;
    }
}
