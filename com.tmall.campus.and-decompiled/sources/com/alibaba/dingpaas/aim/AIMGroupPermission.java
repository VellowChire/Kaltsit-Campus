package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupPermission implements Serializable {
    private static final long serialVersionUID = -4433331435923632221L;
    public String permissionGroup;
    public int status;

    public AIMGroupPermission(String str, int i) {
        this.permissionGroup = str;
        this.status = i;
    }

    public AIMGroupPermission() {
        this.status = 0;
    }

    public String getPermissionGroup() {
        return this.permissionGroup;
    }

    public int getStatus() {
        return this.status;
    }

    public String toString() {
        return "AIMGroupPermission{permissionGroup=" + this.permissionGroup + SymbolExpUtil.SYMBOL_COMMA + "status=" + this.status + C3781i.f5608d;
    }
}
