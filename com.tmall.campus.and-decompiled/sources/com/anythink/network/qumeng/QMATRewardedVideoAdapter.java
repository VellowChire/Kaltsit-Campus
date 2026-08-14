package com.anythink.network.qumeng;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.network.qumeng.QMATConst;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.AdRequestParam;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.IMultiAdRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class QMATRewardedVideoAdapter extends CustomRewardVideoAdapter {

    /* JADX INFO: renamed from: a */
    String f19965a = "";

    /* JADX INFO: renamed from: b */
    private IMultiAdObject f19966b;

    /* JADX INFO: renamed from: c */
    boolean f19967c;

    /* JADX INFO: renamed from: d */
    private Bundle f19968d;

    /* JADX INFO: renamed from: e */
    Map<String, Object> f19969e;

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATRewardedVideoAdapter$a */
    public class C5508a implements AdRequestParam.ADRewardVideoListener {
        public C5508a() {
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
        public void onAdClick(Bundle bundle) {
            if (((CustomRewardVideoAdapter) QMATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) QMATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
            }
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
        public void onAdClose(Bundle bundle) {
            if (((CustomRewardVideoAdapter) QMATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) QMATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
            }
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
        public void onAdShow(Bundle bundle) {
            if (((CustomRewardVideoAdapter) QMATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) QMATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
            }
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
        public void onReward(Bundle bundle) {
            try {
                QMATRewardedVideoAdapter qMATRewardedVideoAdapter = QMATRewardedVideoAdapter.this;
                if (qMATRewardedVideoAdapter.f19969e == null) {
                    qMATRewardedVideoAdapter.f19969e = new HashMap();
                }
                if (bundle != null) {
                    HashMap map = new HashMap();
                    map.put(QMATConst.REWARD_EXTRA.REWARD_EXTRA_KEY_BUNDLE, bundle);
                    QMATRewardedVideoAdapter.this.f19969e.put(ATAdConst.REWARD_EXTRA.REWARD_INFO, map);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (((CustomRewardVideoAdapter) QMATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) QMATRewardedVideoAdapter.this).mImpressionListener.onReward();
            }
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
        public void onSkippedVideo(Bundle bundle) {
            ((ATBaseAdInternalAdapter) QMATRewardedVideoAdapter.this).mDismissType = 2;
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
        public void onVideoComplete(Bundle bundle) {
            if (((CustomRewardVideoAdapter) QMATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) QMATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
            }
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
        public void onVideoError(Bundle bundle) {
            if (((CustomRewardVideoAdapter) QMATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) QMATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayFailed("", "Callback onVideoError");
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATRewardedVideoAdapter$b */
    public class C5509b implements MediationInitCallback {
        public C5509b() {
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            QMATRewardedVideoAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            QMATRewardedVideoAdapter.this.m16785a();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.qumeng.QMATRewardedVideoAdapter$c */
    public class C5510c implements AdRequestParam.ADLoadListener {
        public C5510c() {
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
        public void onADLoaded(IMultiAdObject iMultiAdObject) {
            QMATRewardedVideoAdapter.this.f19966b = iMultiAdObject;
            if (QMATRewardedVideoAdapter.this.f19966b != null) {
                try {
                    Map<String, Object> extraInfo = QMATRewardedVideoAdapter.this.f19966b.getExtraInfo();
                    if (extraInfo != null) {
                        QMATRewardedVideoAdapter.this.f19969e = new HashMap(extraInfo);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            QMATInitManager qMATInitManager = QMATInitManager.getInstance();
            QMATRewardedVideoAdapter qMATRewardedVideoAdapter = QMATRewardedVideoAdapter.this;
            qMATInitManager.handleAdLoadedCallback(qMATRewardedVideoAdapter.f19967c, iMultiAdObject, qMATRewardedVideoAdapter.mBiddingListener, ((ATBaseAdInternalAdapter) qMATRewardedVideoAdapter).mLoadListener, new BaseAd[0]);
        }

        @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
        public void onAdFailed(String str) {
            QMATRewardedVideoAdapter.this.notifyATLoadFail("", str);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return QMATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        IMultiAdObject iMultiAdObject = this.f19966b;
        if (iMultiAdObject != null) {
            iMultiAdObject.destroy();
        }
        this.f19966b = null;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(4, QMATSplashAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19969e;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return QMATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19965a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return QMATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        IMultiAdObject iMultiAdObject = this.f19966b;
        return iMultiAdObject != null && iMultiAdObject.isValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "adslot_id");
        this.f19965a = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap)) {
            notifyATLoadFail("", "slot_id is empty!");
        } else {
            this.f19968d = QMATInitManager.getInstance().m16750a(map2);
            QMATInitManager.getInstance().initSDK(context, map, new C5509b());
        }
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        IMultiAdObject iMultiAdObject;
        if (activity == null || (iMultiAdObject = this.f19966b) == null) {
            return;
        }
        iMultiAdObject.showRewardVideo(activity, new C5508a());
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19967c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16785a() {
        QMATInitManager.getInstance().setShakeStatus();
        AdRequestParam adRequestParamBuild = new AdRequestParam.Builder().adslotID(this.f19965a).adType(4).extraBundle(this.f19968d).adLoadListener(new C5510c()).build();
        IMultiAdRequest iMultiAdRequestCreateAdRequest = AiClkAdManager.getInstance().createAdRequest();
        if (iMultiAdRequestCreateAdRequest != null) {
            iMultiAdRequestCreateAdRequest.invokeADV(adRequestParamBuild);
        }
    }
}
