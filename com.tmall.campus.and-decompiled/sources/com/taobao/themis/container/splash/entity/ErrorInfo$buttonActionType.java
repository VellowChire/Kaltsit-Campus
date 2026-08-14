package com.taobao.themis.container.splash.entity;

import com.alipay.sdk.p048m.p090x.C3793d;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: loaded from: classes6.dex */
public enum ErrorInfo$buttonActionType {
    refresh("refresh"),
    back(C3793d.f5690u),
    update(C25842a.f78984d);

    String mAction;

    ErrorInfo$buttonActionType(String str) {
        this.mAction = str;
    }

    public String getAction() {
        return this.mAction;
    }
}
