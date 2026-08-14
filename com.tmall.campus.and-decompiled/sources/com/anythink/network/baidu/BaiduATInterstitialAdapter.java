package com.anythink.network.baidu;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener;
import com.baidu.mobads.sdk.api.ExpressInterstitialAd;
import com.baidu.mobads.sdk.api.ExpressInterstitialListener;
import com.baidu.mobads.sdk.api.FullScreenVideoAd;
import com.baidu.mobads.sdk.api.RequestParameters;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduATInterstitialAdapter extends CustomInterstitialAdapter {

    /* JADX INFO: renamed from: p */
    private static final String f19108p = "BaiduATInterstitialAdapter";

    /* JADX INFO: renamed from: a */
    FullScreenVideoAd f19109a;

    /* JADX INFO: renamed from: b */
    ExpressInterstitialAd f19110b;

    /* JADX INFO: renamed from: h */
    FullScreenVideoAd.FullScreenVideoAdListener f19116h;

    /* JADX INFO: renamed from: m */
    private Map<String, Object> f19121m;

    /* JADX INFO: renamed from: n */
    private WeakReference<Activity> f19122n;

    /* JADX INFO: renamed from: c */
    private String f19111c = "";

    /* JADX INFO: renamed from: d */
    private String f19112d = "";

    /* JADX INFO: renamed from: e */
    private String f19113e = "";

    /* JADX INFO: renamed from: f */
    private String f19114f = "";

    /* JADX INFO: renamed from: g */
    private double f19115g = 0.0d;

    /* JADX INFO: renamed from: i */
    boolean f19117i = false;

    /* JADX INFO: renamed from: j */
    boolean f19118j = false;

    /* JADX INFO: renamed from: k */
    boolean f19119k = false;

    /* JADX INFO: renamed from: l */
    boolean f19120l = false;

    /* JADX INFO: renamed from: o */
    boolean f19123o = false;

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATInterstitialAdapter$a */
    public class C5336a implements FullScreenVideoAd.FullScreenVideoAdListener {
        public C5336a() {
        }

        @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onAdClick() {
            String unused = BaiduATInterstitialAdapter.f19108p;
            if (((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
            }
        }

        @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onAdClose(float f) {
            String unused = BaiduATInterstitialAdapter.f19108p;
            BaiduATInterstitialAdapter.this.m16007d();
        }

        @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onAdFailed(String str) {
            String unused = BaiduATInterstitialAdapter.f19108p;
            BaiduATBiddingNotice baiduATBiddingNotice = new BaiduATBiddingNotice(BaiduATInterstitialAdapter.this.f19109a);
            BaiduATInterstitialAdapter.this.notifyATLoadFail("", "Baidu: " + str, baiduATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT);
        }

        @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onAdLoaded() {
            BaiduATInterstitialAdapter baiduATInterstitialAdapter = BaiduATInterstitialAdapter.this;
            if (baiduATInterstitialAdapter.f19120l) {
                baiduATInterstitialAdapter.f19119k = true;
            }
            BaiduATInitManager baiduATInitManager = BaiduATInitManager.getInstance();
            BaiduATInterstitialAdapter baiduATInterstitialAdapter2 = BaiduATInterstitialAdapter.this;
            baiduATInitManager.m15992a(baiduATInterstitialAdapter2.f19118j, baiduATInterstitialAdapter2.f19109a, ((ATBaseAdInternalAdapter) baiduATInterstitialAdapter2).mLoadListener, BaiduATInterstitialAdapter.this.mBiddingListener);
        }

        @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onAdShow() {
            String unused = BaiduATInterstitialAdapter.f19108p;
            if (((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
                ((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoStart();
            }
        }

        @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onAdSkip(float f) {
            ((ATBaseAdInternalAdapter) BaiduATInterstitialAdapter.this).mDismissType = 2;
        }

        @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onVideoDownloadFailed() {
            String unused = BaiduATInterstitialAdapter.f19108p;
            BaiduATInterstitialAdapter.this.notifyATLoadFail("", "Baidu: onVideoDownloadFailed");
        }

        @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void onVideoDownloadSuccess() {
            String unused = BaiduATInterstitialAdapter.f19108p;
            BaiduATInterstitialAdapter.this.m16003c();
        }

        @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
        public void playCompletion() {
            if (((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATInterstitialAdapter$b */
    public class C5337b implements ExpressInterstitialListener {
        public C5337b() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
        public void onADExposed() {
            String unused = BaiduATInterstitialAdapter.f19108p;
            if (((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
            }
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
        public void onADExposureFailed() {
            String unused = BaiduATInterstitialAdapter.f19108p;
            if (((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoError("", "Baidu: onADExposureFailed()");
            }
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
        public void onADLoaded() {
            BaiduATInterstitialAdapter.this.m16009e();
            Log.e(BaiduATInterstitialAdapter.f19108p, "onADLoaded:  isReady = " + BaiduATInterstitialAdapter.this.f19110b.isReady() + BaiduATInterstitialAdapter.this.f19112d);
            BaiduATInterstitialAdapter baiduATInterstitialAdapter = BaiduATInterstitialAdapter.this;
            if (baiduATInterstitialAdapter.f19120l) {
                baiduATInterstitialAdapter.f19119k = true;
            }
            BaiduATInitManager baiduATInitManager = BaiduATInitManager.getInstance();
            BaiduATInterstitialAdapter baiduATInterstitialAdapter2 = BaiduATInterstitialAdapter.this;
            baiduATInitManager.m15992a(baiduATInterstitialAdapter2.f19118j, baiduATInterstitialAdapter2.f19110b, ((ATBaseAdInternalAdapter) baiduATInterstitialAdapter2).mLoadListener, BaiduATInterstitialAdapter.this.mBiddingListener);
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
        public void onAdCacheFailed() {
            BaiduATInterstitialAdapter.this.notifyATLoadFail("", "Baidu: onAdCacheFailed");
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
        public void onAdCacheSuccess() {
            BaiduATInterstitialAdapter.this.m16001b();
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
        public void onAdClick() {
            String unused = BaiduATInterstitialAdapter.f19108p;
            if (((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) BaiduATInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
            }
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
        public void onAdClose() {
            String unused = BaiduATInterstitialAdapter.f19108p;
            BaiduATInterstitialAdapter.this.m16007d();
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
        public void onAdFailed(int i, String str) {
            BaiduATBiddingNotice baiduATBiddingNotice = new BaiduATBiddingNotice(BaiduATInterstitialAdapter.this.f19110b);
            BaiduATInterstitialAdapter.this.notifyATLoadFail("" + i, str, baiduATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT);
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
        public void onLpClosed() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
        public void onNoAd(int i, String str) {
            BaiduATBiddingNotice baiduATBiddingNotice = new BaiduATBiddingNotice(BaiduATInterstitialAdapter.this.f19110b);
            BaiduATInterstitialAdapter.this.notifyATLoadFail("" + i, "onNoAd:" + str, baiduATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT);
        }

        public void onVideoDownloadFailed() {
        }

        public void onVideoDownloadSuccess() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATInterstitialAdapter$c */
    public class C5338c implements ExpressInterstitialAd.InterAdDownloadWindowListener {
        public C5338c() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialAd.InterAdDownloadWindowListener
        public void adDownloadWindowClose() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialAd.InterAdDownloadWindowListener
        public void adDownloadWindowShow() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialAd.InterAdDownloadWindowListener
        public void onADPermissionClose() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialAd.InterAdDownloadWindowListener
        public void onADPermissionShow() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialAd.InterAdDownloadWindowListener
        public void onADPrivacyClick() {
        }

        @Override // com.baidu.mobads.sdk.api.ExpressInterstitialAd.InterAdDownloadWindowListener
        public void onADPrivacyClose() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATInterstitialAdapter$d */
    public class RunnableC5339d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f19127a;

        public RunnableC5339d(Activity activity) {
            this.f19127a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            FullScreenVideoAd fullScreenVideoAd = BaiduATInterstitialAdapter.this.f19109a;
            if (fullScreenVideoAd != null) {
                fullScreenVideoAd.show(this.f19127a);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATInterstitialAdapter$e */
    public class C5340e implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19129a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19130b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19131c;

        public C5340e(Context context, Map map, Map map2) {
            this.f19129a = context;
            this.f19130b = map;
            this.f19131c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            if (((ATBaseAdInternalAdapter) BaiduATInterstitialAdapter.this).mLoadListener != null) {
                ((ATBaseAdInternalAdapter) BaiduATInterstitialAdapter.this).mLoadListener.onAdLoadError("", str);
            }
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            try {
                BaiduATInterstitialAdapter.this.m16004c(this.f19129a, this.f19130b, this.f19131c);
            } catch (Throwable th) {
                th.printStackTrace();
                if (((ATBaseAdInternalAdapter) BaiduATInterstitialAdapter.this).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) BaiduATInterstitialAdapter.this).mLoadListener.onAdLoadError("", "Baidu: init error, " + th.getMessage());
                }
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return BaiduATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public String closeAd() {
        try {
            WeakReference<Activity> weakReference = this.f19122n;
            if (weakReference == null || weakReference.get() == null) {
                return "showingActivity is null";
            }
            this.f19122n.get().getClass();
            this.f19122n.get().finish();
            m16007d();
            return "";
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        try {
            super.destory();
            if (this.f19109a != null) {
                this.f19109a = null;
                this.f19116h = null;
            }
            ExpressInterstitialAd expressInterstitialAd = this.f19110b;
            if (expressInterstitialAd != null) {
                expressInterstitialAd.destroy();
                this.f19110b = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(0, BaiduATAdapter.class);
        map.put(4, BaiduATSplashAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19121m;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return BaiduATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19112d;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return BaiduATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        String str = this.f19114f;
        int iHashCode = str.hashCode();
        if (iHashCode != 49) {
            if (iHashCode == 50) {
                str.equals("2");
            }
        } else if (str.equals("1")) {
            FullScreenVideoAd fullScreenVideoAd = this.f19109a;
            if (fullScreenVideoAd == null) {
                return false;
            }
            if (this.f19120l && this.f19119k) {
                return true;
            }
            return fullScreenVideoAd.isReady();
        }
        ExpressInterstitialAd expressInterstitialAd = this.f19110b;
        if (expressInterstitialAd == null) {
            return false;
        }
        if (this.f19120l && this.f19119k) {
            return true;
        }
        return expressInterstitialAd.isReady();
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public boolean isSupportAdCarousel() {
        return true;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        m15999a(map, map2);
        if (TextUtils.isEmpty(this.f19111c) || TextUtils.isEmpty(this.f19112d)) {
            notifyATLoadFail("", " app_id ,ad_place_id is empty.");
            return;
        }
        if (!TextUtils.isEmpty(this.f19114f) && !this.f19114f.equals("0")) {
            BaiduATInitManager.getInstance().initSDK(context.getApplicationContext(), map, TextUtils.equals("0", this.f19114f), new C5340e(context, map, map2));
        } else {
            notifyATLoadFail("", "Baidu InterstitialAd not support: " + this.f19114f);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.common.p117d.C4552b.a
    public void onCreate(Activity activity) {
        try {
            activity.getClass();
            try {
                Object obj = this.f19114f.equals("1") ? this.f19109a : this.f19110b;
                if (obj != null) {
                    String[] strArrSplit = obj.getClass().getName().split("\\.");
                    if (strArrSplit.length >= 3) {
                        if (activity.getClass().getName().startsWith(strArrSplit[0] + "." + strArrSplit[1] + "." + strArrSplit[2]) && this.f19122n == null) {
                            this.f19122n = new WeakReference<>(activity);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.common.p117d.C4552b.a
    public void onDestroy(Activity activity) {
        try {
            activity.getClass();
            WeakReference<Activity> weakReference = this.f19122n;
            if (weakReference == null || weakReference.get() != activity) {
                return;
            }
            this.f19122n.clear();
            this.f19122n = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.common.p117d.C4552b.a
    public void onPause(Activity activity) {
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.common.p117d.C4552b.a
    public void onResume(Activity activity) {
    }

    public void setDismissType(int i) {
        this.mDismissType = i;
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        this.f19123o = false;
        this.f19119k = false;
        this.f19122n = null;
        try {
            String str = this.f19114f;
            int iHashCode = str.hashCode();
            if (iHashCode != 49) {
                if (iHashCode == 50) {
                    str.equals("2");
                }
            } else if (str.equals("1")) {
                if (this.carouselShowType == 1) {
                    postOnMainThreadDelayed(new RunnableC5339d(activity), 500L);
                    return;
                }
                FullScreenVideoAd fullScreenVideoAd = this.f19109a;
                if (fullScreenVideoAd != null) {
                    fullScreenVideoAd.show(activity);
                    return;
                }
                return;
            }
            ExpressInterstitialAd expressInterstitialAd = this.f19110b;
            if (expressInterstitialAd != null) {
                expressInterstitialAd.show(activity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19118j = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m16002b(Context context, Map<String, Object> map, Map<String, Object> map2) {
        C5336a c5336a = new C5336a();
        this.f19116h = c5336a;
        this.f19109a = new FullScreenVideoAd(context, this.f19112d, c5336a, false);
        if (this.f19118j && this.f19115g > 0.0d) {
            if (ATSDK.isNetworkLogDebug()) {
                Log.i("BaiduATInterstitial", "setBidFloor:" + ((int) this.f19115g));
            }
            this.f19109a.setBidFloor((int) this.f19115g);
        }
        RequestParameters.Builder builder = new RequestParameters.Builder();
        BaiduATInitManager.getInstance().m15990a(this.f19112d, builder, map, map2);
        this.f19109a.setRequestParameters(builder.build());
        this.f19109a.setAppSid(BaiduATInitManager.getInstance().getApp_id());
        this.f19109a.load();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m16004c(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19123o = false;
        String str = this.f19114f;
        int iHashCode = str.hashCode();
        if (iHashCode != 49) {
            if (iHashCode == 50) {
                str.equals("2");
            }
        } else if (str.equals("1")) {
            m16002b(context, map, map2);
            return;
        }
        m15997a(context.getApplicationContext(), map, map2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m16007d() {
        if (this.f19123o) {
            return;
        }
        this.f19123o = true;
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdClose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m16009e() {
        ExpressInterstitialAd expressInterstitialAd = this.f19110b;
        if (expressInterstitialAd != null) {
            this.f19121m = BaiduATInitManager.getInstance().m15989a(expressInterstitialAd.getAdDataForKey("request_id"), this.f19121m);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15997a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19110b = new ExpressInterstitialAd(context, this.f19112d);
        if (this.f19118j && this.f19115g > 0.0d) {
            if (ATSDK.isNetworkLogDebug()) {
                Log.i("BaiduATInterstitial", "setBidFloor:" + ((int) this.f19115g));
            }
            this.f19110b.setBidFloor((int) this.f19115g);
        }
        this.f19110b.setLoadListener(new C5337b());
        this.f19110b.setDownloadListener(new C5338c());
        this.f19110b.setDialogFrame(this.f19117i);
        RequestParameters.Builder builder = new RequestParameters.Builder();
        BaiduATInitManager.getInstance().m15990a(this.f19112d, builder, map, map2);
        this.f19110b.setRequestParameters(builder.build());
        this.f19110b.setAppSid(BaiduATInitManager.getInstance().getApp_id());
        this.f19110b.load();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m16003c() {
        double d;
        if (this.f19118j) {
            if (this.mBiddingListener != null) {
                FullScreenVideoAd fullScreenVideoAd = this.f19109a;
                if (fullScreenVideoAd != null) {
                    String pecpm = fullScreenVideoAd.getPECPM();
                    if (this.f19121m == null) {
                        this.f19121m = new HashMap();
                    }
                    this.f19121m.put(BaiduATConst.EN_P_KEY, pecpm);
                    String eCPMLevel = this.f19109a.getECPMLevel();
                    if (TextUtils.isEmpty(eCPMLevel)) {
                        eCPMLevel = "0";
                    }
                    try {
                        d = Double.parseDouble(eCPMLevel);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        d = 0.0d;
                    }
                    if (this.mBiddingListener != null) {
                        if (d <= 0.0d) {
                            notifyATLoadFail("", "Price is less than or equal to 0. Price: " + d);
                            return;
                        }
                        ATBiddingResult aTBiddingResultSuccess = ATBiddingResult.success(d, System.currentTimeMillis() + "", new BaiduATBiddingNotice(this.f19109a), ATAdConst.CURRENCY.RMB_CENT);
                        aTBiddingResultSuccess.setExtra(pecpm);
                        this.mBiddingListener.onC2SBiddingResultWithCache(aTBiddingResultSuccess, null);
                        return;
                    }
                    return;
                }
                notifyATLoadFail("", "Baidu: FullScreenVideoAd had been destroyed.");
                return;
            }
            return;
        }
        ATCustomLoadListener aTCustomLoadListener = this.mLoadListener;
        if (aTCustomLoadListener != null) {
            aTCustomLoadListener.onAdCacheLoaded(new BaseAd[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16001b() {
        double d;
        if (this.f19118j) {
            if (this.mBiddingListener != null) {
                ExpressInterstitialAd expressInterstitialAd = this.f19110b;
                if (expressInterstitialAd != null) {
                    String pecpm = expressInterstitialAd.getPECPM();
                    if (this.f19121m == null) {
                        this.f19121m = new HashMap();
                    }
                    this.f19121m.put(BaiduATConst.EN_P_KEY, pecpm);
                    String eCPMLevel = this.f19110b.getECPMLevel();
                    if (TextUtils.isEmpty(eCPMLevel)) {
                        eCPMLevel = "0";
                    }
                    try {
                        d = Double.parseDouble(eCPMLevel);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        d = 0.0d;
                    }
                    if (d <= 0.0d) {
                        notifyATLoadFail("", "Price is less than or equal to 0. Price: " + d);
                        return;
                    }
                    ATBiddingResult aTBiddingResultSuccess = ATBiddingResult.success(d, System.currentTimeMillis() + "", new BaiduATBiddingNotice(this.f19110b), ATAdConst.CURRENCY.RMB_CENT);
                    aTBiddingResultSuccess.setExtra(pecpm);
                    this.mBiddingListener.onC2SBiddingResultWithCache(aTBiddingResultSuccess, null);
                    return;
                }
                notifyATLoadFail("", "Baidu: ExpressInterstitialAd had been destroyed.");
                return;
            }
            return;
        }
        ATCustomLoadListener aTCustomLoadListener = this.mLoadListener;
        if (aTCustomLoadListener != null) {
            aTCustomLoadListener.onAdCacheLoaded(new BaseAd[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15999a(Map<String, Object> map, Map<String, Object> map2) {
        this.f19111c = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19112d = ATInitMediation.getStringFromMap(map, "ad_place_id");
        this.f19114f = ATInitMediation.getStringFromMap(map, "unit_type");
        try {
            if (map.containsKey("bid_floor")) {
                this.f19115g = Double.parseDouble(map.get("bid_floor").toString());
            }
        } catch (Throwable unused) {
        }
        if (map2 != null) {
            try {
                if (map2.containsKey(ATAdConst.KEY.AD_CLICK_CONFIRM_STATUS)) {
                    this.f19117i = Boolean.parseBoolean(map2.get(ATAdConst.KEY.AD_CLICK_CONFIRM_STATUS).toString());
                }
            } catch (Exception unused2) {
            }
        }
        this.f19113e = ATInitMediation.getStringFromMap(map, "payload");
        this.f19120l = ATInitMediation.getIntFromMap(map, "ad_s_reqf_mode") == 2;
    }
}
