package com.meishu.sdk.platform.gdt.media;

import com.meishu.sdk.core.p1175ad.media.InterfaceC15921a;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.gdt.GDTPlatformError;
import com.p1274qq.p1275e.ads.nativ.NativeADUnifiedListener;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData;
import com.p1274qq.p1275e.comm.util.AdError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GDTNativeAdListenerImpl implements NativeADUnifiedListener {
    private static final String TAG = "GDTNativeAdListenerImpl";
    private InterfaceC15921a nativeMediaAdListener;

    public GDTNativeAdListenerImpl(InterfaceC15921a interfaceC15921a) {
        this.nativeMediaAdListener = interfaceC15921a;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADUnifiedListener
    public void onADLoaded(List<NativeUnifiedADData> list) {
        if (this.nativeMediaAdListener == null || list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<NativeUnifiedADData> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new GDTNativeMediaAdDataAdapter(it.next()));
        }
        this.nativeMediaAdListener.onAdLoaded(arrayList);
    }

    @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
    public void onNoAD(AdError adError) {
        LogUtil.m71801d(TAG, "onNoAD: ");
        new GDTPlatformError(adError, null).post(this.nativeMediaAdListener);
    }
}
