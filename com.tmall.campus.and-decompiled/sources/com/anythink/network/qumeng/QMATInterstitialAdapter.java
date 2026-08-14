package com.anythink.network.qumeng;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.AdRequestParam;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.IMultiAdRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class QMATInterstitialAdapter extends CustomInterstitialAdapter {

    /* JADX INFO: renamed from: a */
    String f19946a = "";

    /* JADX INFO: renamed from: b */
    private IMultiAdObject f19947b;

    /* JADX INFO: renamed from: c */
    boolean f19948c;

    /* JADX INFO: renamed from: d */
    private Bundle f19949d;

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATInterstitialAdapter$a */
    public class C5501a implements AdRequestParam.ADInteractionListener {
        public C5501a() {
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
        public void onADExposed() {
            if (((CustomInterstitialAdapter) QMATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) QMATInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
            }
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
        public void onAdClick() {
            if (((CustomInterstitialAdapter) QMATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) QMATInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
            }
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADInteractionListener
        public void onAdClose(Bundle bundle) {
            if (((CustomInterstitialAdapter) QMATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) QMATInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
            }
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
        public void onAdFailed(String str) {
            if (((CustomInterstitialAdapter) QMATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) QMATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoError("", "Callback VideoError");
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATInterstitialAdapter$b */
    public class C5502b implements MediationInitCallback {
        public C5502b() {
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            QMATInterstitialAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            QMATInterstitialAdapter.this.m16753a();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATInterstitialAdapter$c */
    public class C5503c implements AdRequestParam.ADLoadListener {
        public C5503c() {
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
        public void onADLoaded(IMultiAdObject iMultiAdObject) {
            QMATInterstitialAdapter.this.f19947b = iMultiAdObject;
            QMATInitManager qMATInitManager = QMATInitManager.getInstance();
            QMATInterstitialAdapter qMATInterstitialAdapter = QMATInterstitialAdapter.this;
            qMATInitManager.handleAdLoadedCallback(qMATInterstitialAdapter.f19948c, iMultiAdObject, qMATInterstitialAdapter.mBiddingListener, ((ATBaseAdInternalAdapter) qMATInterstitialAdapter).mLoadListener, new BaseAd[0]);
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
        public void onAdFailed(String str) {
            QMATInterstitialAdapter.this.notifyATLoadFail("", str);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return QMATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        IMultiAdObject iMultiAdObject = this.f19947b;
        if (iMultiAdObject != null) {
            iMultiAdObject.destroy();
        }
        this.f19947b = null;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(4, QMATSplashAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        IMultiAdObject iMultiAdObject = this.f19947b;
        if (iMultiAdObject != null) {
            return iMultiAdObject.getExtraInfo();
        }
        return null;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return QMATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19946a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return QMATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        IMultiAdObject iMultiAdObject = this.f19947b;
        return iMultiAdObject != null && iMultiAdObject.isValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "adslot_id");
        this.f19946a = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap)) {
            notifyATLoadFail("", "slot_id is empty!");
        } else {
            this.f19949d = QMATInitManager.getInstance().m16750a(map2);
            QMATInitManager.getInstance().initSDK(context, map, new C5502b());
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        IMultiAdObject iMultiAdObject;
        if (activity == null || (iMultiAdObject = this.f19947b) == null) {
            return;
        }
        iMultiAdObject.showInteractionAd(activity, new C5501a());
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19948c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16753a() {
        QMATInitManager.getInstance().setShakeStatus();
        AdRequestParam adRequestParamBuild = new AdRequestParam.Builder().adslotID(this.f19946a).adType(2).extraBundle(this.f19949d).adLoadListener(new C5503c()).build();
        IMultiAdRequest iMultiAdRequestCreateAdRequest = AiClkAdManager.getInstance().createAdRequest();
        if (iMultiAdRequestCreateAdRequest != null) {
            iMultiAdRequestCreateAdRequest.invokeADV(adRequestParamBuild);
        }
    }
}
