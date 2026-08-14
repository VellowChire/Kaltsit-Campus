package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMFullLinkPointConv {
    public AIMFullLinkPointBase basePoint;
    public ArrayList<AIMTraceConvInfo> convInfos;

    public AIMFullLinkPointConv(AIMFullLinkPointBase aIMFullLinkPointBase, ArrayList<AIMTraceConvInfo> arrayList) {
        this.basePoint = aIMFullLinkPointBase;
        this.convInfos = arrayList;
    }

    public AIMFullLinkPointConv() {
    }

    public AIMFullLinkPointBase getBasePoint() {
        return this.basePoint;
    }

    public ArrayList<AIMTraceConvInfo> getConvInfos() {
        return this.convInfos;
    }

    public String toString() {
        return "AIMFullLinkPointConv{basePoint=" + this.basePoint + SymbolExpUtil.SYMBOL_COMMA + "convInfos=" + this.convInfos + C3781i.f5608d;
    }
}
