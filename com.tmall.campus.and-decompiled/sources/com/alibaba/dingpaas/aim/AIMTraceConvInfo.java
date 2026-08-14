package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMTraceConvInfo {
    public String bizType;
    public String cid;
    public String targetUid;

    public AIMTraceConvInfo(String str, String str2, String str3) {
        this.cid = str;
        this.bizType = str2;
        this.targetUid = str3;
    }

    public AIMTraceConvInfo() {
    }

    public String getCid() {
        return this.cid;
    }

    public String getBizType() {
        return this.bizType;
    }

    public String getTargetUid() {
        return this.targetUid;
    }

    public String toString() {
        return "AIMTraceConvInfo{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "bizType=" + this.bizType + SymbolExpUtil.SYMBOL_COMMA + "targetUid=" + this.targetUid + C3781i.f5608d;
    }
}
