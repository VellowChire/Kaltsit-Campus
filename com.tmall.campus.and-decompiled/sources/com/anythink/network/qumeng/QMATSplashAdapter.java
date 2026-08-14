package com.anythink.network.qumeng;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashAdapter;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.AdRequestParam;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.IMultiAdRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class QMATSplashAdapter extends CustomSplashAdapter {

    /* JADX INFO: renamed from: a */
    String f19973a = "";

    /* JADX INFO: renamed from: b */
    private IMultiAdObject f19974b;

    /* JADX INFO: renamed from: c */
    boolean f19975c;

    /* JADX INFO: renamed from: d */
    private Bundle f19976d;

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATSplashAdapter$a */
    public class C5511a implements IMultiAdObject.SplashEventListener {
        public C5511a() {
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.SplashEventListener
        public void onObClicked() {
            if (((CustomSplashAdapter) QMATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) QMATSplashAdapter.this).mImpressionListener.onSplashAdClicked();
            }
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.SplashEventListener
        public void onObShow() {
            if (((CustomSplashAdapter) QMATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) QMATSplashAdapter.this).mImpressionListener.onSplashAdShow();
            }
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.SplashEventListener
        public void onObSkip() {
            ((ATBaseAdInternalAdapter) QMATSplashAdapter.this).mDismissType = 2;
            if (((CustomSplashAdapter) QMATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) QMATSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
            }
        }

        @Override // com.qumeng.advlib.core.IMultiAdObject.SplashEventListener
        public void onObTimeOver() {
            if (((CustomSplashAdapter) QMATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) QMATSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATSplashAdapter$b */
    public class C5512b implements MediationInitCallback {
        public C5512b() {
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            QMATSplashAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            QMATSplashAdapter.this.m16803a();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATSplashAdapter$c */
    public class C5513c implements AdRequestParam.ADLoadListener {
        public C5513c() {
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
        public void onADLoaded(IMultiAdObject iMultiAdObject) {
            QMATSplashAdapter.this.f19974b = iMultiAdObject;
            QMATInitManager qMATInitManager = QMATInitManager.getInstance();
            QMATSplashAdapter qMATSplashAdapter = QMATSplashAdapter.this;
            qMATInitManager.handleAdLoadedCallback(qMATSplashAdapter.f19975c, iMultiAdObject, qMATSplashAdapter.mBiddingListener, ((ATBaseAdInternalAdapter) qMATSplashAdapter).mLoadListener, new BaseAd[0]);
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
        public void onAdFailed(String str) {
            QMATSplashAdapter.this.notifyATLoadFail("", str);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return QMATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        IMultiAdObject iMultiAdObject = this.f19974b;
        if (iMultiAdObject != null) {
            iMultiAdObject.destroy();
        }
        this.f19974b = null;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(3, QMATInterstitialAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        IMultiAdObject iMultiAdObject = this.f19974b;
        return iMultiAdObject != null ? iMultiAdObject.getExtraInfo() : super.getNetworkInfoMap();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return QMATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19973a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return QMATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        IMultiAdObject iMultiAdObject = this.f19974b;
        return iMultiAdObject != null && iMultiAdObject.isValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "adslot_id");
        this.f19973a = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap)) {
            notifyATLoadFail("", "slot_id is empty!");
            return;
        }
        this.f19976d = QMATInitManager.getInstance().m16750a(map2);
        this.f19976d.putInt("countdown_time", ATInitMediation.getIntFromMap(map, "countdown", 5));
        QMATInitManager.getInstance().initSDK(context, map, new C5512b());
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        IMultiAdObject iMultiAdObject;
        if (viewGroup == null || (iMultiAdObject = this.f19974b) == null) {
            return;
        }
        iMultiAdObject.showSplashView(viewGroup, new C5511a());
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19975c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16803a() {
        QMATInitManager.getInstance().setShakeStatus();
        AdRequestParam adRequestParamBuild = new AdRequestParam.Builder().adslotID(this.f19973a).adType(6).extraBundle(this.f19976d).adLoadListener(new C5513c()).build();
        IMultiAdRequest iMultiAdRequestCreateAdRequest = AiClkAdManager.getInstance().createAdRequest();
        if (iMultiAdRequestCreateAdRequest != null) {
            iMultiAdRequestCreateAdRequest.invokeADV(adRequestParamBuild);
        }
    }
}
