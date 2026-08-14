package com.anythink.network.myoffer;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.anythink.network.adx.AdxATInitManager;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMInterstitialListener;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferInterstitialAd;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MyOfferATInterstitialAdapter extends CustomInterstitialAdapter {

    /* JADX INFO: renamed from: b */
    SDMMyOfferInterstitialAd f19812b;

    /* JADX INFO: renamed from: c */
    String f19813c;

    /* JADX INFO: renamed from: a */
    private String f19811a = "";

    /* JADX INFO: renamed from: d */
    private Map<String, Object> f19814d = new HashMap();

    /* JADX INFO: renamed from: com.anythink.network.myoffer.MyOfferATInterstitialAdapter$a */
    public class C5475a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19815a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19816b;

        /* JADX INFO: renamed from: com.anythink.network.myoffer.MyOfferATInterstitialAdapter$a$a */
        public class a implements SDMInterstitialListener {
            public a() {
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMInterstitialListener
            public void onAdClick() {
                if (((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMInterstitialListener
            public void onAdClose() {
                if (((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMInterstitialListener
            public void onAdLoadFail(AdError adError) {
                MyOfferATInterstitialAdapter.this.notifyATLoadFail(adError.getCode(), adError.getMessage());
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMInterstitialListener
            public void onAdLoaded() {
                if (((ATBaseAdInternalAdapter) MyOfferATInterstitialAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) MyOfferATInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMInterstitialListener
            public void onAdShow() {
                if (((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMInterstitialListener
            public void onAdShowFail(AdError adError) {
                if (((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoError(adError.getCode(), adError.getMessage());
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMInterstitialListener
            public void onAdVideoEnd() {
                if (((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoEnd();
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMInterstitialListener
            public void onAdVideoStart() {
                if (((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoStart();
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMInterstitialListener
            public void onDeeplinkCallback(boolean z) {
                if (((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) MyOfferATInterstitialAdapter.this).mImpressListener.onDeeplinkCallback(z);
                }
            }
        }

        public C5475a(Context context, Map map) {
            this.f19815a = context;
            this.f19816b = map;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            MyOfferATInterstitialAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            MyOfferATInterstitialAdapter myOfferATInterstitialAdapter = MyOfferATInterstitialAdapter.this;
            myOfferATInterstitialAdapter.f19812b = new SDMMyOfferInterstitialAd(this.f19815a, myOfferATInterstitialAdapter.f19813c);
            SDMAdRequest sDMAdRequestBuild = new SDMAdRequest.Builder().setExtraMap(this.f19816b).setCustomEventMap(MyOfferATInterstitialAdapter.this.f19814d).build();
            MyOfferATInterstitialAdapter.this.f19812b.setListener(new a());
            MyOfferATInterstitialAdapter.this.f19812b.load(sDMAdRequestBuild);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return AdxATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        SDMMyOfferInterstitialAd sDMMyOfferInterstitialAd = this.f19812b;
        if (sDMMyOfferInterstitialAd != null) {
            sDMMyOfferInterstitialAd.destroy();
            this.f19812b = null;
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        SDMMyOfferInterstitialAd sDMMyOfferInterstitialAd = this.f19812b;
        if (sDMMyOfferInterstitialAd != null) {
            return sDMMyOfferInterstitialAd.getExtraInfoMap();
        }
        return null;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return "MyOffer";
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19811a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return AdxATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19814d.put(SDMAdConst.EXTRA_PARAMS.E_L_PARAMS, 1);
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        SDMMyOfferInterstitialAd sDMMyOfferInterstitialAd = this.f19812b;
        if (sDMMyOfferInterstitialAd != null) {
            return sDMMyOfferInterstitialAd.isAdReady();
        }
        return false;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19811a = ATInitMediation.getStringFromMap(map, "my_oid", "");
        String stringFromMap = ATInitMediation.getStringFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PLACEMENT_ID);
        this.f19813c = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap)) {
            notifyATLoadFail("", "placement id is empty");
        } else {
            AdxATInitManager.getInstance().initSDK(context, map, new C5475a(context, map));
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        if (isAdReady()) {
            this.f19814d.put("extra_scenario", this.mScenario);
            this.f19812b.show(activity);
        }
    }
}
