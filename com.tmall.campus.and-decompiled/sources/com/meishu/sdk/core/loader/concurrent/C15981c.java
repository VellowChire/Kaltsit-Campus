package com.meishu.sdk.core.loader.concurrent;

import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.concurrent.c */
/* JADX INFO: compiled from: ConCurrentManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15981c extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15983e f59916a;

    public C15981c(C15983e c15983e) {
        this.f59916a = c15983e;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            this.f59916a.m71722a(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
