package com.meishu.sdk.core.loader.concurrent;

import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.concurrent.b */
/* JADX INFO: compiled from: ConCurrentManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15980b extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f59914a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15983e f59915b;

    public C15980b(C15983e c15983e, Object obj) {
        this.f59915b = c15983e;
        this.f59914a = obj;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        C15983e.m71716a(this.f59915b, this.f59914a);
    }
}
