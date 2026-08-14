package com.anythink.network.qumeng;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.nativead.unitgroup.api.CustomNativeAdapter;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.AdRequestParam;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.IMultiAdRequest;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class QMATAdapter extends CustomNativeAdapter {

    /* JADX INFO: renamed from: a */
    String f19928a = "";

    /* JADX INFO: renamed from: b */
    private boolean f19929b = false;

    /* JADX INFO: renamed from: c */
    boolean f19930c;

    /* JADX INFO: renamed from: d */
    private Bundle f19931d;

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATAdapter$a */
    public class C5498a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19932a;

        public C5498a(Context context) {
            this.f19932a = context;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            QMATAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            QMATAdapter.this.m16746a(this.f19932a);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATAdapter$b */
    public class C5499b implements AdRequestParam.ADLoadListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19934a;

        public C5499b(Context context) {
            this.f19934a = context;
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
        public void onADLoaded(IMultiAdObject iMultiAdObject) {
            QMATNativeAd qMATNativeAd = new QMATNativeAd(this.f19934a, iMultiAdObject, QMATAdapter.this.f19929b);
            QMATInitManager qMATInitManager = QMATInitManager.getInstance();
            QMATAdapter qMATAdapter = QMATAdapter.this;
            qMATInitManager.handleAdLoadedCallback(qMATAdapter.f19930c, iMultiAdObject, qMATAdapter.mBiddingListener, ((ATBaseAdInternalAdapter) qMATAdapter).mLoadListener, qMATNativeAd);
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
        public void onAdFailed(String str) {
            QMATAdapter.this.notifyATLoadFail("", str);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return QMATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return QMATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19928a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return QMATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "adslot_id");
        this.f19928a = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap)) {
            notifyATLoadFail("", "slot_id is empty!");
            return;
        }
        if (map.containsKey("unit_type")) {
            this.f19929b = "1".equals((String) map.get("unit_type"));
        }
        this.f19931d = QMATInitManager.getInstance().m16750a(map2);
        QMATInitManager.getInstance().initSDK(context, map, new C5498a(context.getApplicationContext()));
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19930c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16746a(Context context) {
        QMATInitManager.getInstance().setShakeStatus();
        AdRequestParam adRequestParamBuild = new AdRequestParam.Builder().adslotID(this.f19928a).adType(3).extraBundle(this.f19931d).adLoadListener(new C5499b(context)).build();
        IMultiAdRequest iMultiAdRequestCreateAdRequest = AiClkAdManager.getInstance().createAdRequest();
        if (iMultiAdRequestCreateAdRequest != null) {
            iMultiAdRequestCreateAdRequest.invokeADV(adRequestParamBuild);
        }
    }
}
