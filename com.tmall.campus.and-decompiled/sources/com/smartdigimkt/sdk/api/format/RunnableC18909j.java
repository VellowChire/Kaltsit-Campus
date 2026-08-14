package com.smartdigimkt.sdk.api.format;

import android.content.Context;
import com.smartdigimkt.p1292a5.C17503m;
import com.smartdigimkt.p1292a5.RunnableC17502l;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.SDMAdRequest;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.j */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18909j implements Runnable {
    final /* synthetic */ SDMSplashAd this$0;
    final /* synthetic */ SDMAdRequest val$adRequest;

    public RunnableC18909j(SDMSplashAd sDMSplashAd, SDMAdRequest sDMAdRequest) {
        this.this$0 = sDMSplashAd;
        this.val$adRequest = sDMAdRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j = this.this$0.mFetchAdTimeout;
        if (j <= 0) {
            j = 5000;
        }
        C18908i c18908i = new C18908i(this);
        c18908i.startCountDown(j);
        C17503m c17503m = this.this$0.mSdmAdLoadManager;
        Context context = this.this$0.mContext;
        SDMAdRequest sDMAdRequest = this.val$adRequest;
        c17503m.getClass();
        C19202e.m78157a().m78165c(new RunnableC17502l(c17503m, context, 0, sDMAdRequest, c18908i));
    }
}
