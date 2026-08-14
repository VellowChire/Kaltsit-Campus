package com.amap.api.col.p0933l;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;

/* JADX INFO: renamed from: com.amap.api.col.3l.kk */
/* JADX INFO: compiled from: AmapCellGsm.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4084kk extends AbstractC4082ki implements Serializable {

    /* JADX INFO: renamed from: j */
    public int f7600j;

    /* JADX INFO: renamed from: k */
    public int f7601k;

    /* JADX INFO: renamed from: l */
    public int f7602l;

    /* JADX INFO: renamed from: m */
    public int f7603m;

    /* JADX INFO: renamed from: n */
    public int f7604n;

    /* JADX INFO: renamed from: o */
    public int f7605o;

    public C4084kk() {
        this.f7600j = 0;
        this.f7601k = 0;
        this.f7602l = Integer.MAX_VALUE;
        this.f7603m = Integer.MAX_VALUE;
        this.f7604n = Integer.MAX_VALUE;
        this.f7605o = Integer.MAX_VALUE;
    }

    public C4084kk(boolean z, boolean z2) {
        super(z, z2);
        this.f7600j = 0;
        this.f7601k = 0;
        this.f7602l = Integer.MAX_VALUE;
        this.f7603m = Integer.MAX_VALUE;
        this.f7604n = Integer.MAX_VALUE;
        this.f7605o = Integer.MAX_VALUE;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4082ki
    /* JADX INFO: renamed from: a */
    public final AbstractC4082ki clone() {
        C4084kk c4084kk = new C4084kk(this.f7593h, this.f7594i);
        c4084kk.m5371a(this);
        c4084kk.f7600j = this.f7600j;
        c4084kk.f7601k = this.f7601k;
        c4084kk.f7602l = this.f7602l;
        c4084kk.f7603m = this.f7603m;
        c4084kk.f7604n = this.f7604n;
        c4084kk.f7605o = this.f7605o;
        return c4084kk;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4082ki
    public final String toString() {
        return "AmapCellGsm{lac=" + this.f7600j + ", cid=" + this.f7601k + ", psc=" + this.f7602l + ", arfcn=" + this.f7603m + ", bsic=" + this.f7604n + ", timingAdvance=" + this.f7605o + ", mcc='" + this.f7586a + DinamicTokenizer.TokenSQ + ", mnc='" + this.f7587b + DinamicTokenizer.TokenSQ + ", signalStrength=" + this.f7588c + ", asuLevel=" + this.f7589d + ", lastUpdateSystemMills=" + this.f7590e + ", lastUpdateUtcMills=" + this.f7591f + ", age=" + this.f7592g + ", main=" + this.f7593h + ", newApi=" + this.f7594i + DinamicTokenizer.TokenRBR;
    }
}
