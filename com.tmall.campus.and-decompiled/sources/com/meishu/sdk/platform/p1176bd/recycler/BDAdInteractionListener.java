package com.meishu.sdk.platform.p1176bd.recycler;

import android.text.TextUtils;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.meishu.sdk.core.p1175ad.recycler.InterfaceC15928a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: loaded from: classes5.dex */
public class BDAdInteractionListener implements NativeResponse.AdInteractionListener {
    private static final String TAG = "BDAdInteractionListener";
    private BDRecyclerAd adData;
    private BDRecyclerLoader bdRecyclerLoader;
    private InterfaceC15928a recyclerAdListener;

    public BDAdInteractionListener(InterfaceC15928a interfaceC15928a, BDRecyclerLoader bDRecyclerLoader, BDRecyclerAd bDRecyclerAd) {
        this.recyclerAdListener = interfaceC15928a;
        this.bdRecyclerLoader = bDRecyclerLoader;
        this.adData = bDRecyclerAd;
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
    public void adActReward(int i) {
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
    public void adActRewardSuccess() {
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
    public void onADExposed() {
        try {
            C16088i0.m71907a(this.bdRecyclerLoader.getSdkAdInfo(), this.adData.getAdView());
            if (this.recyclerAdListener == null || this.adData.isHasExposed()) {
                return;
            }
            this.adData.setHasExposed(true);
            this.recyclerAdListener.onAdExposure();
            BDRecyclerAd bDRecyclerAd = this.adData;
            if (bDRecyclerAd == null || bDRecyclerAd.getRecylcerAdInteractionListener() == null) {
                return;
            }
            this.adData.getRecylcerAdInteractionListener().onAdExposure();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
    public void onADExposureFailed(int i) {
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
    public void onADStatusChanged() {
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
    public void onAdClick() {
        try {
            if (this.bdRecyclerLoader.getSdkAdInfo() != null && !TextUtils.isEmpty(this.bdRecyclerLoader.getSdkAdInfo().getClk())) {
                LogUtil.m71801d(TAG, "send onClick");
                C16063a0.m71815a(this.bdRecyclerLoader.getContext().getApplicationContext(), C16078f.m71854a(this.bdRecyclerLoader.getSdkAdInfo().getClk(), this.adData), new C16087i());
                this.bdRecyclerLoader.getSdkAdInfo().getMsLoadedTime();
                this.bdRecyclerLoader.getAdLoader().getPosId();
            }
            BDRecyclerAd bDRecyclerAd = this.adData;
            if (bDRecyclerAd == null || bDRecyclerAd.getRecylcerAdInteractionListener() == null) {
                return;
            }
            this.adData.getRecylcerAdInteractionListener().onAdClicked();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
    public void onAdUnionClick() {
    }
}
