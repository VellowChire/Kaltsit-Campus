package com.meishu.sdk.platform.gdt.recycler;

import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.gdt.GDTPlatformError;
import com.p1274qq.p1275e.ads.nativ.NativeADUnifiedListener;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData;
import com.p1274qq.p1275e.comm.util.AdError;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GDTNativeAdListenerAdapter implements NativeADUnifiedListener {
    private static final String TAG = "GDTNativeAdListenerAdapter";
    private GDTRecyclerAdWrapper adWrapper;

    public GDTNativeAdListenerAdapter(GDTRecyclerAdWrapper gDTRecyclerAdWrapper) {
        this.adWrapper = gDTRecyclerAdWrapper;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADUnifiedListener
    public void onADLoaded(List<NativeUnifiedADData> list) {
        if (list == null || this.adWrapper.getLoaderListener() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (NativeUnifiedADData nativeUnifiedADData : list) {
            this.adWrapper.getSdkAdInfo().setEcpm(String.valueOf(nativeUnifiedADData.getECPM()));
            arrayList.add(new GDTNativeUnifiedAdData(this.adWrapper, nativeUnifiedADData));
        }
        this.adWrapper.getLoaderListener().onAdLoaded(arrayList);
    }

    @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
    public void onNoAD(AdError adError) {
        StringBuilder sbM71655a = C15897a.m71655a("onNoAD, code: ");
        sbM71655a.append(adError.getErrorCode());
        sbM71655a.append(", msg: ");
        sbM71655a.append(adError.getErrorMsg());
        LogUtil.m71802e(TAG, sbM71655a.toString());
        new GDTPlatformError(adError, this.adWrapper.getSdkAdInfo()).post(this.adWrapper.getLoaderListener());
    }
}
