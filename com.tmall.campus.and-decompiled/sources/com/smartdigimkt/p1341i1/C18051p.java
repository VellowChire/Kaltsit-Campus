package com.smartdigimkt.p1341i1;

import com.smartdigimkt.p1292a5.C17511u;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;

/* JADX INFO: renamed from: com.smartdigimkt.i1.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C18051p extends AbstractC18053r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SDMNativeAdMediaViewListener f66696a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18054s f66697b;

    public C18051p(C18054s c18054s, C17511u c17511u) {
        this.f66697b = c18054s;
        this.f66696a = c17511u;
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
    public final void onProgressUpdate(long j, long j2) {
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.f66696a;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onProgressUpdate(j, j2);
        }
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
    public final void onVideoAdComplete() {
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.f66696a;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onVideoAdComplete();
        }
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
    public final void onVideoAdStartPlay(long j) {
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.f66696a;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onVideoAdStartPlay(j);
        }
    }

    @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
    public final void onVideoError(String str, String str2) {
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.f66696a;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onVideoError(str, str2);
        }
    }
}
