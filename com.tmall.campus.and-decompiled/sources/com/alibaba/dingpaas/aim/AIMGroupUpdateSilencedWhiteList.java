package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupUpdateSilencedWhiteList implements Serializable {
    private static final long serialVersionUID = -2431526830581386319L;
    public String cid;
    public ArrayList<AIMGroupUserInfo> members;
    public String operatorNick;

    public AIMGroupUpdateSilencedWhiteList(String str, String str2, ArrayList<AIMGroupUserInfo> arrayList) {
        this.operatorNick = str;
        this.cid = str2;
        this.members = arrayList;
    }

    public AIMGroupUpdateSilencedWhiteList() {
    }

    public String getOperatorNick() {
        return this.operatorNick;
    }

    public String getCid() {
        return this.cid;
    }

    public ArrayList<AIMGroupUserInfo> getMembers() {
        return this.members;
    }

    public String toString() {
        return "AIMGroupUpdateSilencedWhiteList{operatorNick=" + this.operatorNick + SymbolExpUtil.SYMBOL_COMMA + "cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "members=" + this.members + C3781i.f5608d;
    }
}
