package com.smartdigimkt.p1396r1;

import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.sdk.basead.p1406ui.BaseATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.s */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18713s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18183t f68699a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f68700b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f68701c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BaseATView f68702d;

    public RunnableC18713s(BaseATView baseATView, C18183t c18183t, int i, int i2) {
        this.f68702d = baseATView;
        this.f68699a = c18183t;
        this.f68700b = i;
        this.f68701c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseATView baseATView = this.f68702d;
        C18183t c18183t = this.f68699a;
        int i = this.f68700b;
        int i2 = this.f68701c;
        int i3 = BaseATView.f69035B;
        baseATView.m77727a(c18183t, i, i2);
    }
}
