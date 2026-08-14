package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgFilter implements Serializable {
    private static final long serialVersionUID = -1762784347741292453L;
    public ArrayList<AIMMsgContentFilter> content;
    public boolean filterRecall;
    public boolean orderInAsc;

    public AIMMsgFilter(ArrayList<AIMMsgContentFilter> arrayList, boolean z, boolean z2) {
        this.content = arrayList;
        this.filterRecall = z;
        this.orderInAsc = z2;
    }

    public AIMMsgFilter() {
        this.filterRecall = false;
        this.orderInAsc = false;
    }

    public ArrayList<AIMMsgContentFilter> getContent() {
        return this.content;
    }

    public boolean getFilterRecall() {
        return this.filterRecall;
    }

    public boolean getOrderInAsc() {
        return this.orderInAsc;
    }

    public String toString() {
        return "AIMMsgFilter{content=" + this.content + SymbolExpUtil.SYMBOL_COMMA + "filterRecall=" + this.filterRecall + SymbolExpUtil.SYMBOL_COMMA + "orderInAsc=" + this.orderInAsc + C3781i.f5608d;
    }
}
