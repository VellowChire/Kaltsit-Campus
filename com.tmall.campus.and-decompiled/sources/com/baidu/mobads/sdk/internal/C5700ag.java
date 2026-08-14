package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ag */
/* JADX INFO: loaded from: classes2.dex */
class C5700ag implements IOAdEventListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5698ae f21038a;

    public C5700ag(C5698ae c5698ae) {
        this.f21038a = c5698ae;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEventListener
    public void run(IOAdEvent iOAdEvent) {
        if (iOAdEvent != null) {
            this.f21038a.m17922x();
        }
    }
}
