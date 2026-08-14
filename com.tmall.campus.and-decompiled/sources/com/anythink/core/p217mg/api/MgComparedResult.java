package com.anythink.core.p217mg.api;

import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p202v.C5201o;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public class MgComparedResult {
    private long cpCostTime;
    private double cpPrice;
    private boolean isCompared;
    private boolean isCpTimeout;
    private final boolean isMgWin;
    private final MgAdInfo mgAdInfo;

    private MgComparedResult(boolean z) {
        this(z, null);
    }

    private MgComparedResult(boolean z, MgAdInfo mgAdInfo) {
        this.isMgWin = z;
        this.mgAdInfo = mgAdInfo;
    }

    public static MgComparedResult create() {
        return create(null, null, 0L, false);
    }

    public static MgComparedResult create(C4652bx c4652bx, MgAdInfo mgAdInfo, long j, boolean z) {
        try {
            double dM14603a = C5201o.m14603a(c4652bx);
            boolean z2 = (mgAdInfo != null ? mgAdInfo.getUSDEcpm() : 0.0d) > dM14603a;
            if (c4652bx != null && c4652bx.m9738bz()) {
                z2 = false;
            }
            MgComparedResult mgComparedResult = new MgComparedResult(z2, mgAdInfo);
            mgComparedResult.isCompared = MgAdInfo.isMgAdInfoValid(mgAdInfo);
            mgComparedResult.cpCostTime = j;
            mgComparedResult.isCpTimeout = z;
            mgComparedResult.cpPrice = dM14603a;
            return mgComparedResult;
        } catch (Throwable unused) {
            return new MgComparedResult(false);
        }
    }

    public String toString() {
        return "MgComparedResult{isMgWin=" + this.isMgWin + ", mgAdInfo=" + this.mgAdInfo + ", cpCostTime=" + this.cpCostTime + DinamicTokenizer.TokenRBR;
    }

    public boolean isMgWin() {
        return this.isMgWin;
    }

    public boolean isCompared() {
        return this.isCompared;
    }

    public MgAdInfo getMgAdInfo() {
        return this.mgAdInfo;
    }

    public long getCpCostTime() {
        return this.cpCostTime;
    }

    public boolean isCpTimeout() {
        return this.isCpTimeout;
    }

    public double getCpPrice() {
        return this.cpPrice;
    }
}
