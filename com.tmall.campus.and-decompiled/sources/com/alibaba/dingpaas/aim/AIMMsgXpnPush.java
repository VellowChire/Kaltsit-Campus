package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgXpnPush implements Serializable {
    private static final long serialVersionUID = 7138965674112986166L;
    public String senderNick;
    public String templateId;

    public AIMMsgXpnPush(String str, String str2) {
        this.templateId = str;
        this.senderNick = str2;
    }

    public AIMMsgXpnPush() {
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public String getSenderNick() {
        return this.senderNick;
    }

    public String toString() {
        return "AIMMsgXpnPush{templateId=" + this.templateId + SymbolExpUtil.SYMBOL_COMMA + "senderNick=" + this.senderNick + C3781i.f5608d;
    }
}
