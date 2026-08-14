package com.anythink.network.octopus;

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
import com.octopus.p1218ad.SplashAd;
import com.octopus.p1218ad.SplashAdListener;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATSplashAdapter extends CustomSplashAdapter {

    /* JADX INFO: renamed from: a */
    private final String f19919a = ZyATSplashAdapter.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private String f19920b = "";

    /* JADX INFO: renamed from: c */
    boolean f19921c = false;

    /* JADX INFO: renamed from: d */
    private SplashAd f19922d;

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATSplashAdapter$a */
    public class C5496a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19923a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19924b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19925c;

        public C5496a(Context context, Map map, Map map2) {
            this.f19923a = context;
            this.f19924b = map;
            this.f19925c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            ZyATSplashAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            ZyATSplashAdapter.this.m16733a(this.f19923a, this.f19924b, this.f19925c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATSplashAdapter$b */
    public class C5497b implements SplashAdListener {
        public C5497b() {
        }

        @Override // com.octopus.p1218ad.SplashAdListener
        public void onAdCacheLoaded(boolean z) {
            String unused = ZyATSplashAdapter.this.f19919a;
        }

        @Override // com.octopus.p1218ad.SplashAdListener
        public void onAdClicked() {
            String unused = ZyATSplashAdapter.this.f19919a;
            if (((CustomSplashAdapter) ZyATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) ZyATSplashAdapter.this).mImpressionListener.onSplashAdClicked();
            }
        }

        @Override // com.octopus.p1218ad.SplashAdListener
        public void onAdClosed() {
            String unused = ZyATSplashAdapter.this.f19919a;
            if (((CustomSplashAdapter) ZyATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) ZyATSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
            }
        }

        @Override // com.octopus.p1218ad.SplashAdListener
        public void onAdFailedToLoad(int i) {
            String unused = ZyATSplashAdapter.this.f19919a;
            ZyATSplashAdapter.this.notifyATLoadFail(String.valueOf(i), "i:" + i);
        }

        @Override // com.octopus.p1218ad.SplashAdListener
        public void onAdLoaded() {
            String unused = ZyATSplashAdapter.this.f19919a;
            Objects.toString(ZyATSplashAdapter.this.f19922d);
            if (ZyATSplashAdapter.this.f19922d == null) {
                ZyATSplashAdapter.this.notifyATLoadFail("", "mSplashAd is null");
                return;
            }
            ZyATSplashAdapter zyATSplashAdapter = ZyATSplashAdapter.this;
            if (!zyATSplashAdapter.f19921c) {
                if (((ATBaseAdInternalAdapter) zyATSplashAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) ZyATSplashAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (zyATSplashAdapter.mBiddingListener != null) {
                String unused2 = zyATSplashAdapter.f19919a;
                ZyATSplashAdapter.this.f19922d.getPrice();
                ZyATSplashAdapter.this.f19922d.isLoaded();
                int price = ZyATSplashAdapter.this.f19922d.getPrice();
                if (price <= 0) {
                    ZyATSplashAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + price));
                    return;
                }
                ZyATBiddingNotice zyATBiddingNotice = new ZyATBiddingNotice(ZyATSplashAdapter.this.f19922d);
                ZyATSplashAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(price, System.currentTimeMillis() + "", zyATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // com.octopus.p1218ad.SplashAdListener
        public void onAdShown() {
            String unused = ZyATSplashAdapter.this.f19919a;
            if (((CustomSplashAdapter) ZyATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) ZyATSplashAdapter.this).mImpressionListener.onSplashAdShow();
            }
        }

        @Override // com.octopus.p1218ad.SplashAdListener
        public void onAdTick(long j) {
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return ZyATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        SplashAd splashAd = this.f19922d;
        if (splashAd != null) {
            splashAd.destroy();
            this.f19922d = null;
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return ZyATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19920b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return ZyATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        SplashAd splashAd = this.f19922d;
        return splashAd != null && splashAd.isValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (!m16736a(map, map2)) {
            notifyATLoadFail("", "app_id or slot_id is empty!");
        } else {
            ZyATInitManager.getInstance().initSDK(context, map, new C5496a(context.getApplicationContext(), map, map2));
        }
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        try {
            Objects.toString(viewGroup);
            SplashAd splashAd = this.f19922d;
            if (splashAd == null || !splashAd.isValid()) {
                m16735a("mSplashAd is null or is not ready");
            } else {
                this.f19922d.showAd(viewGroup);
            }
        } catch (Throwable th) {
            m16735a(th.getMessage());
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19921c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16733a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        try {
            Thread.currentThread().getName();
            SplashAd splashAd = new SplashAd(context, this.f19920b, new C5497b());
            this.f19922d = splashAd;
            splashAd.openAdInNativeBrowser(true);
        } catch (Throwable th) {
            notifyATLoadFail("", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16735a(String str) {
        this.mDismissType = 99;
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", str));
            this.mImpressionListener.onSplashAdDismiss();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m16736a(Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19920b = ATInitMediation.getStringFromMap(map, "unit_id");
        return (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(this.f19920b)) ? false : true;
    }
}
