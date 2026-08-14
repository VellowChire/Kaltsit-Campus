package com.smartdigimkt.sdk.api.format;

import com.smartdigimkt.p1323f1.C17847a;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18904e implements Runnable {
    final /* synthetic */ SDMBannerView this$0;
    final /* synthetic */ boolean val$currentRefreshStatus;

    public RunnableC18904e(SDMBannerView sDMBannerView, boolean z) {
        this.this$0 = sDMBannerView;
        this.val$currentRefreshStatus = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0081 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:4:0x0007, B:6:0x000f, B:8:0x0018, B:10:0x0021, B:13:0x002a, B:15:0x0030, B:21:0x003a, B:33:0x0079, B:35:0x0081, B:36:0x008a, B:24:0x0042, B:25:0x0054, B:27:0x005c, B:29:0x0064, B:31:0x0073, B:38:0x008c, B:39:0x0091), top: B:43:0x0007 }] */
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
                C17847a bannerCache = this.this$0.getBannerCache();
                boolean z = true;
                if (bannerCache != null) {
                    if (bannerCache != this.this$0.mRefreshCacheAd || this.this$0.isInView()) {
                        this.this$0.canRenderBanner = false;
                        C19202e.m78157a().m78162a(new RunnableC18903d(this, bannerCache));
                    } else {
                        SDMBannerView sDMBannerView = this.this$0;
                        if (!sDMBannerView.hasTouchWindow || !sDMBannerView.isShown()) {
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
                    SDMBannerView sDMBannerView2 = this.this$0;
                    sDMBannerView2.load(1, sDMBannerView2.mLastSdmAdRequest);
                    SDMBannerView sDMBannerView3 = this.this$0;
                    if (sDMBannerView3.hasTouchWindow && sDMBannerView3.isShown()) {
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
