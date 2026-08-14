package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupSilencedWhiteListMemberInfo implements Serializable {
    private static final long serialVersionUID = -8599962709280785642L;
    public long operateTime;
    public DPSUserId uid;

    public AIMGroupSilencedWhiteListMemberInfo(DPSUserId dPSUserId, long j) {
        this.uid = dPSUserId;
        this.operateTime = j;
    }

    public AIMGroupSilencedWhiteListMemberInfo() {
        this.operateTime = 0L;
    }

    public DPSUserId getUid() {
        return this.uid;
    }

    public long getOperateTime() {
        return this.operateTime;
    }

    public String toString() {
        return "AIMGroupSilencedWhiteListMemberInfo{uid=" + this.uid + SymbolExpUtil.SYMBOL_COMMA + "operateTime=" + this.operateTime + C3781i.f5608d;
    }
}
