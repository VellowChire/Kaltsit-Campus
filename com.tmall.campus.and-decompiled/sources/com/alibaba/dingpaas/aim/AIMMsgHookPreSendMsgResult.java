package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgHookPreSendMsgResult implements Serializable {
    private static final long serialVersionUID = -305976696652247937L;
    public AIMMessage msg;
    public AIMMsgXpnPush xpnPush;

    public AIMMsgHookPreSendMsgResult(AIMMessage aIMMessage, AIMMsgXpnPush aIMMsgXpnPush) {
        this.msg = aIMMessage;
        this.xpnPush = aIMMsgXpnPush;
    }

    public AIMMsgHookPreSendMsgResult() {
    }

    public AIMMessage getMsg() {
        return this.msg;
    }

    public AIMMsgXpnPush getXpnPush() {
        return this.xpnPush;
    }

    public String toString() {
        return "AIMMsgHookPreSendMsgResult{msg=" + this.msg + SymbolExpUtil.SYMBOL_COMMA + "xpnPush=" + this.xpnPush + C3781i.f5608d;
    }
}
