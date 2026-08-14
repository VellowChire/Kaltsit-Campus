package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.da */
/* JADX INFO: loaded from: classes2.dex */
class C5782da implements IOAdEventListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5780cz f21546a;

    public C5782da(C5780cz c5780cz) {
        this.f21546a = c5780cz;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEventListener
    public void run(IOAdEvent iOAdEvent) {
        if (iOAdEvent != null) {
            this.f21546a.m18453c((Map<String, Object>) iOAdEvent.getData());
        }
    }
}
