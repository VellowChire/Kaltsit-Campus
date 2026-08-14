package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgStructElementAt implements Serializable {
    private static final long serialVersionUID = 3959500219729901657L;
    public String defaultNick;
    public boolean isAtAll;
    public DPSUserId uid;

    public AIMMsgStructElementAt(boolean z, DPSUserId dPSUserId, String str) {
        this.isAtAll = z;
        this.uid = dPSUserId;
        this.defaultNick = str;
    }

    public AIMMsgStructElementAt() {
        this.isAtAll = false;
    }

    public boolean getIsAtAll() {
        return this.isAtAll;
    }

    public DPSUserId getUid() {
        return this.uid;
    }

    public String getDefaultNick() {
        return this.defaultNick;
    }

    public String toString() {
        return "AIMMsgStructElementAt{isAtAll=" + this.isAtAll + SymbolExpUtil.SYMBOL_COMMA + "uid=" + this.uid + SymbolExpUtil.SYMBOL_COMMA + "defaultNick=" + this.defaultNick + C3781i.f5608d;
    }
}
