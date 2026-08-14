package com.anythink.network.lingye;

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
import com.anythink.network.lingye.LyATInterstitial;
import java.util.Map;
import java.util.Objects;
import p007cj.mobile.CJFullScreenVideo;
import p007cj.mobile.CJInterstitial;

/* JADX INFO: loaded from: classes2.dex */
public class LyATInterstitialAdapter extends CustomInterstitialAdapter implements LyATInterstitial.AdListener {
    public static final String TAG = "Happy";

    /* JADX INFO: renamed from: a */
    private LyATInterstitial f19659a;

    /* JADX INFO: renamed from: b */
    private String f19660b;

    /* JADX INFO: renamed from: c */
    boolean f19661c = false;

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATInterstitialAdapter$a */
    public class C5440a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19662a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19663b;

        public C5440a(Context context, Map map) {
            this.f19662a = context;
            this.f19663b = map;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            LyATInterstitialAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            LyATInterstitialAdapter.this.m16512a(this.f19662a, this.f19663b);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return LyATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        LyATInterstitial lyATInterstitial = this.f19659a;
        if (lyATInterstitial != null) {
            lyATInterstitial.destroy();
            this.f19659a = null;
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return LyATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19660b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return LyATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        LyATInterstitial lyATInterstitial = this.f19659a;
        return lyATInterstitial != null && lyATInterstitial.isReady();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19660b = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap) || context == null) {
            notifyATLoadFail("", "lingye: unit_id or context is empty");
        } else {
            Context applicationContext = context.getApplicationContext();
            LyATInitManager.getInstance().initSDK(applicationContext, map, new C5440a(applicationContext, map));
        }
    }

    @Override // com.anythink.network.lingye.LyATInterstitial.AdListener
    public void onAdClicked() {
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdClicked();
        }
    }

    @Override // com.anythink.network.lingye.LyATInterstitial.AdListener
    public void onAdClosed() {
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdClose();
        }
    }

    @Override // com.anythink.network.lingye.LyATInterstitial.AdListener
    public void onAdLoaded(Object obj) {
        Objects.toString(obj);
        if (obj == null) {
            notifyATLoadFail("", "object is null");
            return;
        }
        int ecpm = 0;
        if (!this.f19661c) {
            ATCustomLoadListener aTCustomLoadListener = this.mLoadListener;
            if (aTCustomLoadListener != null) {
                aTCustomLoadListener.onAdCacheLoaded(new BaseAd[0]);
                return;
            }
            return;
        }
        if (this.mBiddingListener != null) {
            if (obj instanceof CJFullScreenVideo) {
                ecpm = ((CJFullScreenVideo) obj).getEcpm();
            } else if (obj instanceof CJInterstitial) {
                ecpm = ((CJInterstitial) obj).getEcpm();
            }
            if (ecpm <= 0) {
                this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                return;
            }
            LyATBiddingNotice lyATBiddingNotice = new LyATBiddingNotice(obj);
            this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", lyATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
        }
    }

    @Override // com.anythink.network.lingye.LyATInterstitial.AdListener
    public void onAdShown() {
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdShow();
        }
    }

    @Override // com.anythink.network.lingye.LyATInterstitial.AdListener
    public void onAdVideoEnd() {
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdVideoEnd();
        }
    }

    @Override // com.anythink.network.lingye.LyATInterstitial.AdListener
    public void onAdVideoStart() {
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdVideoStart();
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        try {
            Objects.toString(this.f19659a);
            LyATInterstitial lyATInterstitial = this.f19659a;
            if (lyATInterstitial == null || !lyATInterstitial.isReady()) {
                CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
                if (customInterstitialEventListener != null) {
                    customInterstitialEventListener.onInterstitialAdVideoError("", "lyATInterstitialAd is null or is not ready");
                }
            } else {
                this.f19659a.showAd(activity);
            }
        } catch (Throwable th) {
            CustomInterstitialEventListener customInterstitialEventListener2 = this.mImpressListener;
            if (customInterstitialEventListener2 != null) {
                customInterstitialEventListener2.onInterstitialAdVideoError("", "lyATInterstitialAd show exception:" + th.getMessage());
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19661c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16512a(Context context, Map<String, Object> map) {
        try {
            Thread.currentThread().getName();
            LyATInterstitialAd lyATInterstitialAd = new LyATInterstitialAd(this);
            this.f19659a = lyATInterstitialAd;
            lyATInterstitialAd.loadAd(context, this.f19660b, map);
        } catch (Throwable th) {
            notifyATLoadFail("", "lingye startLoadAd exception:" + th.getMessage());
        }
    }

    @Override // com.anythink.network.lingye.LyATInterstitial.AdListener
    public void onAdFailedToLoad(String str, String str2) {
        notifyATLoadFail(str, str2);
    }

    @Override // com.anythink.network.lingye.LyATInterstitial.AdListener
    public void onAdFailedToPLay(String str, String str2) {
        CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
        if (customInterstitialEventListener != null) {
            customInterstitialEventListener.onInterstitialAdVideoError(str, str2);
        }
    }
}
