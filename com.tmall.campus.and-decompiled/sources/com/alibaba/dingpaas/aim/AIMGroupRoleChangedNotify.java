package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupRoleChangedNotify implements Serializable {
    private static final long serialVersionUID = 404277950303381139L;
    public String cid;
    public AIMGroupMemberRole role;
    public ArrayList<DPSUserId> uids;

    public AIMGroupRoleChangedNotify(String str, AIMGroupMemberRole aIMGroupMemberRole, ArrayList<DPSUserId> arrayList) {
        this.cid = str;
        this.role = aIMGroupMemberRole;
        this.uids = arrayList;
    }

    public AIMGroupRoleChangedNotify() {
    }

    public String getCid() {
        return this.cid;
    }

    public AIMGroupMemberRole getRole() {
        return this.role;
    }

    public ArrayList<DPSUserId> getUids() {
        return this.uids;
    }

    public String toString() {
        return "AIMGroupRoleChangedNotify{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "role=" + this.role + SymbolExpUtil.SYMBOL_COMMA + "uids=" + this.uids + C3781i.f5608d;
    }
}
