package com.meishu.sdk.platform.csj.image;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.meishu.sdk.core.p1175ad.image.InterfaceC15916b;

/* JADX INFO: loaded from: classes5.dex */
public class CSJTTAdNativeWrapper {
    private InterfaceC15916b adListener;
    private String posId;
    private TTAdNative ttAdNative;

    public CSJTTAdNativeWrapper(Activity activity, String str, InterfaceC15916b interfaceC15916b) {
        this.ttAdNative = TTAdSdk.getAdManager().createAdNative(activity);
        this.posId = str;
        this.adListener = interfaceC15916b;
    }

    public void loadData() {
        this.ttAdNative.loadNativeAd(new AdSlot.Builder().setCodeId(this.posId).setSupportDeepLink(true).setImageAcceptedSize(600, 257).setNativeAdType(1).setAdCount(1).build(), new CSJNativeAdListener(this, this.adListener));
    }
}
