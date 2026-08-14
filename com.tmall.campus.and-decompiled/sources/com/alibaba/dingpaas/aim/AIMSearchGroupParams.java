package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import kotlin.jvm.internal.LongCompanionObject;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMSearchGroupParams {
    public long endTime;
    public boolean isAsc;
    public String keyword;
    public int maxNum;
    public int offset;
    public long startTime;

    public AIMSearchGroupParams(String str, int i, int i2, long j, long j2, boolean z) {
        this.keyword = str;
        this.offset = i;
        this.maxNum = i2;
        this.startTime = j;
        this.endTime = j2;
        this.isAsc = z;
    }

    public AIMSearchGroupParams() {
        this.offset = 0;
        this.maxNum = 20;
        this.startTime = 0L;
        this.endTime = LongCompanionObject.MAX_VALUE;
        this.isAsc = true;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public int getOffset() {
        return this.offset;
    }

    public int getMaxNum() {
        return this.maxNum;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public boolean getIsAsc() {
        return this.isAsc;
    }

    public String toString() {
        return "AIMSearchGroupParams{keyword=" + this.keyword + SymbolExpUtil.SYMBOL_COMMA + "offset=" + this.offset + SymbolExpUtil.SYMBOL_COMMA + "maxNum=" + this.maxNum + SymbolExpUtil.SYMBOL_COMMA + "startTime=" + this.startTime + SymbolExpUtil.SYMBOL_COMMA + "endTime=" + this.endTime + SymbolExpUtil.SYMBOL_COMMA + "isAsc=" + this.isAsc + C3781i.f5608d;
    }
}
