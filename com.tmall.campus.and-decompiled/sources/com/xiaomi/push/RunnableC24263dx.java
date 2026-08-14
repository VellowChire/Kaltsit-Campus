package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: renamed from: com.xiaomi.push.dx */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC24263dx implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f76458a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f76459a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f76460a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f76461b;

    public RunnableC24263dx(Context context, String str, int i, String str2) {
        this.f76459a = context;
        this.f76460a = str;
        this.f76458a = i;
        this.f76461b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C24262dw.m84655c(this.f76459a, this.f76460a, this.f76458a, this.f76461b);
    }
}
