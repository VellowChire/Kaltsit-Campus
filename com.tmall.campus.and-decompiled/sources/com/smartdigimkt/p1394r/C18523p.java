package com.smartdigimkt.p1394r;

import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1332g4.C17995a;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1359l1.InterfaceC18170g;
import com.smartdigimkt.sdk.api.format.SDMInterstitialAd;

/* JADX INFO: renamed from: com.smartdigimkt.r.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C18523p implements InterfaceC18164a, InterfaceC18170g {
    final /* synthetic */ SDMInterstitialAd this$0;

    public C18523p(SDMInterstitialAd sDMInterstitialAd) {
        this.this$0 = sDMInterstitialAd;
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onAdClick(C18183t c18183t) {
        this.this$0.printAdStatusLog("click", "success", "");
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdClick();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onAdClosed() {
        this.this$0.printAdStatusLog("close", "success", "");
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdClose();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onAdShow(C18183t c18183t) {
        this.this$0.printAdStatusLog("impression", "success", "");
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdShow();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onDeeplinkCallback(boolean z) {
        this.this$0.printAdStatusLog("deeplink", z ? "success" : "fail", "");
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onDeeplinkCallback(z);
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18170g
    public void onRewarded() {
        this.this$0.printAdStatusLog("rewarded", "success", "");
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onShowFailed(C17633f c17633f) {
        String str = c17633f != null ? c17633f.f65399b : "";
        this.this$0.printAdStatusLog("show_failed", "fail", c17633f != null ? c17633f.m76608a() : "", new C17995a(c17633f != null ? c17633f.f65398a : "", str));
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdShowFail(AbstractC17996b.m77003a("20002", str));
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18170g
    public void onVideoAdPlayEnd() {
        this.this$0.printAdStatusLog("play_end", "success", "");
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdVideoEnd();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18170g
    public void onVideoAdPlayStart() {
        this.this$0.printAdStatusLog("play_start", "success", "");
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdVideoStart();
        }
    }
}
