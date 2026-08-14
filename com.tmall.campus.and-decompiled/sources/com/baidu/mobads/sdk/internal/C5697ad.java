package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.BaiduNativeManager;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.XAdNativeResponse;
import com.baidu.mobads.sdk.internal.C5796g;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ad */
/* JADX INFO: loaded from: classes2.dex */
public class C5697ad implements C5796g.a {

    /* JADX INFO: renamed from: a */
    private BaiduNativeManager.FeedAdListener f21022a;

    public C5697ad(BaiduNativeManager.FeedAdListener feedAdListener) {
        this.f21022a = feedAdListener;
    }

    @Override // com.baidu.mobads.sdk.internal.C5796g.a
    /* JADX INFO: renamed from: a */
    public void mo17912a(List<NativeResponse> list) {
        BaiduNativeManager.FeedAdListener feedAdListener = this.f21022a;
        if (feedAdListener != null) {
            feedAdListener.onNativeLoad(list);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.C5796g.a
    /* JADX INFO: renamed from: a */
    public void mo17909a(int i, String str, NativeResponse nativeResponse) {
        BaiduNativeManager.FeedAdListener feedAdListener = this.f21022a;
        if (feedAdListener != null) {
            feedAdListener.onNoAd(i, str, nativeResponse);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.C5796g.a
    /* JADX INFO: renamed from: b */
    public void mo17914b(int i, String str, NativeResponse nativeResponse) {
        BaiduNativeManager.FeedAdListener feedAdListener = this.f21022a;
        if (feedAdListener != null) {
            feedAdListener.onNativeFail(i, str, nativeResponse);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.C5796g.a
    /* JADX INFO: renamed from: a */
    public void mo17910a(NativeResponse nativeResponse) {
        if (nativeResponse instanceof XAdNativeResponse) {
            ((XAdNativeResponse) nativeResponse).onADExposed();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.C5796g.a
    /* JADX INFO: renamed from: a */
    public void mo17911a(NativeResponse nativeResponse, int i) {
        if (nativeResponse instanceof XAdNativeResponse) {
            ((XAdNativeResponse) nativeResponse).onADExposureFailed(i);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.C5796g.a
    /* JADX INFO: renamed from: b */
    public void mo17915b(NativeResponse nativeResponse) {
        BaiduNativeManager.FeedAdListener feedAdListener = this.f21022a;
        if (feedAdListener != null && (feedAdListener instanceof BaiduNativeManager.PortraitVideoAdListener)) {
            ((BaiduNativeManager.PortraitVideoAdListener) feedAdListener).onAdClick();
        } else if (nativeResponse instanceof XAdNativeResponse) {
            ((XAdNativeResponse) nativeResponse).onAdClick();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.C5796g.a
    /* JADX INFO: renamed from: a */
    public void mo17908a() {
        BaiduNativeManager.FeedAdListener feedAdListener = this.f21022a;
        if (feedAdListener != null) {
            feedAdListener.onLpClosed();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.C5796g.a
    /* JADX INFO: renamed from: b */
    public void mo17913b() {
        BaiduNativeManager.FeedAdListener feedAdListener = this.f21022a;
        if (feedAdListener != null) {
            feedAdListener.onVideoDownloadSuccess();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.C5796g.a
    /* JADX INFO: renamed from: c */
    public void mo17916c() {
        BaiduNativeManager.FeedAdListener feedAdListener = this.f21022a;
        if (feedAdListener != null) {
            feedAdListener.onVideoDownloadFailed();
        }
    }
}
