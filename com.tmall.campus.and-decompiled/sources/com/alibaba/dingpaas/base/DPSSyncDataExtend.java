package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSSyncDataExtend implements Serializable {
    private static final long serialVersionUID = -8616277044849652198L;
    public boolean isFailover;
    public long minCreateTime;

    public DPSSyncDataExtend(long j, boolean z) {
        this.minCreateTime = j;
        this.isFailover = z;
    }

    public DPSSyncDataExtend() {
        this.minCreateTime = -1L;
        this.isFailover = false;
    }

    public long getMinCreateTime() {
        return this.minCreateTime;
    }

    public boolean getIsFailover() {
        return this.isFailover;
    }

    public String toString() {
        return "DPSSyncDataExtend{minCreateTime=" + this.minCreateTime + SymbolExpUtil.SYMBOL_COMMA + "isFailover=" + this.isFailover + C3781i.f5608d;
    }
}
