package com.anythink.network.p221ks;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashEventListener;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.model.SplashAdExtraData;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class KSATSplashAdapter extends CustomSplashAdapter {

    /* JADX INFO: renamed from: b */
    long f19598b;

    /* JADX INFO: renamed from: c */
    KsSplashScreenAd f19599c;

    /* JADX INFO: renamed from: e */
    View f19601e;

    /* JADX INFO: renamed from: f */
    boolean f19602f;

    /* JADX INFO: renamed from: g */
    Context f19603g;

    /* JADX INFO: renamed from: h */
    String f19604h;

    /* JADX INFO: renamed from: i */
    double f19605i;

    /* JADX INFO: renamed from: k */
    private Map<String, Object> f19607k;

    /* JADX INFO: renamed from: a */
    private final String f19597a = getClass().getSimpleName();

    /* JADX INFO: renamed from: d */
    private boolean f19600d = false;

    /* JADX INFO: renamed from: j */
    boolean f19606j = false;

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATSplashAdapter$a */
    public class C5428a implements MediationInitCallback {
        public C5428a() {
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            KSATSplashAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            KSATSplashAdapter.this.m16467b();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATSplashAdapter$b */
    public class C5429b implements KsLoadManager.SplashScreenAdListener {
        public C5429b() {
        }

        @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
        public void onError(int i, String str) {
            KSATSplashAdapter.this.notifyATLoadFail(String.valueOf(i), str);
        }

        @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
        public void onRequestResult(int i) {
            if (((ATBaseAdInternalAdapter) KSATSplashAdapter.this).mLoadListener != null) {
                ((ATBaseAdInternalAdapter) KSATSplashAdapter.this).mLoadListener.onAdDataLoaded();
            }
        }

        @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
        public void onSplashScreenAdLoad(KsSplashScreenAd ksSplashScreenAd) {
            double ecpm;
            KSATSplashAdapter.this.f19599c = ksSplashScreenAd;
            if (ksSplashScreenAd != null) {
                KSATSplashAdapter.this.f19607k = KSATInitManager.getInstance().m16373a(ksSplashScreenAd.getMediaExtraInfo(), KSATSplashAdapter.this.f19607k);
            }
            KSATSplashAdapter kSATSplashAdapter = KSATSplashAdapter.this;
            if (!kSATSplashAdapter.f19606j) {
                if (((ATBaseAdInternalAdapter) kSATSplashAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) KSATSplashAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (kSATSplashAdapter.mBiddingListener != null) {
                try {
                    ecpm = ksSplashScreenAd.getECPM();
                } catch (Throwable th) {
                    th.printStackTrace();
                    ecpm = 0.0d;
                }
                if (ecpm <= 0.0d) {
                    KSATSplashAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                    return;
                }
                KSATBiddingNotice kSATBiddingNotice = new KSATBiddingNotice(ksSplashScreenAd);
                KSATSplashAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", kSATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATSplashAdapter$c */
    public class C5430c implements KsSplashScreenAd.SplashScreenAdInteractionListener {
        public C5430c() {
        }

        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
        public void onAdClicked() {
            if (((CustomSplashAdapter) KSATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) KSATSplashAdapter.this).mImpressionListener.onSplashAdClicked();
            }
        }

        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
        public void onAdShowEnd() {
            ((ATBaseAdInternalAdapter) KSATSplashAdapter.this).mDismissType = 3;
            KSATSplashAdapter kSATSplashAdapter = KSATSplashAdapter.this;
            if (kSATSplashAdapter.f19602f || ((CustomSplashAdapter) kSATSplashAdapter).mImpressionListener == null) {
                return;
            }
            KSATSplashAdapter kSATSplashAdapter2 = KSATSplashAdapter.this;
            kSATSplashAdapter2.f19602f = true;
            ((CustomSplashAdapter) kSATSplashAdapter2).mImpressionListener.onSplashAdDismiss();
        }

        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
        public void onAdShowError(int i, String str) {
            Log.e(KSATSplashAdapter.this.f19597a, "onAdShowError: " + i + ", " + str);
            ((ATBaseAdInternalAdapter) KSATSplashAdapter.this).mDismissType = 99;
            KSATSplashAdapter kSATSplashAdapter = KSATSplashAdapter.this;
            if (kSATSplashAdapter.f19602f || ((CustomSplashAdapter) kSATSplashAdapter).mImpressionListener == null) {
                return;
            }
            KSATSplashAdapter kSATSplashAdapter2 = KSATSplashAdapter.this;
            kSATSplashAdapter2.f19602f = true;
            ((CustomSplashAdapter) kSATSplashAdapter2).mImpressionListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "" + i, str));
            ((CustomSplashAdapter) KSATSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
        }

        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
        public void onAdShowStart() {
            try {
                KSATInitManager.getInstance().m16376a(KSATSplashAdapter.this.getShowId(), new WeakReference(KSATSplashAdapter.this.f19599c));
            } catch (Throwable unused) {
            }
            if (((CustomSplashAdapter) KSATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) KSATSplashAdapter.this).mImpressionListener.onSplashAdShow();
            }
        }

        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
        public void onDownloadTipsDialogCancel() {
        }

        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
        public void onDownloadTipsDialogDismiss() {
        }

        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
        public void onDownloadTipsDialogShow() {
        }

        @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
        public void onSkippedAd() {
            ((ATBaseAdInternalAdapter) KSATSplashAdapter.this).mDismissType = 2;
            KSATSplashAdapter kSATSplashAdapter = KSATSplashAdapter.this;
            if (kSATSplashAdapter.f19602f || ((CustomSplashAdapter) kSATSplashAdapter).mImpressionListener == null) {
                return;
            }
            KSATSplashAdapter kSATSplashAdapter2 = KSATSplashAdapter.this;
            kSATSplashAdapter2.f19602f = true;
            ((CustomSplashAdapter) kSATSplashAdapter2).mImpressionListener.onSplashAdDismiss();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return KSATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        this.f19599c = null;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        this.f19598b = ATInitMediation.getLongFromMap(map, "position_id");
        KSATInitManager.getInstance().m16375a(context, map, map2, aTBidRequestInfoListener, 4);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(0, KSATAdapter.class);
        map.put(3, KSATInterstitialAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19607k;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return KSATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        try {
            return String.valueOf(this.f19598b);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return KSATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        KsSplashScreenAd ksSplashScreenAd = this.f19599c;
        return ksSplashScreenAd != null && ksSplashScreenAd.isAdEnable();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (!m16464a(map, map2)) {
            notifyATLoadFail("", "kuaishou app_id or position_id is empty.");
        } else {
            this.f19603g = context.getApplicationContext();
            KSATInitManager.getInstance().initSDK(this.f19603g, map, new C5428a());
        }
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        KsSplashScreenAd ksSplashScreenAd = this.f19599c;
        if (ksSplashScreenAd != null) {
            try {
                View view = ksSplashScreenAd.getView(viewGroup.getContext().getApplicationContext(), new C5430c());
                if (this.f19600d) {
                    this.f19601e = view;
                    viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19606j = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16467b() {
        C5429b c5429b = new C5429b();
        KsScene.Builder builderAdNum = new KsScene.Builder(this.f19598b).adNum(1);
        Boolean boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(28);
        if (boolIsShakeEnabled != null) {
            SplashAdExtraData splashAdExtraData = new SplashAdExtraData();
            splashAdExtraData.setDisableRotateStatus(!boolIsShakeEnabled.booleanValue());
            splashAdExtraData.setDisableShakeStatus(!boolIsShakeEnabled.booleanValue());
            splashAdExtraData.setDisableSlideStatus(true ^ boolIsShakeEnabled.booleanValue());
            builderAdNum.setSplashExtraData(splashAdExtraData);
        }
        if (!TextUtils.isEmpty(this.f19604h)) {
            builderAdNum.setBidResponseV2(this.f19604h);
        }
        KsAdSDK.getLoadManager().loadSplashScreenAd(builderAdNum.build(), c5429b);
    }

    /* JADX INFO: renamed from: a */
    public void m16485a() {
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdClicked();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m16464a(Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        String stringFromMap2 = ATInitMediation.getStringFromMap(map, "position_id");
        if (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(stringFromMap2)) {
            return false;
        }
        try {
            this.f19598b = Long.parseLong(stringFromMap2);
        } catch (NumberFormatException unused) {
        }
        if (map.containsKey("zoomoutad_sw")) {
            this.f19600d = TextUtils.equals("2", ATInitMediation.getStringFromMap(map, "zoomoutad_sw"));
        }
        if (map.containsKey("anythink_gsp")) {
            this.f19605i = ATInitMediation.getDoubleFromMap(map, "anythink_gsp");
        }
        if (!map.containsKey("payload")) {
            return true;
        }
        this.f19604h = KSATInitManager.getInstance().getPayloadInfo(ATInitMediation.getStringFromMap(map, "payload"), this.f19605i);
        return true;
    }
}
