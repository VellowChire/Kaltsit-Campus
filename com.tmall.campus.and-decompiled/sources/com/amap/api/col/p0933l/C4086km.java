package com.amap.api.col.p0933l;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;

/* JADX INFO: renamed from: com.amap.api.col.3l.km */
/* JADX INFO: compiled from: AmapCellWcdma.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4086km extends AbstractC4082ki implements Serializable {

    /* JADX INFO: renamed from: j */
    public int f7611j;

    /* JADX INFO: renamed from: k */
    public int f7612k;

    /* JADX INFO: renamed from: l */
    public int f7613l;

    /* JADX INFO: renamed from: m */
    public int f7614m;

    public C4086km() {
        this.f7611j = 0;
        this.f7612k = 0;
        this.f7613l = Integer.MAX_VALUE;
        this.f7614m = Integer.MAX_VALUE;
    }

    public C4086km(boolean z, boolean z2) {
        super(z, z2);
        this.f7611j = 0;
        this.f7612k = 0;
        this.f7613l = Integer.MAX_VALUE;
        this.f7614m = Integer.MAX_VALUE;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4082ki
    /* JADX INFO: renamed from: a */
    public final AbstractC4082ki clone() {
        C4086km c4086km = new C4086km(this.f7593h, this.f7594i);
        c4086km.m5371a(this);
        c4086km.f7611j = this.f7611j;
        c4086km.f7612k = this.f7612k;
        c4086km.f7613l = this.f7613l;
        c4086km.f7614m = this.f7614m;
        return c4086km;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4082ki
    public final String toString() {
        return "AmapCellWcdma{lac=" + this.f7611j + ", cid=" + this.f7612k + ", psc=" + this.f7613l + ", uarfcn=" + this.f7614m + ", mcc='" + this.f7586a + DinamicTokenizer.TokenSQ + ", mnc='" + this.f7587b + DinamicTokenizer.TokenSQ + ", signalStrength=" + this.f7588c + ", asuLevel=" + this.f7589d + ", lastUpdateSystemMills=" + this.f7590e + ", lastUpdateUtcMills=" + this.f7591f + ", age=" + this.f7592g + ", main=" + this.f7593h + ", newApi=" + this.f7594i + DinamicTokenizer.TokenRBR;
    }
}
