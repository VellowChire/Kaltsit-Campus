package com.anythink.network.adx;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashAdapter;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMAd;
import com.smartdigimkt.sdk.api.format.SDMSplashAd;
import com.smartdigimkt.sdk.api.format.SDMSplashAdExtraInfo;
import com.smartdigimkt.sdk.api.format.SDMSplashListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AdxATSplashAdapter extends CustomSplashAdapter {

    /* JADX INFO: renamed from: a */
    SDMSplashAd f19041a;

    /* JADX INFO: renamed from: b */
    String f19042b;

    /* JADX INFO: renamed from: c */
    private Map<String, Object> f19043c = new HashMap();

    /* JADX INFO: renamed from: com.anythink.network.adx.AdxATSplashAdapter$a */
    public class C5328a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19044a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19045b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19046c;

        /* JADX INFO: renamed from: com.anythink.network.adx.AdxATSplashAdapter$a$a */
        public class a implements SDMSplashListener {
            public a() {
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMSplashListener
            public void onAdClick() {
                if (((CustomSplashAdapter) AdxATSplashAdapter.this).mImpressionListener != null) {
                    ((CustomSplashAdapter) AdxATSplashAdapter.this).mImpressionListener.onSplashAdClicked();
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMSplashListener
            public void onAdClose(SDMSplashAdExtraInfo sDMSplashAdExtraInfo) {
                if (sDMSplashAdExtraInfo != null) {
                    ((ATBaseAdInternalAdapter) AdxATSplashAdapter.this).mDismissType = sDMSplashAdExtraInfo.getDismissType();
                }
                if (((CustomSplashAdapter) AdxATSplashAdapter.this).mImpressionListener != null) {
                    ((CustomSplashAdapter) AdxATSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMSplashListener
            public void onAdLoadFail(AdError adError) {
                AdxATSplashAdapter.this.notifyATLoadFail(adError.getCode(), adError.getMessage());
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMSplashListener
            public void onAdLoadTimeout() {
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMSplashListener
            public void onAdLoaded(boolean z) {
                if (((ATBaseAdInternalAdapter) AdxATSplashAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) AdxATSplashAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMSplashListener
            public void onAdShow() {
                if (((CustomSplashAdapter) AdxATSplashAdapter.this).mImpressionListener != null) {
                    ((CustomSplashAdapter) AdxATSplashAdapter.this).mImpressionListener.onSplashAdShow();
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMSplashListener
            public void onAdShowFail(AdError adError) {
                if (((CustomSplashAdapter) AdxATSplashAdapter.this).mImpressionListener != null) {
                    ((CustomSplashAdapter) AdxATSplashAdapter.this).mImpressionListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, adError.getCode(), adError.getMessage()));
                    ((CustomSplashAdapter) AdxATSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMSplashListener
            public void onDeeplinkCallback(boolean z) {
                if (((CustomSplashAdapter) AdxATSplashAdapter.this).mImpressionListener != null) {
                    ((CustomSplashAdapter) AdxATSplashAdapter.this).mImpressionListener.onDeeplinkCallback(z);
                }
            }
        }

        public C5328a(Context context, Map map, Map map2) {
            this.f19044a = context;
            this.f19045b = map;
            this.f19046c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            AdxATSplashAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            AdxATSplashAdapter adxATSplashAdapter = AdxATSplashAdapter.this;
            adxATSplashAdapter.f19041a = new SDMSplashAd(this.f19044a, adxATSplashAdapter.f19042b, ((ATBaseAdInternalAdapter) adxATSplashAdapter).mFetchAdTimeout);
            SDMAdRequest sDMAdRequestBuild = new SDMAdRequest.Builder().setExtraMap(this.f19045b).setCustomEventMap(AdxATSplashAdapter.this.f19043c).setAdWidth(ATInitMediation.getIntFromMap(this.f19046c, ATAdConst.KEY.AD_WIDTH, 0)).setAdHeight(ATInitMediation.getIntFromMap(this.f19046c, ATAdConst.KEY.AD_HEIGHT, 0)).build();
            AdxATSplashAdapter.this.f19041a.setListener(new a());
            AdxATSplashAdapter.this.f19041a.load(sDMAdRequestBuild);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return AdxATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        SDMSplashAd sDMSplashAd = this.f19041a;
        if (sDMSplashAd != null) {
            sDMSplashAd.destroy();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter
    public Map<String, Object> getAdExtraInfoMap() {
        return this.f19043c;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        AdxATInitManager.getInstance().m15921a(context, map, map2, aTBidRequestInfoListener, false);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        SDMAd sDMAd;
        SDMSplashAd sDMSplashAd = this.f19041a;
        if (sDMSplashAd == null || (sDMAd = sDMSplashAd.getSDMAd()) == null) {
            return null;
        }
        return sDMAd.getExtraInfo();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return AdxATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19042b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return AdxATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19043c.put(SDMAdConst.EXTRA_PARAMS.E_L_PARAMS, 1);
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        SDMSplashAd sDMSplashAd = this.f19041a;
        if (sDMSplashAd != null) {
            return sDMSplashAd.isAdReady();
        }
        return false;
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public boolean isSupportCustomSkipView() {
        SDMSplashAd sDMSplashAd = this.f19041a;
        return sDMSplashAd != null && sDMSplashAd.isSupportCustomSkipView();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PLACEMENT_ID);
        this.f19042b = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap)) {
            notifyATLoadFail("", "placement id is empty");
        } else {
            AdxATInitManager.getInstance().initSDK(context, map, new C5328a(context, map, map2));
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter
    public void notifyWLInfo(int i, Map<String, Object> map) {
        AdxATInitManager.getInstance().notifyWLInfo(i, map, this.f19041a);
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        if (this.f19041a != null) {
            if (isCustomSkipView()) {
                this.f19043c.put(SDMAdConst.EXTRA_PARAMS.SHOW_HIDE_SPLASH_SKIP_VIEW, Boolean.TRUE);
            }
            this.f19041a.show(viewGroup);
        }
    }
}
