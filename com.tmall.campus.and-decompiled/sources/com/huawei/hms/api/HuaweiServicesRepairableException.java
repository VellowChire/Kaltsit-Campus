package com.huawei.hms.api;

import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
public class HuaweiServicesRepairableException extends UserRecoverableException {

    /* JADX INFO: renamed from: b */
    private final int f53000b;

    public HuaweiServicesRepairableException(int i, String str, Intent intent) {
        super(str, intent);
        this.f53000b = i;
    }

    public int getConnectionStatusCode() {
        return this.f53000b;
    }
}
