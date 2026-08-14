package com.meishu.sdk.core.loader.strategy;

import com.meishu.sdk.core.loader.loadbean.C15988a;
import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.strategy.c */
/* JADX INFO: compiled from: PriceFirstStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15991c extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15988a f59945a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15993e f59946b;

    public C15991c(C15993e c15993e, C15988a c15988a) {
        this.f59946b = c15993e;
        this.f59945a = c15988a;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        int i;
        C15988a c15988a = this.f59945a;
        if (c15988a != null && ((i = c15988a.f59938c) == 1 || i == 4)) {
            synchronized (c15988a) {
                c15988a.f59938c = 5;
            }
            this.f59945a.f59939d = 2;
        }
        this.f59946b.f59963p.remove(this.f59945a);
        this.f59946b.m71756h();
    }
}
