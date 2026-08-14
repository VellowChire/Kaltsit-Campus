package com.anythink.network.adx;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.nativead.unitgroup.api.CustomNativeAdapter;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMNative;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.smartdigimkt.sdk.api.format.SDMNativeLoadListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AdxATAdapter extends CustomNativeAdapter {

    /* JADX INFO: renamed from: a */
    SDMNative f18986a;

    /* JADX INFO: renamed from: b */
    String f18987b;

    /* JADX INFO: renamed from: c */
    private Map<String, Object> f18988c = new HashMap();

    /* JADX INFO: renamed from: d */
    AdxATNativeAd f18989d;

    /* JADX INFO: renamed from: com.anythink.network.adx.AdxATAdapter$a */
    public class C5319a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f18990a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f18991b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f18992c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Context f18993d;

        /* JADX INFO: renamed from: com.anythink.network.adx.AdxATAdapter$a$a */
        public class a implements SDMNativeLoadListener {
            public a() {
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMNativeLoadListener
            public void onAdLoadFail(AdError adError) {
                AdxATAdapter.this.notifyATLoadFail(adError.getCode(), adError.getMessage());
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMNativeLoadListener
            public void onAdLoaded(SDMNativeAd sDMNativeAd) {
                if (sDMNativeAd == null) {
                    AdxATAdapter.this.notifyATLoadFail("", "return empty");
                    return;
                }
                C5319a c5319a = C5319a.this;
                AdxATNativeAd adxATNativeAd = new AdxATNativeAd(c5319a.f18993d, sDMNativeAd, AdxATAdapter.this);
                if (sDMNativeAd.getSDMAd() != null) {
                    adxATNativeAd.setNetworkInfoMap(sDMNativeAd.getSDMAd().getExtraInfo());
                }
                adxATNativeAd.setAdObject(AdxATAdapter.this.f18988c);
                if (((ATBaseAdInternalAdapter) AdxATAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) AdxATAdapter.this).mLoadListener.onAdCacheLoaded(adxATNativeAd);
                } else {
                    AdxATAdapter.this.f18989d = adxATNativeAd;
                }
            }
        }

        public C5319a(Map map, Context context, Map map2, Context context2) {
            this.f18990a = map;
            this.f18991b = context;
            this.f18992c = map2;
            this.f18993d = context2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            AdxATAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            String stringFromMap;
            int i;
            Map map = this.f18990a;
            int i2 = 0;
            if (map != null) {
                int intFromMap = ATInitMediation.getIntFromMap(map, ATAdConst.KEY.AD_WIDTH, 0);
                int intFromMap2 = ATInitMediation.getIntFromMap(this.f18990a, ATAdConst.KEY.AD_HEIGHT, 0);
                stringFromMap = ATInitMediation.getStringFromMap(this.f18990a, AdxATConst.NATIVE_VIDEO_AUTO_PLAY, "1");
                i2 = intFromMap;
                i = intFromMap2;
            } else {
                stringFromMap = "";
                i = 0;
            }
            AdxATAdapter adxATAdapter = AdxATAdapter.this;
            adxATAdapter.f18986a = new SDMNative(this.f18991b, adxATAdapter.f18987b);
            SDMAdRequest.Builder customEventMap = new SDMAdRequest.Builder().setExtraMap(this.f18992c).setCustomEventMap(AdxATAdapter.this.f18988c);
            if (!TextUtils.isEmpty(stringFromMap)) {
                customEventMap.setNativeVideoAutoPlay(stringFromMap);
            }
            if (i2 > 0) {
                customEventMap.setAdWidth(i2);
            }
            if (i > 0) {
                customEventMap.setAdHeight(i);
            }
            AdxATAdapter.this.f18986a.setListener(new a());
            AdxATAdapter.this.f18986a.load(customEventMap.build());
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return AdxATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        SDMNative sDMNative = this.f18986a;
        if (sDMNative != null) {
            sDMNative.destroy();
            this.f18986a = null;
        }
        if (this.f18989d != null) {
            this.f18989d = null;
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter
    public Map<String, Object> getAdExtraInfoMap() {
        return this.f18988c;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter
    public BaseAd getBaseAdObject(Context context) {
        AdxATNativeAd adxATNativeAd = this.f18989d;
        if (adxATNativeAd == null || !adxATNativeAd.isValid()) {
            return null;
        }
        return this.f18989d;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        AdxATInitManager.getInstance().m15921a(context, map, map2, aTBidRequestInfoListener, false);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return null;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return AdxATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f18987b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return AdxATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f18988c.put(SDMAdConst.EXTRA_PARAMS.E_L_PARAMS, 1);
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        Context applicationContext = context.getApplicationContext();
        String stringFromMap = ATInitMediation.getStringFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PLACEMENT_ID);
        this.f18987b = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap)) {
            notifyATLoadFail("", "placement id is empty");
        } else {
            AdxATInitManager.getInstance().initSDK(context, map, new C5319a(map2, context, map, applicationContext));
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter
    public void notifyWLInfo(int i, Map<String, Object> map) {
        SDMNative sDMNative = this.f18986a;
        AdxATInitManager.getInstance().notifyWLInfo(i, map, sDMNative != null ? sDMNative.getNativeAd() : null);
    }
}
