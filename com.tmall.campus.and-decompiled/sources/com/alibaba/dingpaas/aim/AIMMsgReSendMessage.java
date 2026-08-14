package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgReSendMessage implements Serializable {
    private static final long serialVersionUID = -1900922123145539696L;
    public HashMap<String, String> callbackCtx;
    public String cid;
    public String localid;

    public AIMMsgReSendMessage(String str, String str2, HashMap<String, String> map) {
        this.cid = str;
        this.localid = str2;
        this.callbackCtx = map;
    }

    public AIMMsgReSendMessage() {
    }

    public String getCid() {
        return this.cid;
    }

    public String getLocalid() {
        return this.localid;
    }

    public HashMap<String, String> getCallbackCtx() {
        return this.callbackCtx;
    }

    public String toString() {
        return "AIMMsgReSendMessage{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "localid=" + this.localid + SymbolExpUtil.SYMBOL_COMMA + "callbackCtx=" + this.callbackCtx + C3781i.f5608d;
    }
}
