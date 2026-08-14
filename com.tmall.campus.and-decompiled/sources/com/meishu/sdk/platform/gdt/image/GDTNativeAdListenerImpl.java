package com.meishu.sdk.platform.gdt.image;

import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.p1175ad.image.InterfaceC15916b;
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
    private static final String TAG = "GDTNativeADListenerImpl";
    private InterfaceC15916b imageADListener;

    public GDTNativeAdListenerImpl(InterfaceC15916b interfaceC15916b) {
        this.imageADListener = interfaceC15916b;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADUnifiedListener
    public void onADLoaded(List<NativeUnifiedADData> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NativeUnifiedADData> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new GDTImageAdDataAdapter(it.next(), this));
            }
            this.imageADListener.onAdLoaded(arrayList);
        }
    }

    public void onAdExposure() {
        InterfaceC15916b interfaceC15916b = this.imageADListener;
        if (interfaceC15916b != null) {
            interfaceC15916b.onAdExposure();
        }
    }

    @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
    public void onNoAD(AdError adError) {
        StringBuilder sbM71655a = C15897a.m71655a("onNoAD, code: ");
        sbM71655a.append(adError.getErrorCode());
        sbM71655a.append(", msg: ");
        sbM71655a.append(adError.getErrorMsg());
        LogUtil.m71802e(TAG, sbM71655a.toString());
        new GDTPlatformError(adError, null).post(this.imageADListener);
    }
}
