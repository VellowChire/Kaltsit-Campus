package com.anythink.network.meishu;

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
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.MsAdSlot;
import com.meishu.sdk.core.p1175ad.splash.ISplashAd;
import com.meishu.sdk.core.p1175ad.splash.SplashAdEventListener;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;
import com.meishu.sdk.core.utils.AdErrorInfo;
import com.meishu.sdk.core.utils.ResultBean;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class MsATSplashAdapter extends CustomSplashAdapter {

    /* JADX INFO: renamed from: b */
    private SplashAdLoader f19767b;

    /* JADX INFO: renamed from: c */
    private ISplashAd f19768c;

    /* JADX INFO: renamed from: a */
    private final String f19766a = getClass().getSimpleName();

    /* JADX INFO: renamed from: d */
    private String f19769d = "";

    /* JADX INFO: renamed from: e */
    boolean f19770e = false;

    /* JADX INFO: renamed from: f */
    private String f19771f = "0";

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATSplashAdapter$a */
    public class C5466a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19772a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19773b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19774c;

        public C5466a(Context context, Map map, Map map2) {
            this.f19772a = context;
            this.f19773b = map;
            this.f19774c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            MsATSplashAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            MsATSplashAdapter.this.m16607a(this.f19772a, this.f19773b, this.f19774c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATSplashAdapter$b */
    public class C5467b implements SplashAdEventListener {
        public C5467b() {
        }

        @Override // com.meishu.sdk.core.p1175ad.IAdEventListener
        public void onAdError(AdErrorInfo adErrorInfo) {
            String unused = MsATSplashAdapter.this.f19766a;
            Objects.toString(adErrorInfo);
            MsATSplashAdapter.this.notifyATLoadFail(adErrorInfo.getCode() + "", adErrorInfo.getMessage());
        }

        @Override // com.meishu.sdk.core.p1175ad.splash.SplashAdEventListener
        public void onAdPresent(ISplashAd iSplashAd) {
        }

        @Override // com.meishu.sdk.core.p1175ad.splash.SplashAdEventListener
        public void onAdSkip(ISplashAd iSplashAd) {
            ((ATBaseAdInternalAdapter) MsATSplashAdapter.this).mDismissType = 2;
        }

        @Override // com.meishu.sdk.core.p1175ad.splash.SplashAdEventListener
        public void onAdTick(long j) {
        }

        @Override // com.meishu.sdk.core.p1175ad.splash.SplashAdEventListener
        public void onAdTimeOver(ISplashAd iSplashAd) {
            ((ATBaseAdInternalAdapter) MsATSplashAdapter.this).mDismissType = 3;
        }

        @Override // com.meishu.sdk.core.p1175ad.IAdEventListener
        public void onAdReady(ISplashAd iSplashAd) {
            ResultBean data;
            String unused = MsATSplashAdapter.this.f19766a;
            Objects.toString(iSplashAd);
            if (iSplashAd == null) {
                MsATSplashAdapter.this.notifyATLoadFail("", "ms: onAdReady rewardVideoAd is empty");
                return;
            }
            MsATSplashAdapter.this.f19768c = iSplashAd;
            MsATSplashAdapter msATSplashAdapter = MsATSplashAdapter.this;
            if (!msATSplashAdapter.f19770e) {
                if (((ATBaseAdInternalAdapter) msATSplashAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) MsATSplashAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (msATSplashAdapter.mBiddingListener != null) {
                try {
                    data = msATSplashAdapter.f19768c.getData();
                } catch (Exception unused2) {
                }
                double d = data != null ? Double.parseDouble(data.getEcpm()) : 0.0d;
                if (d <= 0.0d) {
                    MsATSplashAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + d));
                    return;
                }
                MsATBiddingNotice msATBiddingNotice = new MsATBiddingNotice(MsATSplashAdapter.this.f19768c);
                MsATSplashAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(d, System.currentTimeMillis() + "", msATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATSplashAdapter$c */
    public class C5468c implements InteractionListener {
        public C5468c() {
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClicked() {
            String unused = MsATSplashAdapter.this.f19766a;
            if (((CustomSplashAdapter) MsATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) MsATSplashAdapter.this).mImpressionListener.onSplashAdClicked();
            }
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClosed() {
            String unused = MsATSplashAdapter.this.f19766a;
            if (((CustomSplashAdapter) MsATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) MsATSplashAdapter.this).mImpressionListener.onSplashAdDismiss();
            }
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdExposure() {
            String unused = MsATSplashAdapter.this.f19766a;
            if (((CustomSplashAdapter) MsATSplashAdapter.this).mImpressionListener != null) {
                ((CustomSplashAdapter) MsATSplashAdapter.this).mImpressionListener.onSplashAdShow();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return MsATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        SplashAdLoader splashAdLoader = this.f19767b;
        if (splashAdLoader != null) {
            splashAdLoader.destroy();
            this.f19767b = null;
        }
        ISplashAd iSplashAd = this.f19768c;
        if (iSplashAd != null) {
            iSplashAd.setInteractionListener(null);
            this.f19768c = null;
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return MsATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19769d;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return MsATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        ISplashAd iSplashAd = this.f19768c;
        return iSplashAd != null && iSplashAd.isAdValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (!m16610a(map, map2)) {
            notifyATLoadFail("", "app_id or slot_id is empty!");
        } else if (!this.f19770e) {
            notifyATLoadFail("", "ms request must be bidding");
        } else {
            MsATInitManager.getInstance().initSDK(context, map, new C5466a(context.getApplicationContext(), map, map2));
        }
    }

    @Override // com.anythink.splashad.unitgroup.api.CustomSplashAdapter
    public void show(Activity activity, ViewGroup viewGroup) {
        try {
            Objects.toString(this.f19768c);
            ISplashAd iSplashAd = this.f19768c;
            if (iSplashAd == null || !iSplashAd.isAdValid()) {
                m16609a("SplashAd is null or is not ready");
            } else {
                this.f19768c.setInteractionListener(new C5468c());
                this.f19768c.showAd(viewGroup);
            }
        } catch (Throwable th) {
            m16609a(th.getMessage());
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19770e = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16607a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        try {
            try {
            } catch (Throwable th) {
                th.printStackTrace();
            }
            int i = map2.containsKey(ATAdConst.KEY.AD_WIDTH) ? Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString()) : 0;
            try {
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            int i2 = map2.containsKey(ATAdConst.KEY.AD_HEIGHT) ? Integer.parseInt(map2.get(ATAdConst.KEY.AD_HEIGHT).toString()) : 0;
            if (i <= 0) {
                i = context.getResources().getDisplayMetrics().widthPixels;
            }
            if (i2 <= 0) {
                i2 = context.getResources().getDisplayMetrics().heightPixels;
            }
            Thread.currentThread().getName();
            if (AdSdk.adConfig() != null) {
                AdSdk.adConfig().setSplashClickToClosed(this.f19771f.equals("1"));
            }
            SplashAdLoader splashAdLoader = new SplashAdLoader(context, new MsAdSlot.Builder().setPid(this.f19769d).setFetchCount(1).setWidth(i).setHeight(i2).setChannel(MsATInitManager.CHANNEL).setIsHideSkipBtn(false).build(), new C5467b(), this.mFetchAdTimeout);
            this.f19767b = splashAdLoader;
            splashAdLoader.loadAd();
        } catch (Throwable th3) {
            notifyATLoadFail("", th3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16609a(String str) {
        this.mDismissType = 99;
        CustomSplashEventListener customSplashEventListener = this.mImpressionListener;
        if (customSplashEventListener != null) {
            customSplashEventListener.onSplashAdShowFail(ErrorCode.getErrorCode(ErrorCode.adShowError, "", str));
            this.mImpressionListener.onSplashAdDismiss();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m16610a(Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19769d = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19771f = ATInitMediation.getStringFromMap(map, "click_close", "0");
        return (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(this.f19769d)) ? false : true;
    }
}
