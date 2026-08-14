package com.anythink.network.meishu;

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
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.MsAdSlot;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdEventListener;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdLoader;
import com.meishu.sdk.core.utils.AdErrorInfo;
import com.meishu.sdk.core.utils.ResultBean;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class MsATInterstitialAdapter extends CustomInterstitialAdapter {
    public static final String TAG = "MsATInterstitialAdapter";

    /* JADX INFO: renamed from: a */
    private InterstitialAdLoader f19745a;

    /* JADX INFO: renamed from: b */
    private InterstitialAd f19746b;

    /* JADX INFO: renamed from: c */
    private String f19747c;

    /* JADX INFO: renamed from: d */
    boolean f19748d = false;

    /* JADX INFO: renamed from: e */
    private String f19749e = "0";

    /* JADX INFO: renamed from: f */
    private String f19750f = "0";

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATInterstitialAdapter$a */
    public class C5460a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19751a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19752b;

        public C5460a(Context context, Map map) {
            this.f19751a = context;
            this.f19752b = map;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            MsATInterstitialAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            MsATInterstitialAdapter.this.m16576a(this.f19751a, (Map<String, Object>) this.f19752b);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATInterstitialAdapter$b */
    public class C5461b implements InterstitialAdEventListener {
        public C5461b() {
        }

        @Override // com.meishu.sdk.core.p1175ad.IAdEventListener
        public void onAdError(AdErrorInfo adErrorInfo) {
            String str = MsATInterstitialAdapter.TAG;
            Objects.toString(adErrorInfo);
            MsATInterstitialAdapter.this.notifyATLoadFail(String.valueOf(adErrorInfo.getCode()), adErrorInfo.getMessage());
        }

        @Override // com.meishu.sdk.core.p1175ad.IAdEventListener
        public void onAdReady(InterstitialAd interstitialAd) {
            ResultBean data;
            String str = MsATInterstitialAdapter.TAG;
            Objects.toString(interstitialAd);
            if (interstitialAd == null) {
                MsATInterstitialAdapter.this.notifyATLoadFail("", "ms: onAdReady rewardVideoAd is empty");
                return;
            }
            MsATInterstitialAdapter.this.f19746b = interstitialAd;
            MsATInterstitialAdapter msATInterstitialAdapter = MsATInterstitialAdapter.this;
            if (!msATInterstitialAdapter.f19748d) {
                if (((ATBaseAdInternalAdapter) msATInterstitialAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) MsATInterstitialAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (msATInterstitialAdapter.mBiddingListener != null) {
                try {
                    data = msATInterstitialAdapter.f19746b.getData();
                } catch (Exception unused) {
                }
                double d = data != null ? Double.parseDouble(data.getEcpm()) : 0.0d;
                String str2 = MsATInterstitialAdapter.TAG;
                if (d <= 0.0d) {
                    MsATInterstitialAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + d));
                    return;
                }
                MsATBiddingNotice msATBiddingNotice = new MsATBiddingNotice(MsATInterstitialAdapter.this.f19746b);
                MsATInterstitialAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(d, System.currentTimeMillis() + "", msATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATInterstitialAdapter$c */
    public class C5462c implements InteractionListener {
        public C5462c() {
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClicked() {
            String str = MsATInterstitialAdapter.TAG;
            if (((CustomInterstitialAdapter) MsATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) MsATInterstitialAdapter.this).mImpressListener.onInterstitialAdClicked();
            }
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClosed() {
            String str = MsATInterstitialAdapter.TAG;
            if (((CustomInterstitialAdapter) MsATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) MsATInterstitialAdapter.this).mImpressListener.onInterstitialAdClose();
            }
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdExposure() {
            String str = MsATInterstitialAdapter.TAG;
            if (((CustomInterstitialAdapter) MsATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) MsATInterstitialAdapter.this).mImpressListener.onInterstitialAdVideoStart();
            }
            if (((CustomInterstitialAdapter) MsATInterstitialAdapter.this).mImpressListener != null) {
                ((CustomInterstitialAdapter) MsATInterstitialAdapter.this).mImpressListener.onInterstitialAdShow();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return MsATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        InterstitialAdLoader interstitialAdLoader = this.f19745a;
        if (interstitialAdLoader != null) {
            interstitialAdLoader.destroy();
            this.f19745a = null;
        }
        InterstitialAd interstitialAd = this.f19746b;
        if (interstitialAd != null) {
            interstitialAd.setInteractionListener(null);
            this.f19746b = null;
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(4, MsATSplashAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return MsATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19747c;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return MsATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        InterstitialAd interstitialAd = this.f19746b;
        return interstitialAd != null && interstitialAd.isAdValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19747c = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19749e = ATInitMediation.getStringFromMap(map, "unit_type", "0");
        this.f19750f = ATInitMediation.getStringFromMap(map, "click_close", "0");
        if (TextUtils.isEmpty(this.f19747c) || context == null) {
            notifyATLoadFail("", "ms: unit_id or context is empty");
        } else if (this.f19748d) {
            MsATInitManager.getInstance().initSDK(context, map, new C5460a(context, map));
        } else {
            notifyATLoadFail("", "ms request must be bidding");
        }
    }

    @Override // com.anythink.interstitial.unitgroup.api.CustomInterstitialAdapter
    public void show(Activity activity) {
        try {
            Objects.toString(this.f19746b);
            InterstitialAd interstitialAd = this.f19746b;
            if (interstitialAd == null || !interstitialAd.isAdValid()) {
                CustomInterstitialEventListener customInterstitialEventListener = this.mImpressListener;
                if (customInterstitialEventListener != null) {
                    customInterstitialEventListener.onInterstitialAdVideoError("", "interstitialAd is null or is not ready");
                }
            } else {
                this.f19746b.setInteractionListener(new C5462c());
                this.f19746b.showAd(activity);
            }
        } catch (Throwable th) {
            CustomInterstitialEventListener customInterstitialEventListener2 = this.mImpressListener;
            if (customInterstitialEventListener2 != null) {
                customInterstitialEventListener2.onInterstitialAdVideoError("", "interstitialAd show exception:" + th.getMessage());
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19748d = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16576a(Context context, Map<String, Object> map) {
        try {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                notifyATLoadFail("", "context is not activity");
                return;
            }
            Thread.currentThread().getName();
            if (!this.f19749e.equals("0")) {
                notifyATLoadFail("", "this version only support InterstitialAd");
                return;
            }
            InterstitialAdLoader interstitialAdLoader = new InterstitialAdLoader(activity, new MsAdSlot.Builder().setPid(this.f19747c).setIsClickToClose(this.f19750f.equals("1")).setChannel(MsATInitManager.CHANNEL).build(), new C5461b());
            this.f19745a = interstitialAdLoader;
            interstitialAdLoader.loadAd();
        } catch (Throwable th) {
            notifyATLoadFail("", "ms startLoadAd exception:" + th.getMessage());
        }
    }
}
