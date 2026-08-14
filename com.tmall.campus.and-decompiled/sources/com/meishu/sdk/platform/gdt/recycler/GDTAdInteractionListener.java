package com.meishu.sdk.platform.gdt.recycler;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.LogUtil;
import com.p1274qq.p1275e.ads.nativ.NativeADEventListener;
import com.p1274qq.p1275e.comm.util.AdError;

/* JADX INFO: loaded from: classes5.dex */
public class GDTAdInteractionListener implements NativeADEventListener {
    private static final String TAG = "GDTAdInteractionListene";
    private GDTNativeUnifiedAdData adData;
    private RecylcerAdInteractionListener meishuRecylcerAdInteractionListener;

    public GDTAdInteractionListener(GDTNativeUnifiedAdData gDTNativeUnifiedAdData, RecylcerAdInteractionListener recylcerAdInteractionListener) {
        this.adData = gDTNativeUnifiedAdData;
        this.meishuRecylcerAdInteractionListener = recylcerAdInteractionListener;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
    public void onADClicked() {
        try {
            if (this.adData.getAdWrapper() != null && this.adData.getAdWrapper().getSdkAdInfo() != null) {
                LogUtil.m71801d(TAG, "send onADClicked");
                C16063a0.m71815a(AdSdk.getContext(), C16078f.m71854a(this.adData.getAdWrapper().getSdkAdInfo().getClk(), this.adData), new C16087i());
                this.adData.getAdWrapper().getSdkAdInfo().getMsLoadedTime();
                this.adData.getAdWrapper().getAdLoader().getPosId();
            }
            RecylcerAdInteractionListener recylcerAdInteractionListener = this.meishuRecylcerAdInteractionListener;
            if (recylcerAdInteractionListener != null) {
                recylcerAdInteractionListener.onAdClicked();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
    public void onADError(AdError adError) {
        try {
            LogUtil.m71802e(TAG, "onADError, code: " + adError.getErrorCode() + ", msg: " + adError.getErrorMsg());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
    public void onADExposed() {
        try {
            if (this.adData.getAdWrapper() == null || this.adData.getAdWrapper().getLoaderListener() == null || this.adData.isHasExposed()) {
                return;
            }
            this.adData.setHasExposed(true);
            this.adData.getAdWrapper().getLoaderListener().onAdExposure();
            RecylcerAdInteractionListener recylcerAdInteractionListener = this.meishuRecylcerAdInteractionListener;
            if (recylcerAdInteractionListener != null) {
                recylcerAdInteractionListener.onAdExposure();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
    public void onADStatusChanged() {
    }
}
