package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cv */
/* JADX INFO: loaded from: classes2.dex */
class C5776cv implements IOAdEventListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5775cu f21517a;

    public C5776cv(C5775cu c5775cu) {
        this.f21517a = c5775cu;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEventListener
    public void run(IOAdEvent iOAdEvent) {
        if (iOAdEvent != null) {
            this.f21517a.m18444c((Map<String, Object>) iOAdEvent.getData());
        }
    }
}
