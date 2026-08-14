package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.C5759ck;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.by */
/* JADX INFO: loaded from: classes2.dex */
class C5746by implements C5759ck.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5745bx f21367a;

    public C5746by(C5745bx c5745bx) {
        this.f21367a = c5745bx;
    }

    @Override // com.baidu.mobads.sdk.internal.C5759ck.a
    /* JADX INFO: renamed from: a */
    public void mo18321a(C5747bz c5747bz) {
        this.f21367a.m18318a(C5750cb.f21390k, c5747bz, "download apk successfully, downloader exit");
        C5745bx unused = C5745bx.f21357h = null;
    }

    @Override // com.baidu.mobads.sdk.internal.C5759ck.a
    /* JADX INFO: renamed from: b */
    public void mo18322b(C5747bz c5747bz) {
        this.f21367a.m18318a("ERROR", c5747bz, "downloadApk failed");
    }
}
