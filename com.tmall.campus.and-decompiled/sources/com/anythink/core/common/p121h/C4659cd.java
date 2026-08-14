package com.anythink.core.common.p121h;

import android.os.SystemClock;
import com.anythink.core.basead.adx.api.ATAdxSetting;
import com.anythink.core.common.p115b.C4541e;
import com.anythink.core.p215e.C5273l;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.anythink.core.common.h.cd */
/* JADX INFO: loaded from: classes2.dex */
public final class C4659cd {

    /* JADX INFO: renamed from: a */
    private final String f13170a = C4659cd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private C5273l f13171b;

    /* JADX INFO: renamed from: c */
    private C4619ar f13172c;

    /* JADX INFO: renamed from: d */
    private boolean f13173d;

    /* JADX INFO: renamed from: e */
    private long f13174e;

    /* JADX INFO: renamed from: f */
    private boolean f13175f;

    /* JADX INFO: renamed from: g */
    private int f13176g;

    /* JADX INFO: renamed from: h */
    private int f13177h;

    /* JADX INFO: renamed from: i */
    private int f13178i;

    /* JADX INFO: renamed from: j */
    private long f13179j;

    /* JADX INFO: renamed from: k */
    private int f13180k;

    /* JADX INFO: renamed from: l */
    private long f13181l;

    public C4659cd(C4619ar c4619ar, C5273l c5273l) {
        int i = c4619ar.f12584c;
        this.f13172c = c4619ar;
        this.f13171b = c5273l;
        boolean z = false;
        this.f13173d = (ATAdxSetting.getInstance().isAdxNetworkMode(c5273l.m15725i()) || c5273l.m15604F() != 1 || i == 8 || i == 16) ? false : true;
        this.f13174e = c5273l.m15734r();
        if (c5273l.m15732p() != 1 && c5273l.m15604F() == 1) {
            z = true;
        }
        this.f13175f = z;
        this.f13176g = i == 9 ? c5273l.m15730n() : c5273l.m15605G();
        this.f13177h = i == 9 ? c5273l.m15731o() : c5273l.m15672as();
        this.f13178i = c5273l.m15719c();
        this.f13179j = c5273l.m15625a();
        this.f13180k = c5273l.m15680b();
        this.f13181l = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final C5273l m9907a() {
        return this.f13171b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9908b() {
        return C4541e.m7979c(this.f13171b, this.f13173d);
    }

    /* JADX INFO: renamed from: c */
    public final long m9909c() {
        return this.f13174e;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9910d() {
        return C4541e.m7979c(this.f13171b, this.f13175f);
    }

    /* JADX INFO: renamed from: e */
    public final int m9911e() {
        return this.f13176g;
    }

    /* JADX INFO: renamed from: f */
    public final int m9912f() {
        return C4541e.m7974a(this.f13171b, this.f13177h);
    }

    /* JADX INFO: renamed from: g */
    public final int m9913g() {
        return this.f13171b.m15635aE();
    }

    /* JADX INFO: renamed from: q */
    private long m9904q() {
        return this.f13171b.m15609K();
    }

    /* JADX INFO: renamed from: h */
    public final long m9914h() {
        return this.f13171b.m15663aj();
    }

    /* JADX INFO: renamed from: i */
    public final long m9915i() {
        C4619ar c4619ar = this.f13172c;
        if (c4619ar.f12591j) {
            long j = this.f13181l;
            if (j >= 0) {
                return j;
            }
            long jElapsedRealtime = (((long) c4619ar.f12589h) - (SystemClock.elapsedRealtime() - this.f13172c.f12592k)) - 100;
            this.f13181l = jElapsedRealtime;
            if (jElapsedRealtime < 0) {
                this.f13181l = 0L;
            }
            return this.f13181l;
        }
        return this.f13171b.m15607I();
    }

    /* JADX INFO: renamed from: j */
    public final int m9916j() {
        return this.f13171b.m15741y();
    }

    /* JADX INFO: renamed from: k */
    public final long m9917k() {
        return this.f13171b.m15624Z();
    }

    /* JADX INFO: renamed from: l */
    public final long m9918l() {
        return this.f13171b.m15620V();
    }

    /* JADX INFO: renamed from: m */
    public final long m9919m() {
        return this.f13171b.m15664ak();
    }

    /* JADX INFO: renamed from: n */
    public final long m9920n() {
        return this.f13171b.m15614P();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m9921o() {
        C5273l c5273l = this.f13171b;
        return c5273l != null && c5273l.m15652aV() == 1;
    }

    public final String toString() {
        return "WaterfallSetting{canLoadFailRetry=" + this.f13173d + ", loadFailRetryDelayTime=" + this.f13174e + ", cannBiddingFailRetry=" + this.f13175f + ", requestType=" + this.f13176g + ", requestNum=" + this.f13177h + ", cacheNum:" + this.f13171b.m15635aE() + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: p */
    public final int m9922p() {
        return this.f13178i;
    }

    /* JADX INFO: renamed from: r */
    private long m9905r() {
        return this.f13179j;
    }

    /* JADX INFO: renamed from: s */
    private long m9906s() {
        return this.f13180k;
    }
}
