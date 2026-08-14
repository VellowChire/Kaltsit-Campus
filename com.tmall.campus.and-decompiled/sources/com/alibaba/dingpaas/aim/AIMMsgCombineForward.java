package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgCombineForward implements Serializable {
    private static final long serialVersionUID = -8287429830716310790L;
    public String cid;
    public AIMMsgInnerCombineContent combineContent;
    public long createdAt;
    public HashMap<String, String> extension;
    public String mid;
    public DPSUserId sender;

    public AIMMsgCombineForward(DPSUserId dPSUserId, String str, String str2, long j, AIMMsgInnerCombineContent aIMMsgInnerCombineContent, HashMap<String, String> map) {
        this.sender = dPSUserId;
        this.cid = str;
        this.mid = str2;
        this.createdAt = j;
        this.combineContent = aIMMsgInnerCombineContent;
        this.extension = map;
    }

    public AIMMsgCombineForward() {
        this.createdAt = 0L;
    }

    public DPSUserId getSender() {
        return this.sender;
    }

    public String getCid() {
        return this.cid;
    }

    public String getMid() {
        return this.mid;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public AIMMsgInnerCombineContent getCombineContent() {
        return this.combineContent;
    }

    public HashMap<String, String> getExtension() {
        return this.extension;
    }

    public String toString() {
        return "AIMMsgCombineForward{sender=" + this.sender + SymbolExpUtil.SYMBOL_COMMA + "cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "mid=" + this.mid + SymbolExpUtil.SYMBOL_COMMA + "createdAt=" + this.createdAt + SymbolExpUtil.SYMBOL_COMMA + "combineContent=" + this.combineContent + SymbolExpUtil.SYMBOL_COMMA + "extension=" + this.extension + C3781i.f5608d;
    }
}
