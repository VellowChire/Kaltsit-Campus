package com.anythink.network.myoffer;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.nativead.unitgroup.api.CustomNativeAdapter;
import com.anythink.network.adx.AdxATConst;
import com.anythink.network.adx.AdxATInitManager;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.smartdigimkt.sdk.api.format.SDMNativeLoadListener;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferNative;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MyOfferATAdapter extends CustomNativeAdapter {

    /* JADX INFO: renamed from: b */
    SDMMyOfferNative f19792b;

    /* JADX INFO: renamed from: c */
    String f19793c;

    /* JADX INFO: renamed from: e */
    MyOfferATNativeAd f19795e;

    /* JADX INFO: renamed from: a */
    private String f19791a = "";

    /* JADX INFO: renamed from: d */
    private Map<String, Object> f19794d = new HashMap();

    /* JADX INFO: renamed from: com.anythink.network.myoffer.MyOfferATAdapter$a */
    public class C5473a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f19796a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f19797b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19798c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Context f19799d;

        /* JADX INFO: renamed from: com.anythink.network.myoffer.MyOfferATAdapter$a$a */
        public class a implements SDMNativeLoadListener {
            public a() {
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMNativeLoadListener
            public void onAdLoadFail(AdError adError) {
                MyOfferATAdapter.this.notifyATLoadFail(adError.getCode(), adError.getMessage());
            }

            @Override // com.smartdigimkt.sdk.api.format.SDMNativeLoadListener
            public void onAdLoaded(SDMNativeAd sDMNativeAd) {
                if (sDMNativeAd == null) {
                    MyOfferATAdapter.this.notifyATLoadFail("", "return empty");
                    return;
                }
                MyOfferATNativeAd myOfferATNativeAd = new MyOfferATNativeAd(C5473a.this.f19799d, sDMNativeAd);
                myOfferATNativeAd.setNetworkInfoMap(MyOfferATAdapter.this.f19792b.getExtraInfoMap());
                if (((ATBaseAdInternalAdapter) MyOfferATAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) MyOfferATAdapter.this).mLoadListener.onAdCacheLoaded(myOfferATNativeAd);
                } else {
                    MyOfferATAdapter.this.f19795e = myOfferATNativeAd;
                }
            }
        }

        public C5473a(Map map, Context context, Map map2, Context context2) {
            this.f19796a = map;
            this.f19797b = context;
            this.f19798c = map2;
            this.f19799d = context2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            MyOfferATAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            String stringFromMap;
            int i;
            Map map = this.f19796a;
            int i2 = 0;
            if (map != null) {
                int intFromMap = ATInitMediation.getIntFromMap(map, ATAdConst.KEY.AD_WIDTH, 0);
                int intFromMap2 = ATInitMediation.getIntFromMap(this.f19796a, ATAdConst.KEY.AD_HEIGHT, 0);
                stringFromMap = ATInitMediation.getStringFromMap(this.f19796a, AdxATConst.NATIVE_VIDEO_AUTO_PLAY, "1");
                i2 = intFromMap;
                i = intFromMap2;
            } else {
                stringFromMap = "";
                i = 0;
            }
            MyOfferATAdapter myOfferATAdapter = MyOfferATAdapter.this;
            myOfferATAdapter.f19792b = new SDMMyOfferNative(this.f19797b, myOfferATAdapter.f19793c);
            SDMAdRequest.Builder customEventMap = new SDMAdRequest.Builder().setExtraMap(this.f19798c).setCustomEventMap(MyOfferATAdapter.this.f19794d);
            if (!TextUtils.isEmpty(stringFromMap)) {
                customEventMap.setNativeVideoAutoPlay(stringFromMap);
            }
            if (i2 > 0) {
                customEventMap.setAdWidth(i2);
            }
            if (i > 0) {
                customEventMap.setAdHeight(i);
            }
            MyOfferATAdapter.this.f19792b.setListener(new a());
            MyOfferATAdapter.this.f19792b.load(customEventMap.build());
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return AdxATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        SDMMyOfferNative sDMMyOfferNative = this.f19792b;
        if (sDMMyOfferNative != null) {
            sDMMyOfferNative.destroy();
            this.f19792b = null;
        }
        if (this.f19795e != null) {
            this.f19795e = null;
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter
    public BaseAd getBaseAdObject(Context context) {
        MyOfferATNativeAd myOfferATNativeAd = this.f19795e;
        if (myOfferATNativeAd == null || !myOfferATNativeAd.isValid()) {
            return null;
        }
        return this.f19795e;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return "MyOffer";
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19791a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return AdxATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19794d.put(SDMAdConst.EXTRA_PARAMS.E_L_PARAMS, 1);
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19791a = ATInitMediation.getStringFromMap(map, "my_oid", "");
        String stringFromMap = ATInitMediation.getStringFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PLACEMENT_ID);
        this.f19793c = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap)) {
            notifyATLoadFail("", "placement id is empty");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String stringFromMap2 = ATInitMediation.getStringFromMap(map, ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PLACEMENT_ID);
        this.f19793c = stringFromMap2;
        if (TextUtils.isEmpty(stringFromMap2)) {
            notifyATLoadFail("", "placement id is empty");
        } else {
            AdxATInitManager.getInstance().initSDK(context, map, new C5473a(map2, context, map, applicationContext));
        }
    }
}
