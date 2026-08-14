package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupMember implements Serializable {
    private static final long serialVersionUID = -3292154817752322249L;
    public String cid;
    public long createdAt;
    public HashMap<String, String> extension;
    public String groupNick;
    public AIMGroupMemberRole role;
    public DPSUserId uid;

    public AIMGroupMember(String str, DPSUserId dPSUserId, AIMGroupMemberRole aIMGroupMemberRole, long j, String str2, HashMap<String, String> map) {
        this.cid = str;
        this.uid = dPSUserId;
        this.role = aIMGroupMemberRole;
        this.createdAt = j;
        this.groupNick = str2;
        this.extension = map;
    }

    public AIMGroupMember() {
        this.createdAt = 0L;
    }

    public String getCid() {
        return this.cid;
    }

    public DPSUserId getUid() {
        return this.uid;
    }

    public AIMGroupMemberRole getRole() {
        return this.role;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public String getGroupNick() {
        return this.groupNick;
    }

    public HashMap<String, String> getExtension() {
        return this.extension;
    }

    public String toString() {
        return "AIMGroupMember{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "uid=" + this.uid + SymbolExpUtil.SYMBOL_COMMA + "role=" + this.role + SymbolExpUtil.SYMBOL_COMMA + "createdAt=" + this.createdAt + SymbolExpUtil.SYMBOL_COMMA + "groupNick=" + this.groupNick + SymbolExpUtil.SYMBOL_COMMA + "extension=" + this.extension + C3781i.f5608d;
    }
}
