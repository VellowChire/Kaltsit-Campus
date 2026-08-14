package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.C5708ao;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ci */
/* JADX INFO: loaded from: classes2.dex */
class C5757ci implements C5708ao.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5750cb f21419a;

    public C5757ci(C5750cb c5750cb) {
        this.f21419a = c5750cb;
    }

    @Override // com.baidu.mobads.sdk.internal.C5708ao.a
    /* JADX INFO: renamed from: a */
    public void mo18019a() {
        if (this.f21419a.f21401A) {
            this.f21419a.f21401A = false;
            this.f21419a.m18343a(false, "remote update Network access failed");
        }
    }
}
