package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgSendForwardMessage implements Serializable {
    private static final long serialVersionUID = -2671971680299664648L;
    public HashMap<String, String> callbackCtx;
    public String cid;
    public HashMap<String, String> extension;
    public boolean groupShare;
    public ArrayList<String> mids;
    public ArrayList<DPSUserId> receivers;
    public String toCid;

    public AIMMsgSendForwardMessage(String str, ArrayList<String> arrayList, String str2, ArrayList<DPSUserId> arrayList2, HashMap<String, String> map, HashMap<String, String> map2, boolean z) {
        this.cid = str;
        this.mids = arrayList;
        this.toCid = str2;
        this.receivers = arrayList2;
        this.extension = map;
        this.callbackCtx = map2;
        this.groupShare = z;
    }

    public AIMMsgSendForwardMessage() {
        this.groupShare = false;
    }

    public String getCid() {
        return this.cid;
    }

    public ArrayList<String> getMids() {
        return this.mids;
    }

    public String getToCid() {
        return this.toCid;
    }

    public ArrayList<DPSUserId> getReceivers() {
        return this.receivers;
    }

    public HashMap<String, String> getExtension() {
        return this.extension;
    }

    public HashMap<String, String> getCallbackCtx() {
        return this.callbackCtx;
    }

    public boolean getGroupShare() {
        return this.groupShare;
    }

    public String toString() {
        return "AIMMsgSendForwardMessage{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "mids=" + this.mids + SymbolExpUtil.SYMBOL_COMMA + "toCid=" + this.toCid + SymbolExpUtil.SYMBOL_COMMA + "receivers=" + this.receivers + SymbolExpUtil.SYMBOL_COMMA + "extension=" + this.extension + SymbolExpUtil.SYMBOL_COMMA + "callbackCtx=" + this.callbackCtx + SymbolExpUtil.SYMBOL_COMMA + "groupShare=" + this.groupShare + C3781i.f5608d;
    }
}
