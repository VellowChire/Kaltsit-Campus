package com.meishu.sdk.platform.gdt.media;

import com.meishu.sdk.core.p1175ad.media.InterfaceC15923c;
import com.meishu.sdk.core.utils.LogUtil;
import com.p1274qq.p1275e.ads.nativ.NativeADMediaListener;
import com.p1274qq.p1275e.comm.util.AdError;

/* JADX INFO: loaded from: classes5.dex */
public class GDTNativeAdMediaListenerImpl implements NativeADMediaListener {
    private static final String TAG = "GDTNativeAdMediaListene";
    private InterfaceC15923c nativeAdMediaListener;

    public GDTNativeAdMediaListenerImpl(InterfaceC15923c interfaceC15923c) {
        this.nativeAdMediaListener = interfaceC15923c;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
    public void onVideoClicked() {
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
    public void onVideoCompleted() {
        this.nativeAdMediaListener.onVideoComplete();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
    public void onVideoError(AdError adError) {
        LogUtil.m71801d(TAG, "onVideoError: ");
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
    public void onVideoInit() {
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
    public void onVideoLoaded(int i) {
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
    public void onVideoLoading() {
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
    public void onVideoPause() {
        this.nativeAdMediaListener.onVideoPause();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
    public void onVideoReady() {
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
    public void onVideoResume() {
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
    public void onVideoStart() {
        this.nativeAdMediaListener.onVideoStart();
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
    public void onVideoStop() {
    }
}
