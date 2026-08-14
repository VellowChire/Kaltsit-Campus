package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupAnnouncement implements Serializable {
    private static final long serialVersionUID = 1291001752736089315L;
    public String announcement;
    public long modifyTime;
    public DPSUserId operatorUid;

    public AIMGroupAnnouncement(String str, DPSUserId dPSUserId, long j) {
        this.announcement = str;
        this.operatorUid = dPSUserId;
        this.modifyTime = j;
    }

    public AIMGroupAnnouncement() {
        this.modifyTime = 0L;
    }

    public String getAnnouncement() {
        return this.announcement;
    }

    public DPSUserId getOperatorUid() {
        return this.operatorUid;
    }

    public long getModifyTime() {
        return this.modifyTime;
    }

    public String toString() {
        return "AIMGroupAnnouncement{announcement=" + this.announcement + SymbolExpUtil.SYMBOL_COMMA + "operatorUid=" + this.operatorUid + SymbolExpUtil.SYMBOL_COMMA + "modifyTime=" + this.modifyTime + C3781i.f5608d;
    }
}
