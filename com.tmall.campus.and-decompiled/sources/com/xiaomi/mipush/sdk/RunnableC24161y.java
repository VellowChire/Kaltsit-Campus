package com.xiaomi.mipush.sdk;

import android.content.Context;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.y */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC24161y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f76033a;

    public RunnableC24161y(Context context) {
        this.f76033a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        MessageHandleService.m83783c(this.f76033a);
    }
}
