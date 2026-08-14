package com.smartdigimkt.sdk.api.format.myoffer;

import android.content.Context;
import com.smartdigimkt.p1292a5.C17507q;
import com.smartdigimkt.p1292a5.RunnableC17506p;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.SDMAdRequest;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.myoffer.j */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18920j implements Runnable {
    final /* synthetic */ SDMMyOfferSplashAd this$0;
    final /* synthetic */ SDMAdRequest val$adRequest;

    public RunnableC18920j(SDMMyOfferSplashAd sDMMyOfferSplashAd, SDMAdRequest sDMAdRequest) {
        this.this$0 = sDMMyOfferSplashAd;
        this.val$adRequest = sDMAdRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j = this.this$0.mFetchAdTimeout;
        if (j <= 0) {
            j = 5000;
        }
        C18919i c18919i = new C18919i(this);
        c18919i.startCountDown(j);
        C17507q c17507q = this.this$0.mSdmAdLoadManager;
        Context context = this.this$0.mContext;
        SDMAdRequest sDMAdRequest = this.val$adRequest;
        c17507q.getClass();
        C19202e.m78157a().m78165c(new RunnableC17506p(c17507q, context, 0, sDMAdRequest, c18919i));
    }
}
