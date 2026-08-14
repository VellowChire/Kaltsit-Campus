package com.smartdigimkt.p1394r;

import com.smartdigimkt.p1292a5.AbstractC17504n;
import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMRewardedVideoAd;

/* JADX INFO: renamed from: com.smartdigimkt.r.w */
/* JADX INFO: loaded from: classes6.dex */
public final class C18530w implements InterfaceC17505o {
    final /* synthetic */ SDMRewardedVideoAd this$0;

    public C18530w(SDMRewardedVideoAd sDMRewardedVideoAd) {
        this.this$0 = sDMRewardedVideoAd;
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoadFail(AdError adError) {
        this.this$0.printAdStatusLog("request_result", "fail", adError != null ? adError.getErrorInfo() : "", adError);
        synchronized (((AbstractC17504n) this.this$0).mLock) {
            this.this$0.isLoading = false;
        }
        C19202e.m78157a().m78162a(new RunnableC18529v(this, adError));
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoaded(AbstractC17852f abstractC17852f) {
        synchronized (((AbstractC17504n) this.this$0).mLock) {
            this.this$0.isLoading = false;
            ((AbstractC17504n) this.this$0).mCacheAd = abstractC17852f;
        }
        this.this$0.printAdStatusLog("request_result", "success", "");
        C19202e.m78157a().m78162a(new RunnableC18528u(this));
    }
}
