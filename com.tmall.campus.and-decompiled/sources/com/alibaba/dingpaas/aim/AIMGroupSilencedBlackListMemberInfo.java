package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupSilencedBlackListMemberInfo implements Serializable {
    private static final long serialVersionUID = 6845592458929277989L;
    public long endTime;
    public long operateTime;
    public DPSUserId uid;

    public AIMGroupSilencedBlackListMemberInfo(DPSUserId dPSUserId, long j, long j2) {
        this.uid = dPSUserId;
        this.endTime = j;
        this.operateTime = j2;
    }

    public AIMGroupSilencedBlackListMemberInfo() {
        this.endTime = 0L;
        this.operateTime = 0L;
    }

    public DPSUserId getUid() {
        return this.uid;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public long getOperateTime() {
        return this.operateTime;
    }

    public String toString() {
        return "AIMGroupSilencedBlackListMemberInfo{uid=" + this.uid + SymbolExpUtil.SYMBOL_COMMA + "endTime=" + this.endTime + SymbolExpUtil.SYMBOL_COMMA + "operateTime=" + this.operateTime + C3781i.f5608d;
    }
}
