package com.smartdigimkt.sdk.api.format.myoffer;

import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1371n1.AbstractC18305d;
import com.smartdigimkt.p1371n1.C18302a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.myoffer.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18913c implements InterfaceC17505o {
    final /* synthetic */ SDMMyOfferBannerView this$0;

    public C18913c(SDMMyOfferBannerView sDMMyOfferBannerView) {
        this.this$0 = sDMMyOfferBannerView;
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoadFail(AdError adError) {
        synchronized (this.this$0.mLock) {
            this.this$0.isLoading = false;
        }
        if (this.this$0.mIsRefresh) {
            return;
        }
        C19202e.m78157a().m78162a(new RunnableC18912b(this, adError));
        if (this.this$0.mSdmAdLoadManager == null || !this.this$0.isInView() || this.this$0.mBannerRefreshTimer.f65037e) {
            return;
        }
        this.this$0.mBannerRefreshTimer.m76491b();
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoaded(AbstractC18305d abstractC18305d) {
        synchronized (this.this$0.mLock) {
            try {
                this.this$0.isLoading = false;
                if (abstractC18305d instanceof C18302a) {
                    this.this$0.mCacheAd = (C18302a) abstractC18305d;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        SDMMyOfferBannerView sDMMyOfferBannerView = this.this$0;
        sDMMyOfferBannerView.isShowCall = true;
        if (sDMMyOfferBannerView.mIsRefresh) {
            return;
        }
        C19202e.m78157a().m78162a(new RunnableC18911a(this));
    }
}
