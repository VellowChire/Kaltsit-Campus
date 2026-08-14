package com.smartdigimkt.sdk.api.format;

import com.smartdigimkt.p1292a5.InterfaceC17505o;
import com.smartdigimkt.p1323f1.AbstractC17852f;
import com.smartdigimkt.p1323f1.C17847a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18902c implements InterfaceC17505o {
    final /* synthetic */ SDMBannerView this$0;

    public C18902c(SDMBannerView sDMBannerView) {
        this.this$0 = sDMBannerView;
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoadFail(AdError adError) {
        this.this$0.onAdStatus("request_result", "fail", adError);
        synchronized (this.this$0.mLock) {
            this.this$0.isLoading = false;
        }
        if (this.this$0.mIsRefresh) {
            return;
        }
        C19202e.m78157a().m78162a(new RunnableC18901b(this, adError));
        if (this.this$0.mSdmAdLoadManager == null || !this.this$0.isInView() || this.this$0.mBannerRefreshTimer.f65037e) {
            return;
        }
        this.this$0.mBannerRefreshTimer.m76491b();
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17505o
    public void onAdLoaded(AbstractC17852f abstractC17852f) {
        synchronized (this.this$0.mLock) {
            try {
                this.this$0.isLoading = false;
                if (abstractC17852f instanceof C17847a) {
                    SDMBannerView sDMBannerView = this.this$0;
                    if (sDMBannerView.mIsRefresh) {
                        sDMBannerView.mRefreshCacheAd = (C17847a) abstractC17852f;
                    } else {
                        sDMBannerView.mCacheAd = (C17847a) abstractC17852f;
                    }
                }
                this.this$0.onAdStatus("request_result", "success");
            } catch (Throwable th) {
                throw th;
            }
        }
        SDMBannerView sDMBannerView2 = this.this$0;
        sDMBannerView2.isShowCall = true;
        if (sDMBannerView2.mIsRefresh) {
            return;
        }
        C19202e.m78157a().m78162a(new RunnableC18900a(this));
    }
}
