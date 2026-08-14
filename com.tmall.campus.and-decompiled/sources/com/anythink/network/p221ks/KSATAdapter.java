package com.anythink.network.p221ks;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.core.common.C4813k;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.anythink.nativead.unitgroup.api.CustomNativeAdapter;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.model.NativeAdExtraData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class KSATAdapter extends CustomNativeAdapter {

    /* JADX INFO: renamed from: a */
    long f19466a;

    /* JADX INFO: renamed from: e */
    String f19470e;

    /* JADX INFO: renamed from: f */
    Context f19471f;

    /* JADX INFO: renamed from: g */
    boolean f19472g;

    /* JADX INFO: renamed from: h */
    double f19473h;

    /* JADX INFO: renamed from: b */
    String f19467b = "0";

    /* JADX INFO: renamed from: c */
    boolean f19468c = false;

    /* JADX INFO: renamed from: d */
    String f19469d = "0";

    /* JADX INFO: renamed from: i */
    boolean f19474i = false;

    /* JADX INFO: renamed from: j */
    boolean f19475j = false;

    /* JADX INFO: renamed from: k */
    int f19476k = -1;

    /* JADX INFO: renamed from: l */
    int f19477l = -1;

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATAdapter$a */
    public class C5405a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f19478a;

        public C5405a(Map map) {
            this.f19478a = map;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            KSATAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            KSATAdapter kSATAdapter = KSATAdapter.this;
            kSATAdapter.m16346a(kSATAdapter.f19471f, this.f19478a, ((ATBaseAdInternalAdapter) kSATAdapter).mRequestNum);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATAdapter$b */
    public class C5406b implements KsLoadManager.DrawAdListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19480a;

        public C5406b(Context context) {
            this.f19480a = context;
        }

        @Override // com.kwad.sdk.api.KsLoadManager.DrawAdListener
        public void onDrawAdLoad(List<KsDrawAd> list) {
            double ecpm;
            if (list == null || list.isEmpty()) {
                KSATAdapter.this.notifyATLoadFail("", "kuaishou no fill");
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<KsDrawAd> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new KSATDrawAd(this.f19480a, it.next(), KSATAdapter.this.f19468c));
            }
            CustomNativeAd[] customNativeAdArr = (CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]);
            KSATAdapter kSATAdapter = KSATAdapter.this;
            if (!kSATAdapter.f19472g) {
                if (((ATBaseAdInternalAdapter) kSATAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) KSATAdapter.this).mLoadListener.onAdCacheLoaded(customNativeAdArr);
                    return;
                }
                return;
            }
            KsDrawAd ksDrawAd = list.get(0);
            if (KSATAdapter.this.mBiddingListener != null) {
                try {
                    ecpm = ksDrawAd.getECPM();
                } catch (Throwable th) {
                    th.printStackTrace();
                    ecpm = 0.0d;
                }
                if (ecpm <= 0.0d) {
                    KSATAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                    return;
                }
                KSATBiddingNotice kSATBiddingNotice = new KSATBiddingNotice(ksDrawAd);
                KSATAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", kSATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), customNativeAdArr[0]);
            }
        }

        @Override // com.kwad.sdk.api.KsLoadManager.DrawAdListener
        public void onError(int i, String str) {
            KSATAdapter.this.notifyATLoadFail(i + "", str);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATAdapter$c */
    public class C5407c implements KsLoadManager.FeedAdListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19482a;

        public C5407c(Context context) {
            this.f19482a = context;
        }

        @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
        public void onError(int i, String str) {
            KSATAdapter.this.notifyATLoadFail(i + "", str);
        }

        @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
        public void onFeedAdLoad(List<KsFeedAd> list) {
            double ecpm;
            if (list == null || list.size() == 0) {
                KSATAdapter.this.notifyATLoadFail("", "kuaishou no fill");
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<KsFeedAd> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new KSATFeedAd(this.f19482a, it.next(), KSATAdapter.this.f19468c));
            }
            CustomNativeAd[] customNativeAdArr = (CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]);
            KSATAdapter kSATAdapter = KSATAdapter.this;
            if (!kSATAdapter.f19472g) {
                if (((ATBaseAdInternalAdapter) kSATAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) KSATAdapter.this).mLoadListener.onAdCacheLoaded(customNativeAdArr);
                    return;
                }
                return;
            }
            KsFeedAd ksFeedAd = list.get(0);
            if (KSATAdapter.this.mBiddingListener != null) {
                try {
                    ecpm = ksFeedAd.getECPM();
                } catch (Throwable th) {
                    th.printStackTrace();
                    ecpm = 0.0d;
                }
                if (ecpm <= 0.0d) {
                    KSATAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                    return;
                }
                KSATBiddingNotice kSATBiddingNotice = new KSATBiddingNotice(ksFeedAd);
                KSATAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", kSATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), customNativeAdArr[0]);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATAdapter$d */
    public class C5408d implements KsLoadManager.NativeAdListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19484a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19485b;

        public C5408d(Context context, Map map) {
            this.f19484a = context;
            this.f19485b = map;
        }

        @Override // com.kwad.sdk.api.KsLoadManager.NativeAdListener
        public void onError(int i, String str) {
            KSATAdapter.this.notifyATLoadFail(i + "", str);
        }

        @Override // com.kwad.sdk.api.KsLoadManager.NativeAdListener
        public void onNativeAdLoad(List<KsNativeAd> list) {
            double ecpm;
            if (list == null || list.size() == 0) {
                KSATAdapter.this.notifyATLoadFail("", "kuaishou no fill");
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<KsNativeAd> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new KSATNativeAd(this.f19484a, it.next(), KSATAdapter.this.f19468c, this.f19485b));
            }
            CustomNativeAd[] customNativeAdArr = (CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]);
            KSATAdapter kSATAdapter = KSATAdapter.this;
            if (!kSATAdapter.f19472g) {
                if (((ATBaseAdInternalAdapter) kSATAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) KSATAdapter.this).mLoadListener.onAdCacheLoaded(customNativeAdArr);
                    return;
                }
                return;
            }
            KsNativeAd ksNativeAd = list.get(0);
            if (KSATAdapter.this.mBiddingListener != null) {
                try {
                    ecpm = ksNativeAd.getECPM();
                } catch (Throwable th) {
                    th.printStackTrace();
                    ecpm = 0.0d;
                }
                if (ecpm <= 0.0d) {
                    KSATAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                    return;
                }
                KSATBiddingNotice kSATBiddingNotice = new KSATBiddingNotice(ksNativeAd);
                KSATAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", kSATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), customNativeAdArr[0]);
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return KSATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        this.f19466a = ATInitMediation.getLongFromMap(map, "position_id");
        KSATInitManager.getInstance().m16375a(context, map, map2, aTBidRequestInfoListener, 0);
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return KSATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        try {
            return String.valueOf(this.f19466a);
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
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (!m16348a(map, map2)) {
            notifyATLoadFail("", "kuaishou app_id or position_id is empty.");
        } else {
            this.f19471f = context.getApplicationContext();
            KSATInitManager.getInstance().initSDK(context, map, new C5405a(map2));
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19472g = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16346a(Context context, Map<String, Object> map, int i) {
        int i2;
        Object obj = map.containsKey(ATAdConst.KEY.AD_WIDTH) ? map.get(ATAdConst.KEY.AD_WIDTH) : null;
        Object obj2 = map.containsKey(ATAdConst.KEY.AD_HEIGHT) ? map.get(ATAdConst.KEY.AD_HEIGHT) : null;
        KsScene.Builder builderAdNum = new KsScene.Builder(this.f19466a).adNum(this.f19472g ? 1 : Math.min(i, 5));
        NativeAdExtraData nativeAdExtraData = new NativeAdExtraData();
        Boolean boolIsShakeEnabled = ATSDKGlobalSetting.isShakeEnabled(28);
        if (boolIsShakeEnabled != null) {
            nativeAdExtraData.setEnableShake(boolIsShakeEnabled.booleanValue());
            nativeAdExtraData.setEnableRotate(boolIsShakeEnabled.booleanValue());
        } else {
            nativeAdExtraData.setEnableShake(this.f19474i);
            nativeAdExtraData.setEnableRotate(this.f19475j);
        }
        if (TextUtils.equals("0", this.f19469d) && TextUtils.equals("0", this.f19467b) && ((i2 = this.f19476k) >= 0 || this.f19477l >= 0)) {
            if (i2 >= 0) {
                nativeAdExtraData.setShowLiveStatus(i2);
            }
            int i3 = this.f19477l;
            if (i3 >= 0) {
                nativeAdExtraData.setShowLiveStyle(i3);
            }
        }
        builderAdNum.setNativeAdExtraData(nativeAdExtraData);
        if (obj != null) {
            try {
                int i4 = (int) Double.parseDouble(obj.toString());
                if (i4 > 0) {
                    builderAdNum.width(i4);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (obj2 != null) {
            try {
                int i5 = (int) Double.parseDouble(obj2.toString());
                if (i5 > 0) {
                    builderAdNum.height(i5);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        if (!TextUtils.isEmpty(this.f19470e)) {
            builderAdNum.setBidResponseV2(this.f19470e);
            builderAdNum.adNum(1);
        }
        KsScene ksSceneBuild = builderAdNum.build();
        if (TextUtils.equals("1", this.f19469d)) {
            KsAdSDK.getLoadManager().loadDrawAd(ksSceneBuild, new C5406b(context));
        } else if (TextUtils.equals("1", this.f19467b)) {
            KsAdSDK.getLoadManager().loadConfigFeedAd(ksSceneBuild, new C5407c(context));
        } else {
            KsAdSDK.getLoadManager().loadNativeAd(ksSceneBuild, new C5408d(context, map));
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m16348a(Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        String stringFromMap2 = ATInitMediation.getStringFromMap(map, "position_id");
        if (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(stringFromMap2)) {
            return false;
        }
        try {
            this.f19466a = Long.parseLong(stringFromMap2);
        } catch (NumberFormatException unused) {
        }
        this.f19467b = ATInitMediation.getStringFromMap(map, "layout_type", "0");
        if (map.containsKey("video_sound")) {
            this.f19468c = TextUtils.equals("1", ATInitMediation.getStringFromMap(map, "video_sound"));
        }
        if (ATSDKGlobalSetting.isGlobalMute != null) {
            this.f19468c = !r0.booleanValue();
        }
        this.f19469d = ATInitMediation.getStringFromMap(map, "unit_type", "0");
        this.f19473h = ATInitMediation.getDoubleFromMap(map, "anythink_gsp");
        if (map.containsKey("payload")) {
            this.f19470e = KSATInitManager.getInstance().getPayloadInfo(ATInitMediation.getStringFromMap(map, "payload"), this.f19473h);
        }
        this.f19474i = ATInitMediation.getIntFromMap(map, C4813k.f14652aG) == 1;
        this.f19475j = ATInitMediation.getIntFromMap(map, "rotate_type") == 1;
        this.f19476k = ATInitMediation.getIntFromMap(map2, KSATConst.NATIVE_SHOW_LIVE_STATUS, -1);
        this.f19477l = ATInitMediation.getIntFromMap(map2, KSATConst.NATIVE_SHOW_LIVE_STYLE, -1);
        return true;
    }
}
