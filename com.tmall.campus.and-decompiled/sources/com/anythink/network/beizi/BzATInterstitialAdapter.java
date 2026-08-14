package com.anythink.network.beizi;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter;
import com.anythink.interstitial.unitgroup.api.CustomInterstitialEventListener;
import com.beizi.fusion.InterstitialAd;
import com.beizi.fusion.InterstitialAdListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class BzATInterstitialAdapter extends CustomInterstitialAdapter {
    public static final String TAG = "BzATInterstitialAdapter";

    /* JADX INFO: renamed from: a */
    private InterstitialAd f19276a;

    /* JADX INFO: renamed from: b */
    private String f19277b;

    /* JADX INFO: renamed from: c */
    boolean f19278c = false;

    /* JADX INFO: renamed from: d */
    private int f19279d = 1;

    /* JADX INFO: renamed from: e */
    private Map<String, Object> f19280e;

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATInterstitialAdapter$a */
    public class C5369a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19281a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19282b;

        public C5369a(Context context, Map map) {
            this.f19281a = context;
            this.f19282b = map;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            BzATInterstitialAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            BzATInterstitialAdapter.this.m16141a(this.f19281a, (Map<String, Object>) this.f19282b);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATInterstitialAdapter$b */
    public class C5370b implements InterstitialAdListener {
        public C5370b() {
        }

        @Override // com.beizi.fusion.InterstitialAdListener
        public void onAdClick() {
            String str = BzATInterstitialAdapter.TAG;
            if (((CustomInterstitialAdapter) BzATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) BzATInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
            }
        }

        @Override // com.beizi.fusion.InterstitialAdListener
        public void onAdClosed() {
            String str = BzATInterstitialAdapter.TAG;
            if (((CustomInterstitialAdapter) BzATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) BzATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoEnd();
            }
            if (((CustomInterstitialAdapter) BzATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) BzATInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
            }
        }

        @Override // com.beizi.fusion.InterstitialAdListener
        public void onAdFailed(int i) {
            String str = BzATInterstitialAdapter.TAG;
            BzATInterstitialAdapter.this.notifyATLoadFail(String.valueOf(i), "");
        }

        @Override // com.beizi.fusion.InterstitialAdListener
        public void onAdLoaded() {
            String str = BzATInterstitialAdapter.TAG;
            Objects.toString(BzATInterstitialAdapter.this.f19276a);
            if (BzATInterstitialAdapter.this.f19276a == null) {
                BzATInterstitialAdapter.this.notifyATLoadFail("", "mInterstitialAd is null");
                return;
            }
            BzATInterstitialAdapter.this.f19280e = BzATInitManager.getInstance().m16138a(BzATInterstitialAdapter.this.f19276a.getCustomExtraJsonData(), BzATInterstitialAdapter.this.f19280e);
            BzATInterstitialAdapter bzATInterstitialAdapter = BzATInterstitialAdapter.this;
            if (!bzATInterstitialAdapter.f19278c) {
                if (((ATBaseAdInternalAdapter) bzATInterstitialAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) BzATInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (bzATInterstitialAdapter.mBiddingListener != null) {
                BzATInterstitialAdapter.this.f19276a.getECPM();
                int ecpm = BzATInterstitialAdapter.this.f19276a.getECPM();
                if (ecpm <= 0) {
                    BzATInterstitialAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                    return;
                }
                BzATBiddingNotice bzATBiddingNotice = new BzATBiddingNotice(BzATInterstitialAdapter.this.f19276a);
                BzATInterstitialAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", bzATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // com.beizi.fusion.InterstitialAdListener
        public void onAdShown() {
            String str = BzATInterstitialAdapter.TAG;
            if (((CustomInterstitialAdapter) BzATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) BzATInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
            }
            if (((CustomInterstitialAdapter) BzATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) BzATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoStart();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return BzATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        InterstitialAd interstitialAd = this.f19276a;
        if (interstitialAd != null) {
            interstitialAd.destroy();
            this.f19276a = null;
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(4, BzATSplashAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f19280e;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return BzATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19277b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return BzATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        InterstitialAd interstitialAd = this.f19276a;
        return interstitialAd != null && interstitialAd.isLoaded();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19277b = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19279d = ATInitMediation.getIntFromMap(map, "template_type", 1);
        if (TextUtils.isEmpty(this.f19277b) || context == null) {
            notifyATLoadFail("", "beizi: unit_id or context is empty");
        } else {
            Context applicationContext = context.getApplicationContext();
            BzATInitManager.getInstance().initSDK(applicationContext, map, new C5369a(applicationContext, map));
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        try {
            Objects.toString(this.f19276a);
            InterstitialAd interstitialAd = this.f19276a;
            if (interstitialAd == null || !interstitialAd.isLoaded()) {
                CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
                if (customInterstitialEventListener != null) {
                    customInterstitialEventListener.onInterstitialAdVideoError("", "mInterstitialAd is null or is not ready");
                }
            } else {
                this.f19276a.showAd(activity);
            }
        } catch (Throwable th) {
            CustomInterstitialEventListener customInterstitialEventListener2 = this.mImpressListener;
            if (customInterstitialEventListener2 != null) {
                customInterstitialEventListener2.onInterstitialAdVideoError("", "mInterstitialAd show exception:" + th.getMessage());
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19278c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16141a(Context context, Map<String, Object> map) {
        try {
            Thread.currentThread().getName();
            InterstitialAd interstitialAd = new InterstitialAd(context, this.f19277b, new C5370b(), 10000L, this.f19279d);
            this.f19276a = interstitialAd;
            interstitialAd.loadAd();
        } catch (Throwable th) {
            notifyATLoadFail("", "beizi startLoadAd exception:" + th.getMessage());
        }
    }
}
