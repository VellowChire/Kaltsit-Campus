package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cw */
/* JADX INFO: loaded from: classes2.dex */
class C5777cw implements IOAdEventListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5775cu f21518a;

    public C5777cw(C5775cu c5775cu) {
        this.f21518a = c5775cu;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEventListener
    public void run(IOAdEvent iOAdEvent) {
        if (iOAdEvent != null) {
            this.f21518a.m18445g();
        }
    }
}
