package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupJoin implements Serializable {
    private static final long serialVersionUID = -4682972188020992305L;
    public String cid;
    public String operatorNick;
    public ArrayList<AIMGroupUserInfo> users;

    public AIMGroupJoin(String str, String str2, ArrayList<AIMGroupUserInfo> arrayList) {
        this.operatorNick = str;
        this.cid = str2;
        this.users = arrayList;
    }

    public AIMGroupJoin() {
    }

    public String getOperatorNick() {
        return this.operatorNick;
    }

    public String getCid() {
        return this.cid;
    }

    public ArrayList<AIMGroupUserInfo> getUsers() {
        return this.users;
    }

    public String toString() {
        return "AIMGroupJoin{operatorNick=" + this.operatorNick + SymbolExpUtil.SYMBOL_COMMA + "cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "users=" + this.users + C3781i.f5608d;
    }
}
