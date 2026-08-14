package com.anythink.network.myoffer;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.anythink.banner.unitgroup.api.CustomBannerAdapter;
import com.anythink.banner.unitgroup.api.CustomBannerEventListener;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.network.adx.AdxATInitManager;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMBannerListener;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MyOfferATBannerAdapter extends CustomBannerAdapter {

    /* JADX INFO: renamed from: b */
    SDMMyOfferBannerView f19803b;

    /* JADX INFO: renamed from: c */
    String f19804c;

    /* JADX INFO: renamed from: a */
    private String f19802a = "";

    /* JADX INFO: renamed from: d */
    private Map<String, Object> f19805d = new HashMap();

    /* JADX INFO: renamed from: com.anythink.network.myoffer.MyOfferATBannerAdapter$a */
    public class C5474a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19806a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19807b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19808c;

        /* JADX INFO: renamed from: com.anythink.network.myoffer.MyOfferATBannerAdapter$a$a */
        public class a implements SDMBannerListener {
            public a() {
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMBannerListener
            public void onAdClick() {
                CustomBannerEventListener customBannerEventListener = MyOfferATBannerAdapter.this.mImpressionEventListener;
                if (customBannerEventListener != null) {
                    customBannerEventListener.onBannerAdClicked();
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMBannerListener
            public void onAdClose() {
                CustomBannerEventListener customBannerEventListener = MyOfferATBannerAdapter.this.mImpressionEventListener;
                if (customBannerEventListener != null) {
                    customBannerEventListener.onBannerAdClose();
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMBannerListener
            public void onAdLoadFail(AdError adError) {
                MyOfferATBannerAdapter.this.notifyATLoadFail(adError.getCode(), adError.getMessage());
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMBannerListener
            public void onAdLoaded() {
                if (((ATBaseAdInternalAdapter) MyOfferATBannerAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) MyOfferATBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMBannerListener
            public void onAdShow() {
                CustomBannerEventListener customBannerEventListener = MyOfferATBannerAdapter.this.mImpressionEventListener;
                if (customBannerEventListener != null) {
                    customBannerEventListener.onBannerAdShow();
                }
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMBannerListener
            public void onDeeplinkCallback(boolean z) {
                CustomBannerEventListener customBannerEventListener = MyOfferATBannerAdapter.this.mImpressionEventListener;
                if (customBannerEventListener != null) {
                    customBannerEventListener.onDeeplinkCallback(z);
                }
            }
        }

        public C5474a(Context context, Map map, Map map2) {
            this.f19806a = context;
            this.f19807b = map;
            this.f19808c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            MyOfferATBannerAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            MyOfferATBannerAdapter.this.f19803b = new SDMMyOfferBannerView(this.f19806a);
            MyOfferATBannerAdapter myOfferATBannerAdapter = MyOfferATBannerAdapter.this;
            myOfferATBannerAdapter.f19803b.setPlacementId(myOfferATBannerAdapter.f19804c);
            SDMAdRequest sDMAdRequestBuild = new SDMAdRequest.Builder().setExtraMap(this.f19807b).setCustomEventMap(MyOfferATBannerAdapter.this.f19805d).setAdWidth(ATInitMediation.getIntFromMap(this.f19808c, ATAdConst.KEY.AD_WIDTH, 0)).setAdHeight(ATInitMediation.getIntFromMap(this.f19808c, ATAdConst.KEY.AD_HEIGHT, 0)).setBannerRefresh(false).build();
            MyOfferATBannerAdapter.this.f19803b.setListener(new a());
            MyOfferATBannerAdapter.this.f19803b.load(sDMAdRequestBuild);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return AdxATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        SDMMyOfferBannerView sDMMyOfferBannerView = this.f19803b;
        if (sDMMyOfferBannerView != null) {
            sDMMyOfferBannerView.destroy();
            this.f19803b = null;
        }
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        return this.f19803b;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        SDMMyOfferBannerView sDMMyOfferBannerView = this.f19803b;
        if (sDMMyOfferBannerView != null) {
            return sDMMyOfferBannerView.getExtraInfoMap();
        }
        return null;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return "MyOffer";
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19802a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return AdxATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19805d.put(SDMAdConst.EXTRA_PARAMS.E_L_PARAMS, 1);
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19802a = ATInitMediation.getStringFromMap(map, "my_oid", "");
        String stringFromMap = ATInitMediation.getStringFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PLACEMENT_ID);
        this.f19804c = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap)) {
            notifyATLoadFail("", "placement id is empty");
        } else {
            AdxATInitManager.getInstance().initSDK(context, map, new C5474a(context, map, map2));
        }
    }
}
