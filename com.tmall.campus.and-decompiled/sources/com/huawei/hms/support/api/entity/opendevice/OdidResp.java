package com.huawei.hms.support.api.entity.opendevice;

import com.huawei.hms.core.aidl.AbstractMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;

/* JADX INFO: loaded from: classes5.dex */
public class OdidResp extends AbstractMessageEntity {

    /* JADX INFO: renamed from: id */
    @Packed
    public String f53642id;

    public String getId() {
        return this.f53642id;
    }

    public void setId(String str) {
        this.f53642id = str;
    }
}
