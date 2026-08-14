package com.smartdigimkt.p1292a5;

import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.sdk.api.format.SDMNativeAdListener;

/* JADX INFO: renamed from: com.smartdigimkt.a5.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C17509s implements InterfaceC18164a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SDMNativeAdListener f65055a;

    public C17509s(SDMNativeAdListener sDMNativeAdListener) {
        this.f65055a = sDMNativeAdListener;
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onAdClick(C18183t c18183t) {
        SDMNativeAdListener sDMNativeAdListener = this.f65055a;
        if (sDMNativeAdListener != null) {
            sDMNativeAdListener.onAdClick();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onAdClosed() {
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onAdShow(C18183t c18183t) {
        SDMNativeAdListener sDMNativeAdListener = this.f65055a;
        if (sDMNativeAdListener != null) {
            sDMNativeAdListener.onAdShow();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onDeeplinkCallback(boolean z) {
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public final void onShowFailed(C17633f c17633f) {
    }
}
