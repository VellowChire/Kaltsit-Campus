package com.baidu.mobads.sdk.internal;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ab */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC5695ab implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5694aa f21020a;

    public RunnableC5695ab(C5694aa c5694aa) {
        this.f21020a = c5694aa;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f21020a.m17894a("加载dex超过5秒");
    }
}
