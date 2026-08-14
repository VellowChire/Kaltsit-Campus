package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupUpdateTitle implements Serializable {
    private static final long serialVersionUID = 1301969160813141184L;
    public String cid;
    public String operatorNick;
    public String title;

    public AIMGroupUpdateTitle(String str, String str2, String str3) {
        this.operatorNick = str;
        this.cid = str2;
        this.title = str3;
    }

    public AIMGroupUpdateTitle() {
    }

    public String getOperatorNick() {
        return this.operatorNick;
    }

    public String getCid() {
        return this.cid;
    }

    public String getTitle() {
        return this.title;
    }

    public String toString() {
        return "AIMGroupUpdateTitle{operatorNick=" + this.operatorNick + SymbolExpUtil.SYMBOL_COMMA + "cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "title=" + this.title + C3781i.f5608d;
    }
}
