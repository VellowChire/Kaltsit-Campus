package com.meishu.sdk.core.loader.concurrent;

import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.concurrent.d */
/* JADX INFO: compiled from: ConCurrentManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15982d extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f59917a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15983e f59918b;

    public C15982d(C15983e c15983e, Object obj) {
        this.f59918b = c15983e;
        this.f59917a = obj;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        C15983e.m71716a(this.f59918b, this.f59917a);
    }
}
