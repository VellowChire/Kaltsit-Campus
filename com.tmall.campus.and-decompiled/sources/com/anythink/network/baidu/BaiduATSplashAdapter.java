package com.anythink.network.baidu;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashEventListener;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.SplashAd;
import com.baidu.mobads.sdk.api.SplashInteractionListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduATSplashAdapter extends CustomSplashAdapter {

    /* JADX INFO: renamed from: d */
    SplashAd f19184d;

    /* JADX INFO: renamed from: e */
    String f19185e;

    /* JADX INFO: renamed from: k */
    private Map<String, Object> f19191k;

    /* JADX INFO: renamed from: a */
    private final String f19181a = BaiduATSplashAdapter.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    String f19182b = "";

    /* JADX INFO: renamed from: c */
    String f19183c = "2";

    /* JADX INFO: renamed from: f */
    private double f19186f = 0.0d;

    /* JADX INFO: renamed from: g */
    boolean f19187g = false;

    /* JADX INFO: renamed from: h */
    boolean f19188h = false;

    /* JADX INFO: renamed from: i */
    boolean f19189i = false;

    /* JADX INFO: renamed from: j */
    boolean f19190j = false;

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATSplashAdapter$a */
    public class C5354a implements SplashInteractionListener {
        public C5354a() {
        }

        @Override // com.baidu.mobads.sdk.api.SplashAdListener
        public void onADLoaded() {
            BaiduATSplashAdapter.this.m16084b();
            BaiduATSplashAdapter baiduATSplashAdapter = BaiduATSplashAdapter.this;
            if (baiduATSplashAdapter.f19190j) {
                baiduATSplashAdapter.f19188h = true;
            }
            BaiduATInitManager baiduATInitManager = BaiduATInitManager.getInstance();
            BaiduATSplashAdapter baiduATSplashAdapter2 = BaiduATSplashAdapter.this;
            baiduATInitManager.m15992a(baiduATSplashAdapter2.f19189i, baiduATSplashAdapter2.f19184d, ((ATBaseAdInternalAdapter) baiduATSplashAdapter2).mLoadListener, BaiduATSplashAdapter.this.mBiddingListener);
        }

        @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
        public void onAdCacheFailed() {
            BaiduATSplashAdapter baiduATSplashAdapter = BaiduATSplashAdapter.this;
            if (baiduATSplashAdapter.f19188h) {
                return;
            }
            baiduATSplashAdapter.notifyATLoadFail("", "onAdCacheFailed");
        }

        @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
        public void onAdCacheSuccess() {
            BaiduATSplashAdapter baiduATSplashAdapter = BaiduATSplashAdapter.this;
            baiduATSplashAdapter.f19188h = true;
            baiduATSplashAdapter.m16078a();
        }

        @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
        public void onAdClick() {
            if (((CustomSplashAdapter) BaiduATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) BaiduATSplashAdapter.this).mImpressionListener.onSplashAdClicked();
            }
        }

        @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
        public void onAdDismissed() {
            if (((CustomSplashAdapter) BaiduATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) BaiduATSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
            }
        }

        @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
        public void onAdExposed() {
            String unused = BaiduATSplashAdapter.this.f19181a;
            if (!BaiduATSplashAdapter.this.f19183c.equals("2") || ((CustomSplashAdapter) BaiduATSplashAdapter.this).mImpressionListener == null) {
                return;
            }
            ((CustomSplashAdapter) BaiduATSplashAdapter.this).mImpressionListener.onSplashAdShow();
        }

        @Override // com.baidu.mobads.sdk.api.SplashAdListener
        public void onAdFailed(String str) {
            BaiduATSplashAdapter baiduATSplashAdapter = BaiduATSplashAdapter.this;
            if (!baiduATSplashAdapter.f19188h) {
                BaiduATSplashAdapter.this.notifyATLoadFail("", str, new BaiduATBiddingNotice(baiduATSplashAdapter.f19184d), ATAdConst.CURRENCY.RMB_CENT);
                return;
            }
            Log.e(baiduATSplashAdapter.f19181a, "onAdFailed: " + str);
            ((ATBaseAdInternalAdapter) BaiduATSplashAdapter.this).mDismissType = 99;
            if (((CustomSplashAdapter) BaiduATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) BaiduATSplashAdapter.this).mImpressionListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", str));
                ((CustomSplashAdapter) BaiduATSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
            }
        }

        @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
        public void onAdPresent() {
            String unused = BaiduATSplashAdapter.this.f19181a;
            if (!BaiduATSplashAdapter.this.f19183c.equals("1") || ((CustomSplashAdapter) BaiduATSplashAdapter.this).mImpressionListener == null) {
                return;
            }
            ((CustomSplashAdapter) BaiduATSplashAdapter.this).mImpressionListener.onSplashAdShow();
        }

        @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
        public void onAdSkip() {
            ((ATBaseAdInternalAdapter) BaiduATSplashAdapter.this).mDismissType = 2;
        }

        @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
        public void onLpClosed() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATSplashAdapter$b */
    public class C5355b implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19193a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19194b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19195c;

        public C5355b(Context context, Map map, Map map2) {
            this.f19193a = context;
            this.f19194b = map;
            this.f19195c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            if (((ATBaseAdInternalAdapter) BaiduATSplashAdapter.this).mLoadListener != null) {
                ((ATBaseAdInternalAdapter) BaiduATSplashAdapter.this).mLoadListener.onAdLoadError("", str);
            }
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            BaiduATSplashAdapter baiduATSplashAdapter = BaiduATSplashAdapter.this;
            baiduATSplashAdapter.m16079a(this.f19193a, baiduATSplashAdapter.f19187g, this.f19194b, this.f19195c);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return BaiduATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        SplashAd splashAd = this.f19184d;
        if (splashAd != null) {
            splashAd.destroy();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(0, BaiduATAdapter.class);
        map.put(3, BaiduATInterstitialAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19191k;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return BaiduATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19182b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return BaiduATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        SplashAd splashAd = this.f19184d;
        if (splashAd == null) {
            return false;
        }
        if (this.f19190j && this.f19188h) {
            return true;
        }
        return splashAd.isReady();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19188h = false;
        m16081a(map, map2);
        if (TextUtils.isEmpty(this.f19185e) || TextUtils.isEmpty(this.f19182b)) {
            notifyATLoadFail("", " app_id ,ad_place_id is empty.");
        } else {
            Context applicationContext = context.getApplicationContext();
            BaiduATInitManager.getInstance().initSDK(applicationContext, map, new C5355b(applicationContext, map, map2));
        }
    }

    public void setDismissType(int i) {
        this.mDismissType = i;
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        this.f19188h = false;
        SplashAd splashAd = this.f19184d;
        if (splashAd != null) {
            splashAd.show(viewGroup);
            return;
        }
        this.mDismissType = 99;
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", "Baidu Splash show fail: mSplashAd = null"));
            this.mImpressionListener.onSplashAdDismiss();
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19189i = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m16084b() {
        SplashAd splashAd = this.f19184d;
        if (splashAd != null) {
            this.f19191k = BaiduATInitManager.getInstance().m15989a(splashAd.getAdDataForKey("request_id"), this.f19191k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16079a(Context context, boolean z, Map<String, Object> map, Map<String, Object> map2) {
        RequestParameters.Builder builder = new RequestParameters.Builder();
        builder.addExtra("timeout", String.valueOf(this.mFetchAdTimeout));
        builder.addExtra(SplashAd.KEY_DISPLAY_DOWNLOADINFO, "true");
        builder.addExtra(SplashAd.KEY_POPDIALOG_DOWNLOAD, String.valueOf(z));
        int intFromMap = ATInitMediation.getIntFromMap(map2, ATAdConst.KEY.AD_WIDTH, 0);
        int intFromMap2 = ATInitMediation.getIntFromMap(map2, ATAdConst.KEY.AD_HEIGHT, 0);
        if (intFromMap > 0 && intFromMap2 > 0) {
            builder.setWidth(m16075a(context, intFromMap));
            builder.setHeight(m16075a(context, intFromMap2));
        }
        BaiduATInitManager.getInstance().m15990a(this.f19182b, builder, map, map2);
        this.f19184d = new SplashAd(context.getApplicationContext(), this.f19182b, builder.build(), new C5354a());
        if (this.f19189i && this.f19186f > 0.0d) {
            if (ATSDK.isNetworkLogDebug()) {
                Log.i("BaiduATSplashAdapter", "setBidFloor:" + ((int) this.f19186f));
            }
            this.f19184d.setBidFloor((int) this.f19186f);
        }
        this.f19184d.setAppSid(BaiduATInitManager.getInstance().getApp_id());
        this.f19184d.load();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16078a() {
        double d;
        if (this.f19189i) {
            if (this.mBiddingListener != null) {
                SplashAd splashAd = this.f19184d;
                if (splashAd != null) {
                    String pecpm = splashAd.getPECPM();
                    if (this.f19191k == null) {
                        this.f19191k = new HashMap();
                    }
                    this.f19191k.put(BaiduATConst.EN_P_KEY, pecpm);
                    String eCPMLevel = this.f19184d.getECPMLevel();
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
                    ATBiddingResult aTBiddingResultSuccess = ATBiddingResult.success(d, System.currentTimeMillis() + "", new BaiduATBiddingNotice(this.f19184d), ATAdConst.CURRENCY.RMB_CENT);
                    aTBiddingResultSuccess.setExtra(pecpm);
                    this.mBiddingListener.onC2SBiddingResultWithCache(aTBiddingResultSuccess, null);
                    return;
                }
                notifyATLoadFail("", "Baidu: SplashAd had been destroyed.");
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
    private void m16081a(Map<String, Object> map, Map<String, Object> map2) {
        this.f19185e = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19182b = ATInitMediation.getStringFromMap(map, "ad_place_id");
        this.f19183c = ATInitMediation.getStringFromMap(map, "bd_imp_type", "2");
        this.f19186f = ATInitMediation.getDoubleFromMap(map, "bid_floor");
        this.f19187g = ATInitMediation.getBooleanFromMap(map2, ATAdConst.KEY.AD_CLICK_CONFIRM_STATUS);
        this.f19190j = ATInitMediation.getIntFromMap(map, "ad_s_reqf_mode") == 2;
    }

    /* JADX INFO: renamed from: a */
    private static int m16075a(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }
}
