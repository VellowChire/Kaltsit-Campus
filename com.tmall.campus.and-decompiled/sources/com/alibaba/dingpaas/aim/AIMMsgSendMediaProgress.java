package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgSendMediaProgress implements Serializable {
    private static final long serialVersionUID = -367279389921062781L;
    public String cid;
    public String localid;
    public double progress;

    public AIMMsgSendMediaProgress(String str, String str2, double d) {
        this.cid = str;
        this.localid = str2;
        this.progress = d;
    }

    public AIMMsgSendMediaProgress() {
        this.progress = 0.0d;
    }

    public String getCid() {
        return this.cid;
    }

    public String getLocalid() {
        return this.localid;
    }

    public double getProgress() {
        return this.progress;
    }

    public String toString() {
        return "AIMMsgSendMediaProgress{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "localid=" + this.localid + SymbolExpUtil.SYMBOL_COMMA + "progress=" + this.progress + C3781i.f5608d;
    }
}
