package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupAvatorMediaAuthInfo implements Serializable {
    private static final long serialVersionUID = -2779302182967531694L;
    public String cid;

    public AIMGroupAvatorMediaAuthInfo(String str) {
        this.cid = str;
    }

    public AIMGroupAvatorMediaAuthInfo() {
    }

    public String getCid() {
        return this.cid;
    }

    public String toString() {
        return "AIMGroupAvatorMediaAuthInfo{cid=" + this.cid + C3781i.f5608d;
    }
}
