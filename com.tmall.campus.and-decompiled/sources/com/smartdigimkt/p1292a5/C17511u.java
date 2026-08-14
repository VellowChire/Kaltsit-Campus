package com.smartdigimkt.p1292a5;

import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;

/* JADX INFO: renamed from: com.smartdigimkt.a5.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C17511u implements SDMNativeAdMediaViewListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SDMNativeAdMediaViewListener f65057a;

    public C17511u(SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        this.f65057a = sDMNativeAdMediaViewListener;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
    public final void onProgressUpdate(long j, long j2) {
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.f65057a;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onProgressUpdate(j, j2);
        }
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
    public final void onVideoAdComplete() {
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.f65057a;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onVideoAdComplete();
        }
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
    public final void onVideoAdStartPlay(long j) {
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.f65057a;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onVideoAdStartPlay(j);
        }
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
    public final void onVideoError(String str, String str2) {
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.f65057a;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onVideoError(str, str2);
        }
    }
}
