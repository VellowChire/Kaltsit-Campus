package com.anythink.network.octopus;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener;
import com.anythink.network.octopus.ZyATInterstitial;
import com.octopus.p1218ad.FullScreenVideoAd;
import com.octopus.p1218ad.IBidding;
import com.octopus.p1218ad.InterstitialAd;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATInterstitialAdapter extends CustomInterstitialAdapter implements ZyATInterstitial.AdListener {
    public static final String TAG = "ZyATInterstitialAdapter";

    /* JADX INFO: renamed from: a */
    private ZyATInterstitial f19891a;

    /* JADX INFO: renamed from: b */
    private String f19892b;

    /* JADX INFO: renamed from: c */
    boolean f19893c = false;

    /* JADX INFO: renamed from: d */
    private String f19894d = "0";

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATInterstitialAdapter$a */
    public class C5491a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19895a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19896b;

        public C5491a(Context context, Map map) {
            this.f19895a = context;
            this.f19896b = map;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            ZyATInterstitialAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            ZyATInterstitialAdapter.this.m16707a(this.f19895a, this.f19896b);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return ZyATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        ZyATInterstitial zyATInterstitial = this.f19891a;
        if (zyATInterstitial != null) {
            zyATInterstitial.destroy();
            this.f19891a = null;
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return ZyATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19892b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return ZyATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        ZyATInterstitial zyATInterstitial = this.f19891a;
        return zyATInterstitial != null && zyATInterstitial.isReady();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19892b = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19894d = ATInitMediation.getStringFromMap(map, "unit_type", "0");
        if (TextUtils.isEmpty(this.f19892b) || context == null) {
            notifyATLoadFail("", "octopus: unit_id or context is empty");
        } else {
            Context applicationContext = context.getApplicationContext();
            ZyATInitManager.getInstance().initSDK(applicationContext, map, new C5491a(applicationContext, map));
        }
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial.AdListener
    public void onAdCacheLoaded(boolean z) {
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial.AdListener
    public void onAdClicked() {
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdClicked();
        }
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial.AdListener
    public void onAdClosed() {
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdVideoEnd();
        }
        CustomInterstitialEventListener customInterstitialEventListener2 = this.mImpressListener;
        if (customInterstitialEventListener2 != null) {
            customInterstitialEventListener2.onInterstitialAdClose();
        }
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial.AdListener
    public void onAdLoaded(IBidding iBidding) {
        Objects.toString(iBidding);
        if (iBidding == null) {
            notifyATLoadFail("", "object is null");
            return;
        }
        int price = 0;
        if (!this.f19893c) {
            ATCustomLoadListener aTCustomLoadListener = this.mLoadListener;
            if (aTCustomLoadListener != null) {
                aTCustomLoadListener.onAdCacheLoaded(new BaseAd[0]);
                return;
            }
            return;
        }
        if (this.mBiddingListener != null) {
            if (iBidding instanceof FullScreenVideoAd) {
                price = ((FullScreenVideoAd) iBidding).getPrice();
            } else if (iBidding instanceof InterstitialAd) {
                price = ((InterstitialAd) iBidding).getPrice();
            }
            if (price <= 0) {
                this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + price));
                return;
            }
            ZyATBiddingNotice zyATBiddingNotice = new ZyATBiddingNotice(iBidding);
            this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(price, System.currentTimeMillis() + "", zyATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
        }
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial.AdListener
    public void onAdShown() {
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdShow();
        }
        CustomInterstitialEventListener customInterstitialEventListener2 = this.mImpressListener;
        if (customInterstitialEventListener2 != null) {
            customInterstitialEventListener2.onInterstitialAdVideoStart();
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        try {
            Objects.toString(this.f19891a);
            ZyATInterstitial zyATInterstitial = this.f19891a;
            if (zyATInterstitial == null || !zyATInterstitial.isReady()) {
                CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
                if (customInterstitialEventListener != null) {
                    customInterstitialEventListener.onInterstitialAdVideoError("", "zyATInterstitialAd is null or is not ready");
                }
            } else {
                this.f19891a.showAd(activity);
            }
        } catch (Throwable th) {
            CustomInterstitialEventListener customInterstitialEventListener2 = this.mImpressListener;
            if (customInterstitialEventListener2 != null) {
                customInterstitialEventListener2.onInterstitialAdVideoError("", "zyATInterstitialAd show exception:" + th.getMessage());
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19893c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16707a(Context context, Map<String, Object> map) {
        try {
            Thread.currentThread().getName();
            if (this.f19894d.equals("0")) {
                this.f19891a = new ZyATInterstitialAd(this);
            } else {
                if (!this.f19894d.equals("1")) {
                    notifyATLoadFail("", "this version not support this mUnitType:" + this.f19894d);
                    return;
                }
                this.f19891a = new ZyATFullScreenVideoAd(this);
            }
            this.f19891a.loadAd(context, this.f19892b, map);
        } catch (Throwable th) {
            notifyATLoadFail("", "octopus startLoadAd exception:" + th.getMessage());
        }
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial.AdListener
    public void onAdFailedToLoad(String str, String str2) {
        notifyATLoadFail(str, str2);
    }

    @Override // com.anythink.network.octopus.ZyATInterstitial.AdListener
    public void onAdFailedToPLay(String str, String str2) {
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdVideoError(str, str2);
        }
    }
}
