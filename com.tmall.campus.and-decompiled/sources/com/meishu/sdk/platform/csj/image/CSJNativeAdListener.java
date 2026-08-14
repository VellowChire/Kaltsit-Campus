package com.meishu.sdk.platform.csj.image;

import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.meishu.sdk.core.p1175ad.image.InterfaceC15916b;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.csj.CSJPlatformError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CSJNativeAdListener implements TTAdNative.NativeAdListener {
    private static final String TAG = "CSJNativeAdListener";
    private CSJTTAdNativeWrapper adWrapper;
    private InterfaceC15916b meishuAdListener;

    public CSJNativeAdListener(CSJTTAdNativeWrapper cSJTTAdNativeWrapper, InterfaceC15916b interfaceC15916b) {
        this.adWrapper = cSJTTAdNativeWrapper;
        this.meishuAdListener = interfaceC15916b;
    }

    public void onAdExposure() {
        InterfaceC15916b interfaceC15916b = this.meishuAdListener;
        if (interfaceC15916b != null) {
            interfaceC15916b.onAdExposure();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeAdListener
    public void onError(int i, String str) {
        LogUtil.m71802e(TAG, "onError, code: " + i + ", msg: " + str);
        new CSJPlatformError(str, Integer.valueOf(i), null).post(this.meishuAdListener);
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeAdListener
    public void onNativeAdLoad(List<TTNativeAd> list) {
        if (list == null || this.meishuAdListener == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<TTNativeAd> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new CSJImageAdDataAdapter(it.next(), this));
        }
        this.meishuAdListener.onAdLoaded(arrayList);
    }
}
