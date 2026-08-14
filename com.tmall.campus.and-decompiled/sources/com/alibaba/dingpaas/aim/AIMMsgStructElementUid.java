package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgStructElementUid implements Serializable {
    private static final long serialVersionUID = -6931313128694874512L;
    public String defaultNick;
    public String prefix;
    public DPSUserId uid;

    public AIMMsgStructElementUid(DPSUserId dPSUserId, String str, String str2) {
        this.uid = dPSUserId;
        this.defaultNick = str;
        this.prefix = str2;
    }

    public AIMMsgStructElementUid() {
    }

    public DPSUserId getUid() {
        return this.uid;
    }

    public String getDefaultNick() {
        return this.defaultNick;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String toString() {
        return "AIMMsgStructElementUid{uid=" + this.uid + SymbolExpUtil.SYMBOL_COMMA + "defaultNick=" + this.defaultNick + SymbolExpUtil.SYMBOL_COMMA + "prefix=" + this.prefix + C3781i.f5608d;
    }
}
