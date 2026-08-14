package com.anythink.network.gdt;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingListenerExt;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListenerExt;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialAD;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmCallBack;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.listeners.ADRewardListener;
import com.p1274qq.p1275e.comm.util.AdError;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class GDTATInterstitialAdapter extends CustomInterstitialAdapter implements UnifiedInterstitialMediaListener {
    public static String TAG = "GDTATInterstitialAdapter";

    /* JADX INFO: renamed from: a */
    UnifiedInterstitialAD f19380a;

    /* JADX INFO: renamed from: b */
    String f19381b;

    /* JADX INFO: renamed from: c */
    String f19382c;

    /* JADX INFO: renamed from: d */
    String f19383d;

    /* JADX INFO: renamed from: f */
    String f19385f;

    /* JADX INFO: renamed from: g */
    boolean f19386g;

    /* JADX INFO: renamed from: h */
    boolean f19387h;

    /* JADX INFO: renamed from: i */
    private Map<String, Object> f19388i;

    /* JADX INFO: renamed from: e */
    int f19384e = 0;

    /* JADX INFO: renamed from: j */
    private boolean f19389j = false;

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATInterstitialAdapter$a */
    public class C5387a implements UnifiedInterstitialADListener {

        /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATInterstitialAdapter$a$a */
        public class a implements DownloadConfirmListener {
            public a() {
            }

            @Override // com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener
            public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
                if (((CustomInterstitialAdapter) GDTATInterstitialAdapter.this).mImpressListener != null) {
                    GDTDownloadFirmInfo gDTDownloadFirmInfo = new GDTDownloadFirmInfo();
                    gDTDownloadFirmInfo.appInfoUrl = str;
                    gDTDownloadFirmInfo.scenes = i;
                    gDTDownloadFirmInfo.confirmCallBack = downloadConfirmCallBack;
                    ((CustomInterstitialAdapter) GDTATInterstitialAdapter.this).mImpressListener.onDownloadConfirm(activity, gDTDownloadFirmInfo);
                }
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATInterstitialAdapter$a$b */
        public class b implements ADRewardListener {
            public b() {
            }

            @Override // com.p1274qq.p1275e.comm.listeners.ADRewardListener
            public void onReward(Map<String, Object> map) {
                String str = GDTATInterstitialAdapter.TAG;
                Objects.toString(map);
                if (GDTATInterstitialAdapter.this.f19388i == null) {
                    GDTATInterstitialAdapter.this.f19388i = new HashMap();
                }
                GDTATInterstitialAdapter.this.f19388i.put(ATAdConst.REWARD_EXTRA.REWARD_INFO, map);
                if (((CustomInterstitialAdapter) GDTATInterstitialAdapter.this).mImpressListener != null) {
                    ((CustomInterstitialAdapter) GDTATInterstitialAdapter.this).mImpressListener.onInterstitialAdReward();
                }
            }
        }

        public C5387a() {
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onADClicked() {
            String str = GDTATInterstitialAdapter.TAG;
            if (((CustomInterstitialAdapter) GDTATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) GDTATInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
            }
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onADClosed() {
            String str = GDTATInterstitialAdapter.TAG;
            GDTATInitManager.getInstance().m16233b();
            GDTATInterstitialAdapter.this.m16238a();
            UnifiedInterstitialAD unifiedInterstitialAD = GDTATInterstitialAdapter.this.f19380a;
            if (unifiedInterstitialAD != null) {
                unifiedInterstitialAD.destroy();
            }
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onADExposure() {
            String str = GDTATInterstitialAdapter.TAG;
            try {
                GDTATInitManager.getInstance().m16232a(GDTATInterstitialAdapter.this.getShowId(), new WeakReference(GDTATInterstitialAdapter.this.f19380a));
            } catch (Throwable unused) {
            }
            if (((CustomInterstitialAdapter) GDTATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) GDTATInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
            }
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onADLeftApplication() {
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onADOpened() {
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onADReceive() {
            UnifiedInterstitialAD unifiedInterstitialAD;
            GDTATInterstitialAdapter gDTATInterstitialAdapter = GDTATInterstitialAdapter.this;
            UnifiedInterstitialAD unifiedInterstitialAD2 = gDTATInterstitialAdapter.f19380a;
            if (unifiedInterstitialAD2 != null && gDTATInterstitialAdapter.f19386g) {
                unifiedInterstitialAD2.setDownloadConfirmListener(new a());
            }
            GDTATInterstitialAdapter gDTATInterstitialAdapter2 = GDTATInterstitialAdapter.this;
            if (gDTATInterstitialAdapter2.f19380a != null) {
                gDTATInterstitialAdapter2.m16244b();
            }
            try {
                UnifiedInterstitialAD unifiedInterstitialAD3 = GDTATInterstitialAdapter.this.f19380a;
                if (unifiedInterstitialAD3 != null) {
                    unifiedInterstitialAD3.setRewardListener(new b());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            GDTATInterstitialAdapter gDTATInterstitialAdapter3 = GDTATInterstitialAdapter.this;
            if (!gDTATInterstitialAdapter3.f19387h) {
                if (((ATBaseAdInternalAdapter) gDTATInterstitialAdapter3).mLoadListener instanceof ATCustomLoadListenerExt) {
                    ((ATCustomLoadListenerExt) ((ATBaseAdInternalAdapter) GDTATInterstitialAdapter.this).mLoadListener).onAdDataLoadedWithAds(new BaseAd[0]);
                }
            } else {
                if (!(gDTATInterstitialAdapter3.mBiddingListener instanceof ATBiddingListenerExt) || (unifiedInterstitialAD = gDTATInterstitialAdapter3.f19380a) == null) {
                    return;
                }
                double ecpm = unifiedInterstitialAD.getECPM();
                GDTATBiddingNotice gDTATBiddingNotice = new GDTATBiddingNotice(GDTATInterstitialAdapter.this.f19380a);
                ((ATBiddingListenerExt) GDTATInterstitialAdapter.this.mBiddingListener).onC2SBiddingResultWithData(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", gDTATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onNoAD(AdError adError) {
            GDTATInterstitialAdapter.this.notifyATLoadFail(String.valueOf(adError.getErrorCode()), adError.getErrorMsg());
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onRenderFail() {
            GDTATInterstitialAdapter.this.notifyATLoadFail("", "GDT: onRenderFail()");
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onRenderSuccess() {
            GDTATInterstitialAdapter gDTATInterstitialAdapter = GDTATInterstitialAdapter.this;
            if (gDTATInterstitialAdapter.f19380a == null) {
                gDTATInterstitialAdapter.notifyATLoadFail("", "onRenderSuccess mUnifiedInterstitialAd is null");
                return;
            }
            gDTATInterstitialAdapter.m16244b();
            GDTATInterstitialAdapter gDTATInterstitialAdapter2 = GDTATInterstitialAdapter.this;
            if (!gDTATInterstitialAdapter2.f19387h) {
                if (((ATBaseAdInternalAdapter) gDTATInterstitialAdapter2).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) GDTATInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            } else if (gDTATInterstitialAdapter2.mBiddingListener != null) {
                double ecpm = gDTATInterstitialAdapter2.f19380a.getECPM();
                GDTATBiddingNotice gDTATBiddingNotice = new GDTATBiddingNotice(GDTATInterstitialAdapter.this.f19380a);
                GDTATInterstitialAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", gDTATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onVideoCached() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATInterstitialAdapter$b */
    public class C5388b implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19393a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19394b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19395c;

        public C5388b(Context context, Map map, Map map2) {
            this.f19393a = context;
            this.f19394b = map;
            this.f19395c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            GDTATInterstitialAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            GDTATInterstitialAdapter.this.m16240a(this.f19393a, this.f19394b, this.f19395c);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return GDTATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public String closeAd() {
        try {
            UnifiedInterstitialAD unifiedInterstitialAD = this.f19380a;
            if (unifiedInterstitialAD == null) {
                return "mUnifiedInterstitialAd is null";
            }
            unifiedInterstitialAD.close();
            m16238a();
            return "";
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        UnifiedInterstitialAD unifiedInterstitialAD = this.f19380a;
        if (unifiedInterstitialAD != null) {
            unifiedInterstitialAD.setMediaListener(null);
            this.f19380a.destroy();
            this.f19380a = null;
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        this.f19382c = ATInitMediation.getStringFromMap(map, "unit_id");
        GDTATInitManager.getInstance().m16229a(context, map, map2, aTBidRequestInfoListener);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(0, GDTATAdapter.class);
        map.put(4, GDTATSplashAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter
    public ATInitMediation getMediationInitManager() {
        return GDTATInitManager.getInstance();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19388i;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return GDTATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19382c;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return GDTATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        UnifiedInterstitialAD unifiedInterstitialAD = this.f19380a;
        if (unifiedInterstitialAD != null) {
            return unifiedInterstitialAD.isValid();
        }
        return false;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        m16242a(map, map2);
        if (TextUtils.isEmpty(this.f19381b) || TextUtils.isEmpty(this.f19382c)) {
            notifyATLoadFail("", "GDT appid or unitId is empty.");
        } else {
            GDTATInitManager.getInstance().initSDK(context, map, new C5388b(context, map, map2));
        }
    }

    @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
    public void onVideoComplete() {
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdVideoEnd();
        }
    }

    @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
    public void onVideoError(AdError adError) {
        GDTATInitManager.getInstance().m16233b();
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdVideoError(adError.getErrorCode() + "", adError.getErrorMsg());
        }
    }

    @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
    public void onVideoInit() {
    }

    @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
    public void onVideoLoading() {
    }

    @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
    public void onVideoPageClose() {
    }

    @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
    public void onVideoPageOpen() {
    }

    @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
    public void onVideoPause() {
    }

    @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
    public void onVideoReady(long j) {
    }

    @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
    public void onVideoStart() {
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdVideoStart();
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        UnifiedInterstitialAD unifiedInterstitialAD = this.f19380a;
        if (unifiedInterstitialAD != null) {
            this.f19389j = false;
            unifiedInterstitialAD.setMediaListener(this);
            if (TextUtils.equals("1", this.f19385f)) {
                if (activity == null) {
                    Log.e(TAG, "Gdt (Full Screen) show fail: context need be Activity");
                    return;
                } else {
                    GDTATInitManager.getInstance().m16230a(this.f19382c, this.f19380a);
                    this.f19380a.showFullScreenAD(activity);
                    return;
                }
            }
            GDTATInitManager.getInstance().m16230a(this.f19382c, this.f19380a);
            if (activity != null) {
                this.f19380a.show(activity);
            } else {
                this.f19380a.show();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19387h = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16244b() {
        UnifiedInterstitialAD unifiedInterstitialAD = this.f19380a;
        if (unifiedInterstitialAD != null) {
            this.f19388i = GDTATInitManager.getInstance().m16227a(unifiedInterstitialAD.getExtraInfo(), this.f19388i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16240a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19389j = false;
        this.f19385f = ATInitMediation.getStringFromMap(map, "is_fullscreen", "0");
        this.f19386g = ATInitMediation.getBooleanFromMap(map2, ATAdConst.KEY.AD_CLICK_CONFIRM_STATUS, false);
        GDTATInitManager.getInstance().setExtraUserData(map2);
        m16239a(context, map);
    }

    /* JADX INFO: renamed from: b */
    private void m16245b(Context context, Map<String, Object> map) {
        int intFromMap = ATInitMediation.getIntFromMap(map, "video_muted", 0);
        int intFromMap2 = ATInitMediation.getIntFromMap(map, "video_autoplay", 1);
        int intFromMap3 = ATInitMediation.getIntFromMap(map, "video_duration", -1);
        if (this.f19380a != null) {
            boolean zIsPlayMute = GDTATInitManager.getInstance().isPlayMute(intFromMap);
            this.f19380a.setVideoOption(new VideoOption.Builder().setAutoPlayMuted(zIsPlayMute).setDetailPageMuted(zIsPlayMute).setAutoPlayPolicy(intFromMap2).build());
            if (intFromMap3 != -1) {
                this.f19380a.setMaxVideoDuration(intFromMap3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16239a(Context context, Map<String, Object> map) {
        if (!(context instanceof Activity)) {
            notifyATLoadFail("", "GDT UnifiedInterstitial's context must be activity.");
            return;
        }
        C5387a c5387a = new C5387a();
        if (!TextUtils.isEmpty(this.f19383d) && !this.f19387h) {
            this.f19380a = new UnifiedInterstitialAD((Activity) context, this.f19382c, c5387a, null, this.f19383d);
        } else {
            this.f19380a = new UnifiedInterstitialAD((Activity) context, this.f19382c, c5387a);
            LoadAdParams loadAdParamsM16226a = GDTATInitManager.getInstance().m16226a(map);
            if (loadAdParamsM16226a != null) {
                this.f19380a.setLoadAdParams(loadAdParamsM16226a);
            }
        }
        m16245b(context, map);
        if (TextUtils.equals("1", this.f19385f)) {
            this.f19380a.loadFullScreenAD();
        } else {
            this.f19380a.loadAD();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16242a(Map<String, Object> map, Map<String, Object> map2) {
        this.f19381b = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19382c = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19384e = ATInitMediation.getIntFromMap(map, "unit_version");
        this.f19383d = ATInitMediation.getStringFromMap(map, "payload");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16238a() {
        if (this.f19389j) {
            return;
        }
        this.f19389j = true;
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdClose();
        }
    }
}
