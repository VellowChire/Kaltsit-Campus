package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMSearchHighlightRange {
    public long length;
    public long start;

    public AIMSearchHighlightRange(long j, long j2) {
        this.start = j;
        this.length = j2;
    }

    public AIMSearchHighlightRange() {
        this.start = 0L;
        this.length = 0L;
    }

    public long getStart() {
        return this.start;
    }

    public long getLength() {
        return this.length;
    }

    public String toString() {
        return "AIMSearchHighlightRange{start=" + this.start + SymbolExpUtil.SYMBOL_COMMA + "length=" + this.length + C3781i.f5608d;
    }
}
