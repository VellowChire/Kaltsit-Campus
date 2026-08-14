package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgLocalExtensionUpdateInfo implements Serializable {
    private static final long serialVersionUID = 1738292068739853407L;
    public String cid;
    public HashMap<String, String> extension;
    public String localid;

    public AIMMsgLocalExtensionUpdateInfo(String str, String str2, HashMap<String, String> map) {
        this.cid = str;
        this.localid = str2;
        this.extension = map;
    }

    public AIMMsgLocalExtensionUpdateInfo() {
    }

    public String getCid() {
        return this.cid;
    }

    public String getLocalid() {
        return this.localid;
    }

    public HashMap<String, String> getExtension() {
        return this.extension;
    }

    public String toString() {
        return "AIMMsgLocalExtensionUpdateInfo{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "localid=" + this.localid + SymbolExpUtil.SYMBOL_COMMA + "extension=" + this.extension + C3781i.f5608d;
    }
}
