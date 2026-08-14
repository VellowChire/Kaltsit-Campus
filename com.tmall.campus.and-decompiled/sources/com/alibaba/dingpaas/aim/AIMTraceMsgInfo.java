package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMTraceMsgInfo {
    public String bizChainId;
    public String cid;
    public HashMap<String, String> extension;
    public String msgId;
    public String msgType;
    public String receiver;
    public String sender;

    public AIMTraceMsgInfo(String str, String str2, String str3, String str4, String str5, String str6, HashMap<String, String> map) {
        this.cid = str;
        this.msgId = str2;
        this.bizChainId = str3;
        this.msgType = str4;
        this.sender = str5;
        this.receiver = str6;
        this.extension = map;
    }

    public AIMTraceMsgInfo() {
    }

    public String getCid() {
        return this.cid;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public String getBizChainId() {
        return this.bizChainId;
    }

    public String getMsgType() {
        return this.msgType;
    }

    public String getSender() {
        return this.sender;
    }

    public String getReceiver() {
        return this.receiver;
    }

    public HashMap<String, String> getExtension() {
        return this.extension;
    }

    public String toString() {
        return "AIMTraceMsgInfo{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "msgId=" + this.msgId + SymbolExpUtil.SYMBOL_COMMA + "bizChainId=" + this.bizChainId + SymbolExpUtil.SYMBOL_COMMA + "msgType=" + this.msgType + SymbolExpUtil.SYMBOL_COMMA + "sender=" + this.sender + SymbolExpUtil.SYMBOL_COMMA + "receiver=" + this.receiver + SymbolExpUtil.SYMBOL_COMMA + "extension=" + this.extension + C3781i.f5608d;
    }
}
