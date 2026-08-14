package com.anythink.network.p221ks;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.anythink.banner.unitgroup.api.CustomBannerAdapter;
import com.anythink.banner.unitgroup.api.CustomBannerEventListener;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDKUtils;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsBannerAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class KSATBannerAdapter extends CustomBannerAdapter {

    /* JADX INFO: renamed from: k */
    static final String f19487k = "KSATBannerAdapter";

    /* JADX INFO: renamed from: a */
    long f19488a;

    /* JADX INFO: renamed from: b */
    String f19489b;

    /* JADX INFO: renamed from: c */
    int f19490c;

    /* JADX INFO: renamed from: d */
    KsLoadManager.BannerAdListener f19491d;

    /* JADX INFO: renamed from: e */
    KsBannerAd.BannerAdInteractionListener f19492e;

    /* JADX INFO: renamed from: f */
    View f19493f;

    /* JADX INFO: renamed from: g */
    boolean f19494g;

    /* JADX INFO: renamed from: h */
    String f19495h;

    /* JADX INFO: renamed from: i */
    double f19496i;

    /* JADX INFO: renamed from: j */
    private Map<String, Object> f19497j;

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATBannerAdapter$a */
    public class C5409a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19498a;

        public C5409a(Context context) {
            this.f19498a = context;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            KSATBannerAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            KSATBannerAdapter.this.m16357a(this.f19498a);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATBannerAdapter$b */
    public class C5410b implements KsLoadManager.BannerAdListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19500a;

        /* JADX INFO: renamed from: com.anythink.network.ks.KSATBannerAdapter$b$a */
        public class a implements KsBannerAd.BannerAdInteractionListener {
            public a() {
            }

            @Override // com.kwad.sdk.api.KsBannerAd.BannerAdInteractionListener
            public void onAdClicked() {
                CustomBannerEventListener customBannerEventListener = KSATBannerAdapter.this.mImpressionEventListener;
                if (customBannerEventListener != null) {
                    customBannerEventListener.onBannerAdClicked();
                }
            }

            @Override // com.kwad.sdk.api.KsBannerAd.BannerAdInteractionListener
            public void onAdClose() {
                CustomBannerEventListener customBannerEventListener = KSATBannerAdapter.this.mImpressionEventListener;
                if (customBannerEventListener != null) {
                    customBannerEventListener.onBannerAdClose();
                }
            }

            @Override // com.kwad.sdk.api.KsBannerAd.BannerAdInteractionListener
            public void onAdShow() {
                CustomBannerEventListener customBannerEventListener = KSATBannerAdapter.this.mImpressionEventListener;
                if (customBannerEventListener != null) {
                    customBannerEventListener.onBannerAdShow();
                }
            }

            @Override // com.kwad.sdk.api.KsBannerAd.BannerAdInteractionListener
            public void onAdShowError(int i, String str) {
                Log.e(KSATBannerAdapter.f19487k, "onAdShowError: " + i + ", " + str);
            }
        }

        public C5410b(Context context) {
            this.f19500a = context;
        }

        @Override // com.kwad.sdk.api.KsLoadManager.BannerAdListener
        public void onBannerAdLoad(KsBannerAd ksBannerAd) {
            double ecpm;
            if (ksBannerAd == null) {
                KSATBannerAdapter.this.notifyATLoadFail("", "Kuaishou banner ad is null");
                return;
            }
            KSATBannerAdapter.this.f19497j = KSATInitManager.getInstance().m16373a(ksBannerAd.getMediaExtraInfo(), KSATBannerAdapter.this.f19497j);
            KsAdVideoPlayConfig ksAdVideoPlayConfigBuild = new KsAdVideoPlayConfig.Builder().build();
            KSATBannerAdapter.this.f19492e = new a();
            KSATBannerAdapter kSATBannerAdapter = KSATBannerAdapter.this;
            kSATBannerAdapter.f19493f = ksBannerAd.getView(this.f19500a, kSATBannerAdapter.f19492e, ksAdVideoPlayConfigBuild);
            KSATBannerAdapter kSATBannerAdapter2 = KSATBannerAdapter.this;
            if (kSATBannerAdapter2.f19493f == null) {
                kSATBannerAdapter2.notifyATLoadFail("", "Kuaishou: banner view is null");
                return;
            }
            KSATBannerAdapter.this.f19493f.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            KSATBannerAdapter kSATBannerAdapter3 = KSATBannerAdapter.this;
            if (!kSATBannerAdapter3.f19494g) {
                if (((ATBaseAdInternalAdapter) kSATBannerAdapter3).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) KSATBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (kSATBannerAdapter3.mBiddingListener != null) {
                try {
                    ecpm = ksBannerAd.getECPM();
                } catch (Throwable th) {
                    th.printStackTrace();
                    ecpm = 0.0d;
                }
                if (ecpm <= 0.0d) {
                    KSATBannerAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                    return;
                }
                KSATBiddingNotice kSATBiddingNotice = new KSATBiddingNotice(ksBannerAd);
                KSATBannerAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", kSATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // com.kwad.sdk.api.KsLoadManager.BannerAdListener
        public void onError(int i, String str) {
            KSATBannerAdapter.this.notifyATLoadFail(String.valueOf(i), str);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return KSATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        this.f19491d = null;
        this.f19492e = null;
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        return this.f19493f;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        KSATInitManager.getInstance().m16375a(context, map, map2, aTBidRequestInfoListener, 2);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(0, KSATAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19497j;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return KSATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        try {
            return String.valueOf(this.f19488a);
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
        if (!m16359a(context, map, map2)) {
            notifyATLoadFail("", "kuaishou app_id or position_id is empty.");
        } else {
            Context applicationContext = context.getApplicationContext();
            KSATInitManager.getInstance().initSDK(applicationContext, map, new C5409a(applicationContext));
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19494g = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16357a(Context context) {
        KsScene.Builder builder = new KsScene.Builder(this.f19488a);
        if (this.f19490c > 0) {
            builder.width(this.f19490c);
        }
        if (!TextUtils.isEmpty(this.f19495h)) {
            builder.setBidResponseV2(this.f19495h);
        }
        KsScene ksSceneBuild = builder.build();
        this.f19491d = new C5410b(context);
        KsAdSDK.getLoadManager().loadBannerAd(ksSceneBuild, this.f19491d);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m16359a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        String stringFromMap2 = ATInitMediation.getStringFromMap(map, "position_id");
        byte b = 0;
        if (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(stringFromMap2)) {
            return false;
        }
        try {
            this.f19488a = Long.parseLong(stringFromMap2);
        } catch (NumberFormatException unused) {
        }
        int intFromMap = ATInitMediation.getIntFromMap(map2, ATAdConst.KEY.AD_WIDTH, 0);
        if (intFromMap > 0) {
            this.f19490c = intFromMap;
        } else {
            String stringFromMap3 = ATInitMediation.getStringFromMap(map, "size", AbstractC4683y.f13662a);
            int iHashCode = stringFromMap3.hashCode();
            if (iHashCode == -559800631) {
                if (stringFromMap3.equals("300x130")) {
                    b = 2;
                }
                if (b == 0) {
                }
            } else if (iHashCode == 1505962662) {
                if (!stringFromMap3.equals("300x45")) {
                }
                if (b == 0) {
                }
            } else if (iHashCode != 1505962755) {
                b = (iHashCode == 1507809704 && stringFromMap3.equals("320x45")) ? (byte) 3 : (byte) -1;
                if (b == 0 && b != 1 && b != 2) {
                    this.f19490c = ATSDKUtils.dip2px(context, 320.0f);
                } else {
                    this.f19490c = ATSDKUtils.dip2px(context, 300.0f);
                }
            } else {
                if (stringFromMap3.equals("300x75")) {
                    b = 1;
                }
                if (b == 0) {
                    this.f19490c = ATSDKUtils.dip2px(context, 300.0f);
                }
            }
        }
        if (map.containsKey("anythink_gsp")) {
            this.f19496i = ATInitMediation.getDoubleFromMap(map, "anythink_gsp");
        }
        if (map.containsKey("payload")) {
            this.f19495h = KSATInitManager.getInstance().getPayloadInfo(ATInitMediation.getStringFromMap(map, "payload"), this.f19496i);
        }
        return true;
    }
}
