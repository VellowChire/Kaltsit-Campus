package com.anythink.network.gdt;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.anythink.banner.unitgroup.api.CustomBannerAdapter;
import com.anythink.banner.unitgroup.api.CustomBannerEventListener;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener;
import com.p1274qq.p1275e.ads.banner2.UnifiedBannerView;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmCallBack;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.util.AdError;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GDTATBannerAdapter extends CustomBannerAdapter {

    /* JADX INFO: renamed from: b */
    String f19341b;

    /* JADX INFO: renamed from: c */
    String f19342c;

    /* JADX INFO: renamed from: d */
    String f19343d;

    /* JADX INFO: renamed from: e */
    UnifiedBannerView f19344e;

    /* JADX INFO: renamed from: g */
    int f19346g;

    /* JADX INFO: renamed from: h */
    boolean f19347h;

    /* JADX INFO: renamed from: i */
    boolean f19348i;

    /* JADX INFO: renamed from: j */
    private Map<String, Object> f19349j;

    /* JADX INFO: renamed from: a */
    private final String f19340a = GDTATBannerAdapter.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    int f19345f = 0;

    /* JADX INFO: renamed from: k */
    DownloadConfirmListener f19350k = new C5382a();

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATBannerAdapter$a */
    public class C5382a implements DownloadConfirmListener {
        public C5382a() {
        }

        @Override // com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener
        public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
            if (GDTATBannerAdapter.this.mImpressionEventListener != null) {
                GDTDownloadFirmInfo gDTDownloadFirmInfo = new GDTDownloadFirmInfo();
                gDTDownloadFirmInfo.appInfoUrl = str;
                gDTDownloadFirmInfo.scenes = i;
                gDTDownloadFirmInfo.confirmCallBack = downloadConfirmCallBack;
                GDTATBannerAdapter.this.mImpressionEventListener.onDownloadConfirm(activity, gDTDownloadFirmInfo);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATBannerAdapter$b */
    public class C5383b implements UnifiedBannerADListener {
        public C5383b() {
        }

        @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
        public void onADClicked() {
            CustomBannerEventListener customBannerEventListener = GDTATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClicked();
            }
        }

        @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
        public void onADClosed() {
            CustomBannerEventListener customBannerEventListener = GDTATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClose();
            }
        }

        @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
        public void onADExposure() {
            try {
                GDTATInitManager.getInstance().m16232a(GDTATBannerAdapter.this.getShowId(), new WeakReference(GDTATBannerAdapter.this.f19344e));
            } catch (Throwable unused) {
            }
            CustomBannerEventListener customBannerEventListener = GDTATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdShow();
            }
        }

        @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
        public void onADLeftApplication() {
        }

        @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
        public void onADReceive() {
            UnifiedBannerView unifiedBannerView;
            GDTATBannerAdapter gDTATBannerAdapter = GDTATBannerAdapter.this;
            if (gDTATBannerAdapter.f19347h && (unifiedBannerView = gDTATBannerAdapter.f19344e) != null) {
                unifiedBannerView.setDownloadConfirmListener(gDTATBannerAdapter.f19350k);
            }
            GDTATBannerAdapter gDTATBannerAdapter2 = GDTATBannerAdapter.this;
            if (gDTATBannerAdapter2.f19344e != null) {
                gDTATBannerAdapter2.f19349j = GDTATInitManager.getInstance().m16227a(GDTATBannerAdapter.this.f19344e.getExtraInfo(), GDTATBannerAdapter.this.f19349j);
            }
            GDTATBannerAdapter gDTATBannerAdapter3 = GDTATBannerAdapter.this;
            if (!gDTATBannerAdapter3.f19348i) {
                if (((ATBaseAdInternalAdapter) gDTATBannerAdapter3).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) GDTATBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                }
            } else if (gDTATBannerAdapter3.mBiddingListener != null) {
                UnifiedBannerView unifiedBannerView2 = gDTATBannerAdapter3.f19344e;
                if (unifiedBannerView2 == null) {
                    gDTATBannerAdapter3.notifyATLoadFail("", "GDT: Offer had been destroy.");
                    return;
                }
                double ecpm = unifiedBannerView2.getECPM();
                GDTATBiddingNotice gDTATBiddingNotice = new GDTATBiddingNotice(GDTATBannerAdapter.this.f19344e);
                GDTATBannerAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", gDTATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
        public void onNoAD(AdError adError) {
            GDTATBannerAdapter gDTATBannerAdapter = GDTATBannerAdapter.this;
            gDTATBannerAdapter.f19344e = null;
            gDTATBannerAdapter.notifyATLoadFail(String.valueOf(adError.getErrorCode()), adError.getErrorMsg());
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATBannerAdapter$c */
    public class RunnableC5384c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19353a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19354b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19355c;

        /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATBannerAdapter$c$a */
        public class a implements MediationInitCallback {
            public a() {
            }

            @Override // com.anythink.core.api.MediationInitCallback
            public void onFail(String str) {
                GDTATBannerAdapter.this.notifyATLoadFail("", str);
            }

            @Override // com.anythink.core.api.MediationInitCallback
            public void onSuccess() {
                RunnableC5384c runnableC5384c = RunnableC5384c.this;
                GDTATBannerAdapter.this.m16213a((Activity) runnableC5384c.f19353a, runnableC5384c.f19354b, runnableC5384c.f19355c);
            }
        }

        public RunnableC5384c(Context context, Map map, Map map2) {
            this.f19353a = context;
            this.f19354b = map;
            this.f19355c = map2;
        }

        @Override // java.lang.Runnable
        public void run() {
            GDTATInitManager.getInstance().initSDK(this.f19353a, this.f19354b, new a());
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return GDTATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        UnifiedBannerView unifiedBannerView = this.f19344e;
        if (unifiedBannerView != null) {
            unifiedBannerView.destroy();
            this.f19344e = null;
        }
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        return this.f19344e;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        this.f19342c = ATInitMediation.getStringFromMap(map, "unit_id");
        GDTATInitManager.getInstance().m16229a(context, map, map2, aTBidRequestInfoListener);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(0, GDTATAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter
    public ATInitMediation getMediationInitManager() {
        return GDTATInitManager.getInstance();
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19349j;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return GDTATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19342c;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return GDTATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        m16215a(map, map2);
        if (TextUtils.isEmpty(this.f19341b) || TextUtils.isEmpty(this.f19342c)) {
            notifyATLoadFail("", "GTD appid or unitId is empty.");
        } else if (context instanceof Activity) {
            runOnNetworkRequestThread(new RunnableC5384c(context, map, map2));
        } else {
            notifyATLoadFail("", "Context must be activity.");
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19348i = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16213a(Activity activity, Map<String, Object> map, Map<String, Object> map2) {
        UnifiedBannerView unifiedBannerView;
        GDTATInitManager.getInstance().setExtraUserData(map2);
        C5383b c5383b = new C5383b();
        if (!TextUtils.isEmpty(this.f19343d) && !this.f19348i) {
            unifiedBannerView = new UnifiedBannerView(activity, this.f19342c, c5383b, null, this.f19343d);
        } else {
            UnifiedBannerView unifiedBannerView2 = new UnifiedBannerView(activity, this.f19342c, c5383b);
            LoadAdParams loadAdParamsM16226a = GDTATInitManager.getInstance().m16226a(map);
            if (loadAdParamsM16226a != null) {
                unifiedBannerView2.setLoadAdParams(loadAdParamsM16226a);
            }
            unifiedBannerView = unifiedBannerView2;
        }
        int i = this.f19346g;
        if (i > 0) {
            unifiedBannerView.setRefresh(i);
        } else {
            unifiedBannerView.setRefresh(0);
        }
        int intFromMap = -2;
        if (map2 != null) {
            try {
                intFromMap = map2.containsKey(ATAdConst.KEY.AD_WIDTH) ? ATInitMediation.getIntFromMap(map2, ATAdConst.KEY.AD_WIDTH, -1) : -1;
                if (map2.containsKey(ATAdConst.KEY.AD_HEIGHT)) {
                    intFromMap = ATInitMediation.getIntFromMap(map2, ATAdConst.KEY.AD_HEIGHT, -2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        unifiedBannerView.setLayoutParams(new FrameLayout.LayoutParams(intFromMap, intFromMap));
        this.f19344e = unifiedBannerView;
        unifiedBannerView.loadAD();
    }

    /* JADX INFO: renamed from: a */
    private void m16215a(Map<String, Object> map, Map<String, Object> map2) {
        this.f19341b = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19342c = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19345f = ATInitMediation.getIntFromMap(map, "unit_version");
        this.f19343d = ATInitMediation.getStringFromMap(map, "payload");
        this.f19347h = ATInitMediation.getBooleanFromMap(map2, ATAdConst.KEY.AD_CLICK_CONFIRM_STATUS, false);
        this.f19346g = 0;
        try {
            if (map.containsKey("nw_rft")) {
                this.f19346g = (int) (ATInitMediation.getIntFromMap(map, "nw_rft") / 1000.0f);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
