package com.huawei.hms.support.api.client;

import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public class BundleResult {

    /* JADX INFO: renamed from: a */
    private int f53630a;

    /* JADX INFO: renamed from: b */
    private Bundle f53631b;

    public BundleResult(int i, Bundle bundle) {
        this.f53630a = i;
        this.f53631b = bundle;
    }

    public int getResultCode() {
        return this.f53630a;
    }

    public Bundle getRspBody() {
        return this.f53631b;
    }

    public void setResultCode(int i) {
        this.f53630a = i;
    }

    public void setRspBody(Bundle bundle) {
        this.f53631b = bundle;
    }
}
