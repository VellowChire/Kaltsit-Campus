package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgSendMessage implements Serializable {
    private static final long serialVersionUID = -8168291832735041717L;
    public HashMap<String, String> callbackCtx;
    public String cid;
    public AIMMsgContent content;
    public HashMap<String, String> extension;
    public boolean groupShare;
    public HashMap<String, String> localExtension;
    public ArrayList<DPSUserId> receivers;
    public AIMMsgXpnPush xpnPush;

    public AIMMsgSendMessage(String str, AIMMsgContent aIMMsgContent, ArrayList<DPSUserId> arrayList, HashMap<String, String> map, HashMap<String, String> map2, HashMap<String, String> map3, AIMMsgXpnPush aIMMsgXpnPush, boolean z) {
        this.cid = str;
        this.content = aIMMsgContent;
        this.receivers = arrayList;
        this.extension = map;
        this.localExtension = map2;
        this.callbackCtx = map3;
        this.xpnPush = aIMMsgXpnPush;
        this.groupShare = z;
    }

    public AIMMsgSendMessage() {
        this.groupShare = false;
    }

    public String getCid() {
        return this.cid;
    }

    public AIMMsgContent getContent() {
        return this.content;
    }

    public ArrayList<DPSUserId> getReceivers() {
        return this.receivers;
    }

    public HashMap<String, String> getExtension() {
        return this.extension;
    }

    public HashMap<String, String> getLocalExtension() {
        return this.localExtension;
    }

    public HashMap<String, String> getCallbackCtx() {
        return this.callbackCtx;
    }

    public AIMMsgXpnPush getXpnPush() {
        return this.xpnPush;
    }

    public boolean getGroupShare() {
        return this.groupShare;
    }

    public String toString() {
        return "AIMMsgSendMessage{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "content=" + this.content + SymbolExpUtil.SYMBOL_COMMA + "receivers=" + this.receivers + SymbolExpUtil.SYMBOL_COMMA + "extension=" + this.extension + SymbolExpUtil.SYMBOL_COMMA + "localExtension=" + this.localExtension + SymbolExpUtil.SYMBOL_COMMA + "callbackCtx=" + this.callbackCtx + SymbolExpUtil.SYMBOL_COMMA + "xpnPush=" + this.xpnPush + SymbolExpUtil.SYMBOL_COMMA + "groupShare=" + this.groupShare + C3781i.f5608d;
    }
}
