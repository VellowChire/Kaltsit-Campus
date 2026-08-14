package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMSearchGroupByGroupNickParams {
    public boolean isAsc;
    public String keyword;
    public int maxNum;
    public int offset;

    public AIMSearchGroupByGroupNickParams(String str, int i, int i2, boolean z) {
        this.keyword = str;
        this.offset = i;
        this.maxNum = i2;
        this.isAsc = z;
    }

    public AIMSearchGroupByGroupNickParams() {
        this.offset = 0;
        this.maxNum = 20;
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

    public boolean getIsAsc() {
        return this.isAsc;
    }

    public String toString() {
        return "AIMSearchGroupByGroupNickParams{keyword=" + this.keyword + SymbolExpUtil.SYMBOL_COMMA + "offset=" + this.offset + SymbolExpUtil.SYMBOL_COMMA + "maxNum=" + this.maxNum + SymbolExpUtil.SYMBOL_COMMA + "isAsc=" + this.isAsc + C3781i.f5608d;
    }
}
