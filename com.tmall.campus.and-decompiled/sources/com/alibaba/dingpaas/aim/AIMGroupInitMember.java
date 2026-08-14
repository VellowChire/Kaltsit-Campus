package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupInitMember implements Serializable {
    private static final long serialVersionUID = 8042240356255744274L;
    public AIMGroupMemberRole role;
    public AIMGroupUserInfo user;

    public AIMGroupInitMember(AIMGroupUserInfo aIMGroupUserInfo, AIMGroupMemberRole aIMGroupMemberRole) {
        this.user = aIMGroupUserInfo;
        this.role = aIMGroupMemberRole;
    }

    public AIMGroupInitMember() {
    }

    public AIMGroupUserInfo getUser() {
        return this.user;
    }

    public AIMGroupMemberRole getRole() {
        return this.role;
    }

    public String toString() {
        return "AIMGroupInitMember{user=" + this.user + SymbolExpUtil.SYMBOL_COMMA + "role=" + this.role + C3781i.f5608d;
    }
}
