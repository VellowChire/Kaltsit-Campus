package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.p */
/* JADX INFO: loaded from: classes2.dex */
class C5805p implements IOAdEventListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5804o f21677a;

    public C5805p(C5804o c5804o) {
        this.f21677a = c5804o;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEventListener
    public void run(IOAdEvent iOAdEvent) {
        AbstractC5731bj.m18183a(new RunnableC5806q(this, iOAdEvent));
    }
}
