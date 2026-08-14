package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupMemberRole implements Serializable {
    private static final long serialVersionUID = 983239057964057643L;
    public int customRole;
    public AIMGroupMemberRoleType role;

    public AIMGroupMemberRole(AIMGroupMemberRoleType aIMGroupMemberRoleType, int i) {
        this.role = AIMGroupMemberRoleType.GROUP_MEMBER_ROLE_TYPE_UNKNOW;
        this.customRole = 0;
        if (aIMGroupMemberRoleType != null) {
            this.role = aIMGroupMemberRoleType;
        }
        this.customRole = i;
    }

    public AIMGroupMemberRole() {
        this.role = AIMGroupMemberRoleType.GROUP_MEMBER_ROLE_TYPE_UNKNOW;
        this.customRole = 0;
    }

    public AIMGroupMemberRoleType getRole() {
        return this.role;
    }

    public int getCustomRole() {
        return this.customRole;
    }

    public String toString() {
        return "AIMGroupMemberRole{role=" + this.role + SymbolExpUtil.SYMBOL_COMMA + "customRole=" + this.customRole + C3781i.f5608d;
    }
}
