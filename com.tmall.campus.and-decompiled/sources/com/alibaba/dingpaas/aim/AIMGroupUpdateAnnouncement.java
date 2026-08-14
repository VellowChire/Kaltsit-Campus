package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupUpdateAnnouncement implements Serializable {
    private static final long serialVersionUID = 471560146695283205L;
    public String announcement;
    public String cid;
    public String operatorNick;

    public AIMGroupUpdateAnnouncement(String str, String str2, String str3) {
        this.operatorNick = str;
        this.cid = str2;
        this.announcement = str3;
    }

    public AIMGroupUpdateAnnouncement() {
    }

    public String getOperatorNick() {
        return this.operatorNick;
    }

    public String getCid() {
        return this.cid;
    }

    public String getAnnouncement() {
        return this.announcement;
    }

    public String toString() {
        return "AIMGroupUpdateAnnouncement{operatorNick=" + this.operatorNick + SymbolExpUtil.SYMBOL_COMMA + "cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "announcement=" + this.announcement + C3781i.f5608d;
    }
}
