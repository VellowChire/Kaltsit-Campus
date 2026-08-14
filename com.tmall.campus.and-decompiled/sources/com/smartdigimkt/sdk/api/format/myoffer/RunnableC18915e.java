package com.smartdigimkt.sdk.api.format.myoffer;

import com.smartdigimkt.p1371n1.C18302a;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.myoffer.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18915e implements Runnable {
    final /* synthetic */ SDMMyOfferBannerView this$0;
    final /* synthetic */ boolean val$currentRefreshStatus;

    public RunnableC18915e(SDMMyOfferBannerView sDMMyOfferBannerView, boolean z) {
        this.this$0 = sDMMyOfferBannerView;
        this.val$currentRefreshStatus = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0078 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:4:0x0007, B:6:0x000f, B:8:0x0018, B:10:0x0021, B:33:0x0081, B:13:0x0035, B:15:0x003b, B:19:0x0043, B:30:0x0070, B:32:0x0078, B:22:0x004b, B:24:0x0053, B:26:0x005b, B:28:0x006a, B:35:0x0083, B:36:0x0088), top: B:40:0x0007 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        synchronized (this.this$0.mSdmAdLoadManager) {
            try {
                if (!this.this$0.canRenderBanner) {
                    String unused = this.this$0.TAG;
                    return;
                }
                C18302a bannerCache = this.this$0.getBannerCache();
                boolean z = true;
                if (bannerCache != null) {
                    if (this.this$0.isInView()) {
                        this.this$0.canRenderBanner = false;
                        C19202e.m78157a().m78162a(new RunnableC18914d(this, bannerCache));
                    } else {
                        SDMMyOfferBannerView sDMMyOfferBannerView = this.this$0;
                        if (!sDMMyOfferBannerView.hasTouchWindow || !sDMMyOfferBannerView.isShown()) {
                            z = false;
                        }
                        String unused2 = this.this$0.TAG;
                        if (z) {
                            if (this.this$0.mBannerRefreshTimer != null) {
                                this.this$0.mBannerRefreshTimer.m76491b();
                            }
                        }
                    }
                } else if (this.this$0.isRefreshOpen() && this.this$0.mSdmAdLoadManager != null) {
                    SDMMyOfferBannerView sDMMyOfferBannerView2 = this.this$0;
                    sDMMyOfferBannerView2.load(1, sDMMyOfferBannerView2.mLastSdmAdRequest);
                    SDMMyOfferBannerView sDMMyOfferBannerView3 = this.this$0;
                    if (sDMMyOfferBannerView3.hasTouchWindow && sDMMyOfferBannerView3.isShown()) {
                        if (this.this$0.mBannerRefreshTimer != null) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
