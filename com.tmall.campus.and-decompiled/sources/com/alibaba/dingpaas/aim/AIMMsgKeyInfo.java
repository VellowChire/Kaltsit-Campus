package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgKeyInfo {
    public String cid;
    public String mid;

    public AIMMsgKeyInfo(String str, String str2) {
        this.mid = str;
        this.cid = str2;
    }

    public AIMMsgKeyInfo() {
    }

    public String getMid() {
        return this.mid;
    }

    public String getCid() {
        return this.cid;
    }

    public String toString() {
        return "AIMMsgKeyInfo{mid=" + this.mid + SymbolExpUtil.SYMBOL_COMMA + "cid=" + this.cid + C3781i.f5608d;
    }
}
