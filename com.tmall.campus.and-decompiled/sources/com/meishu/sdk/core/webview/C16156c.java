package com.meishu.sdk.core.webview;

import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.c */
/* JADX INFO: compiled from: DisplayTimeOutMonitor.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16156c extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f60405a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f60406b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16155b f60407c;

    public C16156c(C16155b c16155b, boolean z, int i) {
        this.f60407c = c16155b;
        this.f60405a = z;
        this.f60406b = i;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        C16155b.m72041a(this.f60407c, this.f60405a, this.f60406b);
    }
}
