package com.smartdigimkt.sdk.api.format.myoffer;

import com.smartdigimkt.p1292a5.AbstractC17493c;
import com.smartdigimkt.p1292a5.AbstractC17508r;
import com.smartdigimkt.p1371n1.AbstractC18305d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.myoffer.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18919i extends AbstractC17493c {
    final /* synthetic */ RunnableC18920j this$1;

    public C18919i(RunnableC18920j runnableC18920j) {
        this.this$1 = runnableC18920j;
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17493c
    public void onAdLoadFail(String str, AdError adError) {
        if (adError != null) {
            adError.getErrorInfo();
        }
        synchronized (((AbstractC17508r) this.this$1.this$0).mLock) {
            this.this$1.this$0.isLoading = false;
        }
        C19202e.m78157a().m78162a(new RunnableC18917g(this, adError));
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17493c
    public void onTimeout(String str) {
        C19202e.m78157a().m78162a(new RunnableC18918h(this));
    }

    @Override // com.smartdigimkt.p1292a5.AbstractC17493c
    public void onAdLoaded(String str, boolean z, AbstractC18305d abstractC18305d) {
        synchronized (((AbstractC17508r) this.this$1.this$0).mLock) {
            this.this$1.this$0.isLoading = false;
            ((AbstractC17508r) this.this$1.this$0).mCacheAd = abstractC18305d;
        }
        C19202e.m78157a().m78162a(new RunnableC18916f(this, z));
    }
}
