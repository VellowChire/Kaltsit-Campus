package com.smartdigimkt.p1400s;

import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1359l1.InterfaceC18170g;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferInterstitialAd;

/* JADX INFO: renamed from: com.smartdigimkt.s.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C18825p implements InterfaceC18164a, InterfaceC18170g {
    final /* synthetic */ SDMMyOfferInterstitialAd this$0;

    public C18825p(SDMMyOfferInterstitialAd sDMMyOfferInterstitialAd) {
        this.this$0 = sDMMyOfferInterstitialAd;
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onAdClick(C18183t c18183t) {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdClick();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onAdClosed() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdClose();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onAdShow(C18183t c18183t) {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdShow();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onDeeplinkCallback(boolean z) {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onDeeplinkCallback(z);
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18170g
    public void onRewarded() {
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onShowFailed(C17633f c17633f) {
        String str = c17633f != null ? c17633f.f65399b : "";
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdShowFail(AbstractC17996b.m77003a("20002", str));
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18170g
    public void onVideoAdPlayEnd() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdVideoEnd();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18170g
    public void onVideoAdPlayStart() {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdVideoStart();
        }
    }
}
