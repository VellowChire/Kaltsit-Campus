package com.anythink.network.beizi;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashAdapter;
import com.anythink.splashad.unitgroup.api.CustomSplashEventListener;
import com.beizi.fusion.AdListener;
import com.beizi.fusion.SplashAd;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class BzATSplashAdapter extends CustomSplashAdapter {

    /* JADX INFO: renamed from: a */
    private final String f19309a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b */
    private String f19310b = "";

    /* JADX INFO: renamed from: c */
    boolean f19311c = false;

    /* JADX INFO: renamed from: d */
    private SplashAd f19312d;

    /* JADX INFO: renamed from: e */
    private boolean f19313e;

    /* JADX INFO: renamed from: f */
    private Context f19314f;

    /* JADX INFO: renamed from: g */
    private Map<String, Object> f19315g;

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATSplashAdapter$a */
    public class C5375a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19316a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19317b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19318c;

        public C5375a(Context context, Map map, Map map2) {
            this.f19316a = context;
            this.f19317b = map;
            this.f19318c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            BzATSplashAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            BzATSplashAdapter.this.m16188a(this.f19316a, this.f19317b, this.f19318c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATSplashAdapter$b */
    public class C5376b implements AdListener {
        public C5376b() {
        }

        @Override // com.beizi.fusion.AdListener
        public void onAdClicked() {
            String unused = BzATSplashAdapter.this.f19309a;
            if (((CustomSplashAdapter) BzATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) BzATSplashAdapter.this).mImpressionListener.onSplashAdClicked();
            }
        }

        @Override // com.beizi.fusion.AdListener
        public void onAdClosed() {
            String unused = BzATSplashAdapter.this.f19309a;
            if (((CustomSplashAdapter) BzATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) BzATSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
            }
        }

        @Override // com.beizi.fusion.AdListener
        public void onAdFailedToLoad(int i) {
            String unused = BzATSplashAdapter.this.f19309a;
            BzATSplashAdapter.this.notifyATLoadFail(String.valueOf(i), "i:" + i);
        }

        @Override // com.beizi.fusion.AdListener
        public void onAdLoaded() {
            String unused = BzATSplashAdapter.this.f19309a;
            Objects.toString(BzATSplashAdapter.this.f19312d);
            if (BzATSplashAdapter.this.f19312d == null) {
                BzATSplashAdapter.this.notifyATLoadFail("", "mSplashAd is null");
                return;
            }
            BzATSplashAdapter.this.f19315g = BzATInitManager.getInstance().m16138a(BzATSplashAdapter.this.f19312d.getCustomExtraJsonData(), BzATSplashAdapter.this.f19315g);
            BzATSplashAdapter.this.f19313e = true;
            BzATSplashAdapter bzATSplashAdapter = BzATSplashAdapter.this;
            if (!bzATSplashAdapter.f19311c) {
                if (((ATBaseAdInternalAdapter) bzATSplashAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) BzATSplashAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (bzATSplashAdapter.mBiddingListener != null) {
                String unused2 = bzATSplashAdapter.f19309a;
                BzATSplashAdapter.this.f19312d.getECPM();
                int ecpm = BzATSplashAdapter.this.f19312d.getECPM();
                if (ecpm <= 0) {
                    BzATSplashAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                    return;
                }
                BzATBiddingNotice bzATBiddingNotice = new BzATBiddingNotice(BzATSplashAdapter.this.f19312d);
                BzATSplashAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", bzATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // com.beizi.fusion.AdListener
        public void onAdShown() {
            String unused = BzATSplashAdapter.this.f19309a;
            if (((CustomSplashAdapter) BzATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) BzATSplashAdapter.this).mImpressionListener.onSplashAdShow();
            }
        }

        @Override // com.beizi.fusion.AdListener
        public void onAdTick(long j) {
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return BzATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        try {
            SplashAd splashAd = this.f19312d;
            if (splashAd != null) {
                splashAd.cancel(this.f19314f);
                this.f19312d = null;
            }
            this.f19313e = false;
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19315g;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return BzATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19310b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return BzATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        return this.f19312d != null && this.f19313e;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (!m16192a(map, map2)) {
            notifyATLoadFail("", "app_id or slot_id is empty!");
        } else {
            BzATInitManager.getInstance().initSDK(context, map, new C5375a(context.getApplicationContext(), map, map2));
        }
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        try {
            Objects.toString(viewGroup);
            SplashAd splashAd = this.f19312d;
            if (splashAd == null || !this.f19313e) {
                m16190a("mSplashAd is null or is not ready");
            } else {
                splashAd.show(viewGroup);
            }
            this.f19313e = false;
        } catch (Throwable th) {
            m16190a(th.getMessage());
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19311c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16188a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        int iM16185a = 0;
        try {
            this.f19313e = false;
            this.f19314f = context;
            Thread.currentThread().getName();
            int iM16185a2 = map2.containsKey(ATAdConst.KEY.AD_WIDTH) ? m16185a(context, Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString())) : 0;
            try {
                if (map2.containsKey(ATAdConst.KEY.AD_HEIGHT)) {
                    iM16185a = m16185a(context, Integer.parseInt(map2.get(ATAdConst.KEY.AD_HEIGHT).toString()));
                }
            } catch (Throwable unused) {
            }
            if (iM16185a2 <= 0) {
                iM16185a2 = m16185a(context, context.getResources().getDisplayMetrics().widthPixels);
            }
            if (iM16185a <= 0) {
                iM16185a = m16185a(context, context.getResources().getDisplayMetrics().heightPixels);
            }
            SplashAd splashAd = new SplashAd(context, null, this.f19310b, new C5376b(), this.mFetchAdTimeout);
            this.f19312d = splashAd;
            splashAd.loadAd(iM16185a2, iM16185a);
        } catch (Throwable th) {
            notifyATLoadFail("", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m16185a(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    private void m16190a(String str) {
        this.mDismissType = 99;
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", str));
            this.mImpressionListener.onSplashAdDismiss();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m16192a(Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19310b = ATInitMediation.getStringFromMap(map, "unit_id");
        return (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(this.f19310b)) ? false : true;
    }
}
