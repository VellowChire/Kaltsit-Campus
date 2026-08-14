package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.af */
/* JADX INFO: loaded from: classes2.dex */
class C5699af implements IOAdEventListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5698ae f21037a;

    public C5699af(C5698ae c5698ae) {
        this.f21037a = c5698ae;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEventListener
    public void run(IOAdEvent iOAdEvent) {
        if (iOAdEvent != null) {
            this.f21037a.m17920c((Map<String, Object>) iOAdEvent.getData());
        }
    }
}
