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
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.interstitial2.ADRewardListener;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialAD;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener;
import com.p1274qq.p1275e.ads.rewardvideo.RewardVideoAD;
import com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener;
import com.p1274qq.p1275e.ads.rewardvideo.ServerSideVerificationOptions;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmCallBack;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.util.AdError;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GDTATRewardedVideoAdapter extends CustomRewardVideoAdapter {

    /* JADX INFO: renamed from: m */
    private static final String f19424m = "GDTATRewardedVideoAdapter";

    /* JADX INFO: renamed from: a */
    RewardVideoAD f19425a;

    /* JADX INFO: renamed from: b */
    UnifiedInterstitialAD f19426b;

    /* JADX INFO: renamed from: c */
    String f19427c;

    /* JADX INFO: renamed from: d */
    String f19428d;

    /* JADX INFO: renamed from: f */
    String f19430f;

    /* JADX INFO: renamed from: g */
    private Map<String, Object> f19431g;

    /* JADX INFO: renamed from: h */
    private boolean f19432h;

    /* JADX INFO: renamed from: e */
    private int f19429e = 0;

    /* JADX INFO: renamed from: i */
    private int f19433i = 1;

    /* JADX INFO: renamed from: j */
    private boolean f19434j = false;

    /* JADX INFO: renamed from: k */
    private int f19435k = 0;

    /* JADX INFO: renamed from: l */
    private int f19436l = 0;

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATRewardedVideoAdapter$a */
    public class C5395a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19437a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19438b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19439c;

        public C5395a(Context context, Map map, Map map2) {
            this.f19437a = context;
            this.f19438b = map;
            this.f19439c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            GDTATRewardedVideoAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            GDTATRewardedVideoAdapter.this.m16301a(this.f19437a, this.f19438b, this.f19439c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATRewardedVideoAdapter$c */
    public class C5397c implements UnifiedInterstitialADListener {

        /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATRewardedVideoAdapter$c$a */
        public class a implements DownloadConfirmListener {
            public a() {
            }

            @Override // com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener
            public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
                if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                    GDTDownloadFirmInfo gDTDownloadFirmInfo = new GDTDownloadFirmInfo();
                    gDTDownloadFirmInfo.appInfoUrl = str;
                    gDTDownloadFirmInfo.scenes = i;
                    gDTDownloadFirmInfo.confirmCallBack = downloadConfirmCallBack;
                    ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onDownloadConfirm(activity, gDTDownloadFirmInfo);
                }
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATRewardedVideoAdapter$c$b */
        public class b implements ADRewardListener {
            public b() {
            }

            @Override // com.p1274qq.p1275e.comm.listeners.ADRewardListener
            public void onReward(Map<String, Object> map) {
                if (GDTATRewardedVideoAdapter.this.f19431g == null) {
                    GDTATRewardedVideoAdapter.this.f19431g = new HashMap();
                }
                GDTATRewardedVideoAdapter.this.f19431g.put("gdt_trans_id", map.get("transId"));
                GDTATRewardedVideoAdapter.this.f19431g.put("third_trans_id", map.get("transId"));
                if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onReward();
                }
            }
        }

        public C5397c() {
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onADClicked() {
            if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
            }
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onADClosed() {
            GDTATInitManager.getInstance().m16233b();
            if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
            }
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onADExposure() {
            try {
                GDTATInitManager.getInstance().m16232a(GDTATRewardedVideoAdapter.this.getShowId(), new WeakReference(GDTATRewardedVideoAdapter.this.f19426b));
            } catch (Throwable unused) {
            }
            if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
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
            try {
                Map<String, Object> extraInfo = GDTATRewardedVideoAdapter.this.f19426b.getExtraInfo();
                if (extraInfo != null) {
                    if (GDTATRewardedVideoAdapter.this.f19431g == null) {
                        GDTATRewardedVideoAdapter.this.f19431g = new HashMap();
                    }
                    GDTATInitManager.getInstance().m16227a(extraInfo, GDTATRewardedVideoAdapter.this.f19431g);
                }
            } catch (Throwable unused) {
            }
            GDTATRewardedVideoAdapter gDTATRewardedVideoAdapter = GDTATRewardedVideoAdapter.this;
            if (gDTATRewardedVideoAdapter.f19426b != null && gDTATRewardedVideoAdapter.f19432h) {
                GDTATRewardedVideoAdapter.this.f19426b.setDownloadConfirmListener(new a());
            }
            UnifiedInterstitialAD unifiedInterstitialAD2 = GDTATRewardedVideoAdapter.this.f19426b;
            if (unifiedInterstitialAD2 != null) {
                unifiedInterstitialAD2.setRewardListener(new b());
            }
            if (!GDTATRewardedVideoAdapter.this.f19434j) {
                if (((ATBaseAdInternalAdapter) GDTATRewardedVideoAdapter.this).mLoadListener instanceof ATCustomLoadListenerExt) {
                    ((ATCustomLoadListenerExt) ((ATBaseAdInternalAdapter) GDTATRewardedVideoAdapter.this).mLoadListener).onAdDataLoadedWithAds(new BaseAd[0]);
                    return;
                }
                return;
            }
            GDTATRewardedVideoAdapter gDTATRewardedVideoAdapter2 = GDTATRewardedVideoAdapter.this;
            if (!(gDTATRewardedVideoAdapter2.mBiddingListener instanceof ATBiddingListenerExt) || (unifiedInterstitialAD = gDTATRewardedVideoAdapter2.f19426b) == null) {
                return;
            }
            double ecpm = unifiedInterstitialAD.getECPM();
            GDTATBiddingNotice gDTATBiddingNotice = new GDTATBiddingNotice(GDTATRewardedVideoAdapter.this.f19426b);
            ((ATBiddingListenerExt) GDTATRewardedVideoAdapter.this.mBiddingListener).onC2SBiddingResultWithData(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", gDTATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onNoAD(AdError adError) {
            GDTATRewardedVideoAdapter.this.notifyATLoadFail(String.valueOf(adError.getErrorCode()), adError.getErrorMsg());
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onRenderFail() {
            GDTATRewardedVideoAdapter.this.notifyATLoadFail("", "GDT: onRenderFail()");
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onRenderSuccess() {
            if (!GDTATRewardedVideoAdapter.this.f19434j) {
                if (((ATBaseAdInternalAdapter) GDTATRewardedVideoAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) GDTATRewardedVideoAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            GDTATRewardedVideoAdapter gDTATRewardedVideoAdapter = GDTATRewardedVideoAdapter.this;
            if (gDTATRewardedVideoAdapter.mBiddingListener != null) {
                UnifiedInterstitialAD unifiedInterstitialAD = gDTATRewardedVideoAdapter.f19426b;
                if (unifiedInterstitialAD == null) {
                    gDTATRewardedVideoAdapter.notifyATLoadFail("", "GDT : UnifiedInterstitialAD had been destroyed.");
                    return;
                }
                double ecpm = unifiedInterstitialAD.getECPM();
                GDTATBiddingNotice gDTATBiddingNotice = new GDTATBiddingNotice(GDTATRewardedVideoAdapter.this.f19426b);
                GDTATRewardedVideoAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", gDTATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
        public void onVideoCached() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATRewardedVideoAdapter$d */
    public class C5398d implements UnifiedInterstitialMediaListener {
        public C5398d() {
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
        public void onVideoComplete() {
            if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
            }
        }

        @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
        public void onVideoError(AdError adError) {
            if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayFailed(adError.getErrorCode() + "", adError.getErrorMsg());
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
        }
    }

    /* JADX INFO: renamed from: W */
    public static /* synthetic */ int m16296W(GDTATRewardedVideoAdapter gDTATRewardedVideoAdapter) {
        int i = gDTATRewardedVideoAdapter.f19435k;
        gDTATRewardedVideoAdapter.f19435k = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m16311g(GDTATRewardedVideoAdapter gDTATRewardedVideoAdapter) {
        int i = gDTATRewardedVideoAdapter.f19436l;
        gDTATRewardedVideoAdapter.f19436l = i + 1;
        return i;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return GDTATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        if (this.f19425a != null) {
            this.f19425a = null;
        }
        if (this.f19426b != null) {
            this.f19426b = null;
        }
        this.f19435k = 0;
        this.f19436l = 0;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        this.f19428d = ATInitMediation.getStringFromMap(map, "unit_id");
        GDTATInitManager.getInstance().m16229a(context, map, map2, aTBidRequestInfoListener);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(4, GDTATSplashAdapter.class);
        map.put(3, GDTATInterstitialAdapter.class);
        map.put(0, GDTATAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter
    public ATInitMediation getMediationInitManager() {
        return GDTATInitManager.getInstance();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19431g;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return GDTATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19428d;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return GDTATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        RewardVideoAD rewardVideoAD = this.f19425a;
        if (rewardVideoAD != null) {
            return rewardVideoAD.isValid();
        }
        UnifiedInterstitialAD unifiedInterstitialAD = this.f19426b;
        if (unifiedInterstitialAD != null) {
            return unifiedInterstitialAD.isValid();
        }
        return false;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        m16304a(map, map2);
        if (TextUtils.isEmpty(this.f19427c) || TextUtils.isEmpty(this.f19428d)) {
            notifyATLoadFail("", "GTD appid or unitId is empty.");
        } else {
            GDTATInitManager.getInstance().initSDK(context.getApplicationContext(), map, new C5395a(context, map, map2));
        }
    }

    public void setDismissType(int i) {
        this.mDismissType = i;
    }

    @Override // com.anythink.rewardvideo.unitgroup.api.CustomRewardVideoAdapter
    public void show(Activity activity) {
        if (this.f19425a != null) {
            try {
                GDTATInitManager.getInstance().m16231a(this.f19428d, this.f19425a);
                if (activity != null) {
                    this.f19425a.showAD(activity);
                } else {
                    this.f19425a.showAD();
                }
            } catch (Throwable th) {
                GDTATInitManager.getInstance().m16235c();
                th.printStackTrace();
            }
        }
        if (this.f19426b != null) {
            try {
                GDTATInitManager.getInstance().m16230a(this.f19428d, this.f19426b);
                this.f19426b.showFullScreenAD(activity);
            } catch (Throwable th2) {
                GDTATInitManager.getInstance().m16233b();
                th2.printStackTrace();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19434j = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m16306b(Context context, Map<String, Object> map) {
        C5396b c5396b = new C5396b();
        boolean zIsPlayMute = GDTATInitManager.getInstance().isPlayMute(this.f19429e);
        if (TextUtils.isEmpty(this.f19430f) || this.f19434j) {
            this.f19425a = new RewardVideoAD(context.getApplicationContext(), this.f19428d, c5396b, !zIsPlayMute);
            LoadAdParams loadAdParamsM16226a = GDTATInitManager.getInstance().m16226a(map);
            if (loadAdParamsM16226a != null) {
                this.f19425a.setLoadAdParams(loadAdParamsM16226a);
            }
        } else {
            this.f19425a = new RewardVideoAD(context.getApplicationContext(), this.f19428d, c5396b, !zIsPlayMute, this.f19430f);
        }
        try {
            ServerSideVerificationOptions.Builder builder = new ServerSideVerificationOptions.Builder();
            builder.setUserId(this.mUserId);
            if (!TextUtils.isEmpty(this.mUserData) && this.mUserData.contains(ATAdConst.REWARD_EXTRA_REPLACE_HODLER_KEY.NETWORK_PLACEMENT_ID_HOLDER_NAME)) {
                this.mUserData = this.mUserData.replace(ATAdConst.REWARD_EXTRA_REPLACE_HODLER_KEY.NETWORK_PLACEMENT_ID_HOLDER_NAME, this.f19428d);
            }
            builder.setCustomData(this.mUserData);
            ServerSideVerificationOptions serverSideVerificationOptionsBuild = builder.build();
            if (serverSideVerificationOptionsBuild != null && ATSDK.isNetworkLogDebug()) {
                Log.i(f19424m, "ServerSideVerificationOptions: userId:" + serverSideVerificationOptionsBuild.getUserId() + "||userCustomData:" + serverSideVerificationOptionsBuild.getCustomData());
            }
            this.f19425a.setServerSideVerificationOptions(serverSideVerificationOptionsBuild);
        } catch (Throwable unused) {
        }
        this.f19435k = 0;
        this.f19436l = 0;
        this.f19425a.loadAD();
    }

    /* JADX INFO: renamed from: a */
    private void m16304a(Map<String, Object> map, Map<String, Object> map2) {
        this.f19427c = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19428d = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19430f = ATInitMediation.getStringFromMap(map, "payload");
        this.f19429e = ATInitMediation.getIntFromMap(map, "video_muted", 0);
        this.f19433i = ATInitMediation.getIntFromMap(map, "unit_type", 1);
        this.f19432h = ATInitMediation.getBooleanFromMap(map2, ATAdConst.KEY.AD_CLICK_CONFIRM_STATUS, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16301a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        GDTATInitManager.getInstance().setExtraUserData(map2);
        if (this.f19433i == 2) {
            m16300a(context, map);
        } else {
            m16306b(context, map);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATRewardedVideoAdapter$b */
    public class C5396b implements RewardVideoADListener {

        /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATRewardedVideoAdapter$b$a */
        public class a implements DownloadConfirmListener {
            public a() {
            }

            @Override // com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener
            public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
                if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                    GDTDownloadFirmInfo gDTDownloadFirmInfo = new GDTDownloadFirmInfo();
                    gDTDownloadFirmInfo.appInfoUrl = str;
                    gDTDownloadFirmInfo.scenes = i;
                    gDTDownloadFirmInfo.confirmCallBack = downloadConfirmCallBack;
                    ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onDownloadConfirm(activity, gDTDownloadFirmInfo);
                }
            }
        }

        public C5396b() {
        }

        @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
        public void onADClick() {
            String unused = GDTATRewardedVideoAdapter.f19424m;
            int unused2 = GDTATRewardedVideoAdapter.this.f19435k;
            if (GDTATRewardedVideoAdapter.this.f19435k <= 1) {
                if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayClicked();
                }
            } else if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdAgainPlayClicked();
            }
        }

        @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
        public void onADClose() {
            GDTATInitManager.getInstance().m16235c();
            if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdClosed();
            }
        }

        @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
        public void onADExpose() {
            try {
                GDTATInitManager.getInstance().m16232a(GDTATRewardedVideoAdapter.this.getShowId(), new WeakReference(GDTATRewardedVideoAdapter.this.f19425a));
            } catch (Throwable unused) {
            }
            GDTATRewardedVideoAdapter.m16296W(GDTATRewardedVideoAdapter.this);
            String unused2 = GDTATRewardedVideoAdapter.f19424m;
            int unused3 = GDTATRewardedVideoAdapter.this.f19435k;
            if (GDTATRewardedVideoAdapter.this.f19435k <= 1) {
                if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayStart();
                }
            } else if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdAgainPlayStart();
            }
        }

        @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
        public void onADLoad() {
            RewardVideoAD rewardVideoAD;
            RewardVideoAD rewardVideoAD2 = GDTATRewardedVideoAdapter.this.f19425a;
            if (rewardVideoAD2 != null) {
                GDTATRewardedVideoAdapter.this.f19431g = GDTATInitManager.getInstance().m16227a(rewardVideoAD2.getExtraInfo(), GDTATRewardedVideoAdapter.this.f19431g);
            }
            GDTATRewardedVideoAdapter gDTATRewardedVideoAdapter = GDTATRewardedVideoAdapter.this;
            if (gDTATRewardedVideoAdapter.f19425a != null && gDTATRewardedVideoAdapter.f19432h) {
                GDTATRewardedVideoAdapter.this.f19425a.setDownloadConfirmListener(new a());
            }
            if (!GDTATRewardedVideoAdapter.this.f19434j) {
                if (((ATBaseAdInternalAdapter) GDTATRewardedVideoAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) GDTATRewardedVideoAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            GDTATRewardedVideoAdapter gDTATRewardedVideoAdapter2 = GDTATRewardedVideoAdapter.this;
            if (gDTATRewardedVideoAdapter2.mBiddingListener == null || (rewardVideoAD = gDTATRewardedVideoAdapter2.f19425a) == null) {
                return;
            }
            double ecpm = rewardVideoAD.getECPM();
            GDTATBiddingNotice gDTATBiddingNotice = new GDTATBiddingNotice(GDTATRewardedVideoAdapter.this.f19425a);
            GDTATRewardedVideoAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", gDTATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
        }

        @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
        public void onADShow() {
        }

        @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
        public void onError(AdError adError) {
            GDTATRewardedVideoAdapter.this.notifyATLoadFail(adError.getErrorCode() + "", adError.getErrorMsg());
            if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayFailed(adError.getErrorCode() + "", adError.getErrorMsg());
            }
        }

        @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
        public void onReward(Map<String, Object> map) {
            if (GDTATRewardedVideoAdapter.this.f19431g == null) {
                GDTATRewardedVideoAdapter.this.f19431g = new HashMap();
            }
            GDTATRewardedVideoAdapter.this.f19431g.put("gdt_trans_id", map.get("transId"));
            GDTATRewardedVideoAdapter.this.f19431g.put("third_trans_id", map.get("transId"));
            GDTATRewardedVideoAdapter.m16311g(GDTATRewardedVideoAdapter.this);
            String unused = GDTATRewardedVideoAdapter.f19424m;
            int unused2 = GDTATRewardedVideoAdapter.this.f19436l;
            if (GDTATRewardedVideoAdapter.this.f19436l <= 1) {
                if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                    ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onReward();
                }
            } else if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onAgainReward();
            }
        }

        @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
        public void onVideoCached() {
        }

        @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
        public void onVideoComplete() {
            if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onRewardedVideoAdPlayEnd();
            }
        }

        public void onReward() {
            if (((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener != null) {
                ((CustomRewardVideoAdapter) GDTATRewardedVideoAdapter.this).mImpressionListener.onReward();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16300a(Context context, Map<String, Object> map) {
        if (!(context instanceof Activity)) {
            notifyATLoadFail("", "GDT UnifiedInterstitial's context must be activity.");
            return;
        }
        C5397c c5397c = new C5397c();
        if (!TextUtils.isEmpty(this.f19430f) && !this.f19434j) {
            this.f19426b = new UnifiedInterstitialAD((Activity) context, this.f19428d, c5397c, null, this.f19430f);
        } else {
            this.f19426b = new UnifiedInterstitialAD((Activity) context, this.f19428d, c5397c);
            LoadAdParams loadAdParamsM16226a = GDTATInitManager.getInstance().m16226a(map);
            if (loadAdParamsM16226a != null) {
                this.f19426b.setLoadAdParams(loadAdParamsM16226a);
            }
        }
        m16303a(this.f19426b, map);
        ServerSideVerificationOptions.Builder builder = new ServerSideVerificationOptions.Builder();
        if (!TextUtils.isEmpty(this.mUserId)) {
            builder.setUserId(this.mUserId);
        }
        if (!TextUtils.isEmpty(this.mUserData)) {
            builder.setCustomData(this.mUserData);
        }
        ServerSideVerificationOptions serverSideVerificationOptionsBuild = builder.build();
        if (serverSideVerificationOptionsBuild != null && ATSDK.isNetworkLogDebug()) {
            Log.i(f19424m, "ServerSideVerificationOptions: userId:" + serverSideVerificationOptionsBuild.getUserId() + "||userCustomData:" + serverSideVerificationOptionsBuild.getCustomData());
        }
        this.f19426b.setServerSideVerificationOptions(serverSideVerificationOptionsBuild);
        this.f19426b.setMediaListener(new C5398d());
        this.f19426b.loadFullScreenAD();
    }

    /* JADX INFO: renamed from: a */
    private void m16303a(UnifiedInterstitialAD unifiedInterstitialAD, Map<String, Object> map) {
        int i = map.containsKey("video_muted") ? Integer.parseInt(map.get("video_muted").toString()) : 0;
        int i2 = map.containsKey("video_autoplay") ? Integer.parseInt(map.get("video_autoplay").toString()) : 1;
        int i3 = map.containsKey("video_duration") ? Integer.parseInt(map.get("video_duration").toString()) : -1;
        boolean zIsPlayMute = GDTATInitManager.getInstance().isPlayMute(i);
        if (unifiedInterstitialAD != null) {
            unifiedInterstitialAD.setVideoOption(new VideoOption.Builder().setAutoPlayMuted(zIsPlayMute).setDetailPageMuted(zIsPlayMute).setAutoPlayPolicy(i2).build());
            if (i3 != -1) {
                unifiedInterstitialAD.setMaxVideoDuration(i3);
            }
        }
    }
}
