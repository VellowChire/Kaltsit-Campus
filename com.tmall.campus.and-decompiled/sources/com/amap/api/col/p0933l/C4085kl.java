package com.amap.api.col.p0933l;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;

/* JADX INFO: renamed from: com.amap.api.col.3l.kl */
/* JADX INFO: compiled from: AmapCellLte.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4085kl extends AbstractC4082ki implements Serializable {

    /* JADX INFO: renamed from: j */
    public int f7606j;

    /* JADX INFO: renamed from: k */
    public int f7607k;

    /* JADX INFO: renamed from: l */
    public int f7608l;

    /* JADX INFO: renamed from: m */
    public int f7609m;

    /* JADX INFO: renamed from: n */
    public int f7610n;

    public C4085kl() {
        this.f7606j = 0;
        this.f7607k = 0;
        this.f7608l = Integer.MAX_VALUE;
        this.f7609m = Integer.MAX_VALUE;
        this.f7610n = Integer.MAX_VALUE;
    }

    public C4085kl(boolean z) {
        super(z, true);
        this.f7606j = 0;
        this.f7607k = 0;
        this.f7608l = Integer.MAX_VALUE;
        this.f7609m = Integer.MAX_VALUE;
        this.f7610n = Integer.MAX_VALUE;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4082ki
    /* JADX INFO: renamed from: a */
    public final AbstractC4082ki clone() {
        C4085kl c4085kl = new C4085kl(this.f7593h);
        c4085kl.m5371a(this);
        c4085kl.f7606j = this.f7606j;
        c4085kl.f7607k = this.f7607k;
        c4085kl.f7608l = this.f7608l;
        c4085kl.f7609m = this.f7609m;
        c4085kl.f7610n = this.f7610n;
        return c4085kl;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4082ki
    public final String toString() {
        return "AmapCellLte{tac=" + this.f7606j + ", ci=" + this.f7607k + ", pci=" + this.f7608l + ", earfcn=" + this.f7609m + ", timingAdvance=" + this.f7610n + ", mcc='" + this.f7586a + DinamicTokenizer.TokenSQ + ", mnc='" + this.f7587b + DinamicTokenizer.TokenSQ + ", signalStrength=" + this.f7588c + ", asuLevel=" + this.f7589d + ", lastUpdateSystemMills=" + this.f7590e + ", lastUpdateUtcMills=" + this.f7591f + ", age=" + this.f7592g + ", main=" + this.f7593h + ", newApi=" + this.f7594i + DinamicTokenizer.TokenRBR;
    }
}
