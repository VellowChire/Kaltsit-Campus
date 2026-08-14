package com.huawei.hms.api;

import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
public class UserRecoverableException extends Exception {

    /* JADX INFO: renamed from: a */
    private final Intent f53010a;

    public UserRecoverableException(String str, Intent intent) {
        super(str);
        this.f53010a = intent;
    }

    public Intent getIntent() {
        return new Intent(this.f53010a);
    }
}
