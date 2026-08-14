package com.anythink.network.gdt;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashEventListener;
import com.p1274qq.p1275e.ads.splash.SplashAD;
import com.p1274qq.p1275e.ads.splash.SplashADListener;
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
public class GDTATSplashAdapter extends CustomSplashAdapter implements SplashADListener {

    /* JADX INFO: renamed from: b */
    private String f19448b;

    /* JADX INFO: renamed from: c */
    private String f19449c;

    /* JADX INFO: renamed from: d */
    private boolean f19450d;

    /* JADX INFO: renamed from: e */
    private SplashAD f19451e;

    /* JADX INFO: renamed from: f */
    private boolean f19452f;

    /* JADX INFO: renamed from: g */
    String f19453g;

    /* JADX INFO: renamed from: i */
    private Map<String, Object> f19455i;

    /* JADX INFO: renamed from: a */
    final String f19447a = GDTATSplashAdapter.class.getSimpleName();

    /* JADX INFO: renamed from: h */
    boolean f19454h = false;

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATSplashAdapter$a */
    public class C5399a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19456a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19457b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19458c;

        public C5399a(Context context, Map map, Map map2) {
            this.f19456a = context;
            this.f19457b = map;
            this.f19458c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            GDTATSplashAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            GDTATSplashAdapter.this.m16334a(this.f19456a, this.f19457b, this.f19458c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATSplashAdapter$b */
    public class RunnableC5400b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f19460a;

        public RunnableC5400b(ViewGroup viewGroup) {
            this.f19460a = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (GDTATSplashAdapter.this.f19451e == null || this.f19460a == null) {
                    return;
                }
                GDTATSplashAdapter.this.f19451e.showAd(this.f19460a);
            } catch (Throwable unused) {
                if (((CustomSplashAdapter) GDTATSplashAdapter.this).mImpressionListener != null) {
                    ((ATBaseAdInternalAdapter) GDTATSplashAdapter.this).mDismissType = 99;
                    ((CustomSplashAdapter) GDTATSplashAdapter.this).mImpressionListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", "GDT Splash show with exception"));
                    ((CustomSplashAdapter) GDTATSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATSplashAdapter$c */
    public class C5401c implements DownloadConfirmListener {
        public C5401c() {
        }

        @Override // com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener
        public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
            if (((CustomSplashAdapter) GDTATSplashAdapter.this).mImpressionListener != null) {
                GDTDownloadFirmInfo gDTDownloadFirmInfo = new GDTDownloadFirmInfo();
                gDTDownloadFirmInfo.appInfoUrl = str;
                gDTDownloadFirmInfo.scenes = i;
                gDTDownloadFirmInfo.confirmCallBack = downloadConfirmCallBack;
                ((CustomSplashAdapter) GDTATSplashAdapter.this).mImpressionListener.onDownloadConfirm(activity, gDTDownloadFirmInfo);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATSplashAdapter$d */
    public class C5402d implements ADRewardListener {
        public C5402d() {
        }

        @Override // com.p1274qq.p1275e.comm.listeners.ADRewardListener
        public void onReward(Map<String, Object> map) {
            String str = GDTATSplashAdapter.this.f19447a;
            Objects.toString(map);
            if (GDTATSplashAdapter.this.f19455i == null) {
                GDTATSplashAdapter.this.f19455i = new HashMap();
            }
            GDTATSplashAdapter.this.f19455i.put(ATAdConst.REWARD_EXTRA.REWARD_INFO, map);
            if (((CustomSplashAdapter) GDTATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) GDTATSplashAdapter.this).mImpressionListener.onSplashAdReward();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return GDTATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        this.f19451e = null;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        this.f19449c = ATInitMediation.getStringFromMap(map, "unit_id");
        GDTATInitManager.getInstance().m16229a(context, map, map2, aTBidRequestInfoListener);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(0, GDTATAdapter.class);
        map.put(3, GDTATInterstitialAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter
    public ATInitMediation getMediationInitManager() {
        return GDTATInitManager.getInstance();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19455i;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return GDTATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19449c;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return GDTATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        return this.f19450d;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        m16336a(map, map2);
        if (TextUtils.isEmpty(this.f19448b) || TextUtils.isEmpty(this.f19449c)) {
            notifyATLoadFail("", "GTD appid or unitId is empty.");
        } else {
            GDTATInitManager.getInstance().initSDK(context, map, new C5399a(context.getApplicationContext(), map, map2));
        }
    }

    @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
    public void onADClicked() {
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdClicked();
        }
    }

    @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
    public void onADDismissed() {
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdDismiss();
        }
    }

    @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
    public void onADExposure() {
        try {
            GDTATInitManager.getInstance().m16232a(getShowId(), new WeakReference(this.f19451e));
        } catch (Throwable unused) {
        }
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdShow();
        }
    }

    @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
    public void onADLoaded(long j) {
        this.f19450d = true;
        SplashAD splashAD = this.f19451e;
        if (splashAD != null && this.f19452f) {
            splashAD.setDownloadConfirmListener(new C5401c());
        }
        SplashAD splashAD2 = this.f19451e;
        if (splashAD2 != null) {
            this.f19455i = GDTATInitManager.getInstance().m16227a(splashAD2.getExtraInfo(), this.f19455i);
        }
        try {
            SplashAD splashAD3 = this.f19451e;
            if (splashAD3 != null) {
                splashAD3.setRewardListener(new C5402d());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!this.f19454h) {
            ATCustomLoadListener aTCustomLoadListener = this.mLoadListener;
            if (aTCustomLoadListener != null) {
                aTCustomLoadListener.onAdCacheLoaded(new BaseAd[0]);
                return;
            }
            return;
        }
        if (this.mBiddingListener != null) {
            SplashAD splashAD4 = this.f19451e;
            if (splashAD4 == null) {
                notifyATLoadFail("", "GDT: SplashAD had been destroy.");
                return;
            }
            double ecpm = splashAD4.getECPM();
            GDTATBiddingNotice gDTATBiddingNotice = new GDTATBiddingNotice(this.f19451e);
            this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", gDTATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
        }
    }

    @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
    public void onADPresent() {
    }

    @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
    public void onADTick(long j) {
    }

    @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
    public void onNoAD(AdError adError) {
        if (adError == null) {
            notifyATLoadFail("", "GDT Splash show fail");
            CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
            if (customSplashEventListener != null) {
                customSplashEventListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", "GDT Splash show fail"));
                this.mImpressionListener.onSplashAdDismiss();
                return;
            }
            return;
        }
        notifyATLoadFail(adError.getErrorCode() + "", adError.getErrorMsg());
        if (this.mImpressionListener != null) {
            Log.e(this.f19447a, "GDT Splash show fail:[errorCode:" + adError.getErrorCode() + ",errorMsg:" + adError.getErrorMsg() + "]");
            this.mDismissType = 99;
            CustomSplashEventListener customSplashEventListener2 = this.mImpressionListener;
            StringBuilder sb = new StringBuilder();
            sb.append("");
            sb.append(adError.getErrorCode());
            customSplashEventListener2.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, sb.toString(), adError.getErrorMsg()));
            this.mImpressionListener.onSplashAdDismiss();
        }
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        if (viewGroup != null) {
            if (!this.f19450d || this.f19451e == null) {
                return;
            }
            viewGroup.post(new RunnableC5400b(viewGroup));
            return;
        }
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            this.mDismissType = 99;
            customSplashEventListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", "Container is null"));
            this.mImpressionListener.onSplashAdDismiss();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19454h = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16334a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        GDTATInitManager.getInstance().setExtraUserData(map2);
        if (!TextUtils.isEmpty(this.f19453g) && !this.f19454h) {
            this.f19451e = new SplashAD(context, this.f19449c, this, this.mFetchAdTimeout, this.f19453g);
        } else {
            this.f19451e = new SplashAD(context, this.f19449c, this, this.mFetchAdTimeout);
            LoadAdParams loadAdParamsM16226a = GDTATInitManager.getInstance().m16226a(map);
            if (loadAdParamsM16226a != null) {
                this.f19451e.setLoadAdParams(loadAdParamsM16226a);
            }
        }
        this.f19451e.fetchAdOnly();
    }

    /* JADX INFO: renamed from: a */
    private void m16336a(Map<String, Object> map, Map<String, Object> map2) {
        this.f19448b = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19449c = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19453g = ATInitMediation.getStringFromMap(map, "payload");
        this.f19450d = false;
        this.f19452f = ATInitMediation.getBooleanFromMap(map2, ATAdConst.KEY.AD_CLICK_CONFIRM_STATUS, false);
    }
}
