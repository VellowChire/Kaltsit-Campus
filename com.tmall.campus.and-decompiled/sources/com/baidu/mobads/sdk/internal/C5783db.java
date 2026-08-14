package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.db */
/* JADX INFO: loaded from: classes2.dex */
class C5783db implements IOAdEventListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5780cz f21547a;

    public C5783db(C5780cz c5780cz) {
        this.f21547a = c5780cz;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEventListener
    public void run(IOAdEvent iOAdEvent) {
        if (iOAdEvent != null) {
            this.f21547a.m18454z();
        }
    }
}
