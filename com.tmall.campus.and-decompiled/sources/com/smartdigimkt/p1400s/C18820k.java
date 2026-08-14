package com.smartdigimkt.p1400s;

import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: renamed from: com.smartdigimkt.s.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C18820k implements InterfaceC18164a {
    final /* synthetic */ SDMMyOfferBannerView this$0;
    final /* synthetic */ boolean val$currentRefreshStatus;

    public C18820k(SDMMyOfferBannerView sDMMyOfferBannerView, boolean z) {
        this.this$0 = sDMMyOfferBannerView;
        this.val$currentRefreshStatus = z;
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onAdClick(C18183t c18183t) {
        if (this.this$0.mInnerBannerListener != null) {
            this.this$0.mInnerBannerListener.onBannerClicked();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onAdClosed() {
        if (this.this$0.mInnerBannerListener != null) {
            this.this$0.mInnerBannerListener.onBannerClose();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onAdShow(C18183t c18183t) {
        if (this.this$0.mInnerBannerListener != null) {
            this.this$0.mInnerBannerListener.onBannerShow(this.val$currentRefreshStatus);
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onDeeplinkCallback(boolean z) {
        if (this.this$0.mInnerBannerListener != null) {
            this.this$0.mInnerBannerListener.onDeeplinkCallback(z);
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onShowFailed(C17633f c17633f) {
    }
}
