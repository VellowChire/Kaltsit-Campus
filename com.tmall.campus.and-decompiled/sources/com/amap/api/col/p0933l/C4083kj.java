package com.amap.api.col.p0933l;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;

/* JADX INFO: renamed from: com.amap.api.col.3l.kj */
/* JADX INFO: compiled from: AmapCellCdma.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4083kj extends AbstractC4082ki implements Serializable {

    /* JADX INFO: renamed from: j */
    public int f7595j;

    /* JADX INFO: renamed from: k */
    public int f7596k;

    /* JADX INFO: renamed from: l */
    public int f7597l;

    /* JADX INFO: renamed from: m */
    public int f7598m;

    /* JADX INFO: renamed from: n */
    public int f7599n;

    public C4083kj() {
        this.f7595j = 0;
        this.f7596k = 0;
        this.f7597l = 0;
    }

    public C4083kj(boolean z, boolean z2) {
        super(z, z2);
        this.f7595j = 0;
        this.f7596k = 0;
        this.f7597l = 0;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4082ki
    /* JADX INFO: renamed from: a */
    public final AbstractC4082ki clone() {
        C4083kj c4083kj = new C4083kj(this.f7593h, this.f7594i);
        c4083kj.m5371a(this);
        c4083kj.f7595j = this.f7595j;
        c4083kj.f7596k = this.f7596k;
        c4083kj.f7597l = this.f7597l;
        c4083kj.f7598m = this.f7598m;
        c4083kj.f7599n = this.f7599n;
        return c4083kj;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4082ki
    public final String toString() {
        return "AmapCellCdma{sid=" + this.f7595j + ", nid=" + this.f7596k + ", bid=" + this.f7597l + ", latitude=" + this.f7598m + ", longitude=" + this.f7599n + ", mcc='" + this.f7586a + DinamicTokenizer.TokenSQ + ", mnc='" + this.f7587b + DinamicTokenizer.TokenSQ + ", signalStrength=" + this.f7588c + ", asuLevel=" + this.f7589d + ", lastUpdateSystemMills=" + this.f7590e + ", lastUpdateUtcMills=" + this.f7591f + ", age=" + this.f7592g + ", main=" + this.f7593h + ", newApi=" + this.f7594i + DinamicTokenizer.TokenRBR;
    }
}
