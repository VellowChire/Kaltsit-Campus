package com.anythink.network.meishu;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.anythink.banner.unitgroup.api.CustomBannerAdapter;
import com.anythink.banner.unitgroup.api.CustomBannerEventListener;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.MsAdSlot;
import com.meishu.sdk.core.p1175ad.banner.BannerAdEventListener;
import com.meishu.sdk.core.p1175ad.banner.BannerAdLoader;
import com.meishu.sdk.core.p1175ad.banner.IBannerAd;
import com.meishu.sdk.core.utils.AdErrorInfo;
import com.meishu.sdk.core.utils.ResultBean;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class MsATBannerAdapter extends CustomBannerAdapter {
    public static final String TAG = "MsATBannerAdapter";

    /* JADX INFO: renamed from: a */
    private String f19704a;

    /* JADX INFO: renamed from: b */
    private IBannerAd f19705b;

    /* JADX INFO: renamed from: c */
    private BannerAdLoader f19706c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f19707d;

    /* JADX INFO: renamed from: e */
    boolean f19708e = false;

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATBannerAdapter$a */
    public class C5450a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19709a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19710b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19711c;

        /* JADX INFO: renamed from: com.anythink.network.meishu.MsATBannerAdapter$a$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C5450a c5450a = C5450a.this;
                MsATBannerAdapter.this.m16560a(c5450a.f19709a, c5450a.f19710b, c5450a.f19711c);
            }
        }

        public C5450a(Context context, Map map, Map map2) {
            this.f19709a = context;
            this.f19710b = map;
            this.f19711c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            MsATBannerAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            MsATBannerAdapter.this.postOnMainThread(new a());
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATBannerAdapter$b */
    public class C5451b implements BannerAdEventListener {
        public C5451b() {
        }

        @Override // com.meishu.sdk.core.p1175ad.IAdEventListener
        public void onAdError(AdErrorInfo adErrorInfo) {
            String str = MsATBannerAdapter.TAG;
            Objects.toString(adErrorInfo);
            MsATBannerAdapter.this.notifyATLoadFail(String.valueOf(adErrorInfo.getCode()), adErrorInfo.getMessage());
        }

        @Override // com.meishu.sdk.core.p1175ad.IAdEventListener
        public void onAdReady(IBannerAd iBannerAd) {
            ResultBean data;
            String str = MsATBannerAdapter.TAG;
            Objects.toString(iBannerAd);
            if (iBannerAd == null) {
                MsATBannerAdapter.this.notifyATLoadFail("", "ms: onAdReady rewardVideoAd is empty");
                return;
            }
            MsATBannerAdapter.this.f19705b = iBannerAd;
            MsATBannerAdapter.this.m16559a();
            MsATBannerAdapter msATBannerAdapter = MsATBannerAdapter.this;
            if (!msATBannerAdapter.f19708e) {
                if (((ATBaseAdInternalAdapter) msATBannerAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) MsATBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (msATBannerAdapter.mBiddingListener != null) {
                try {
                    data = msATBannerAdapter.f19705b.getData();
                } catch (Exception unused) {
                }
                double d = data != null ? Double.parseDouble(data.getEcpm()) : 0.0d;
                String str2 = MsATBannerAdapter.TAG;
                if (d <= 0.0d) {
                    MsATBannerAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + d));
                    return;
                }
                MsATBiddingNotice msATBiddingNotice = new MsATBiddingNotice(MsATBannerAdapter.this.f19705b);
                MsATBannerAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(d, System.currentTimeMillis() + "", msATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATBannerAdapter$c */
    public class C5452c implements InteractionListener {
        public C5452c() {
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClicked() {
            String str = MsATBannerAdapter.TAG;
            CustomBannerEventListener customBannerEventListener = MsATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClicked();
            }
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClosed() {
            String str = MsATBannerAdapter.TAG;
            CustomBannerEventListener customBannerEventListener = MsATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClose();
            }
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdExposure() {
            String str = MsATBannerAdapter.TAG;
            CustomBannerEventListener customBannerEventListener = MsATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdShow();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return MsATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        BannerAdLoader bannerAdLoader = this.f19706c;
        if (bannerAdLoader != null) {
            bannerAdLoader.destroy();
            this.f19706c = null;
        }
        IBannerAd iBannerAd = this.f19705b;
        if (iBannerAd != null) {
            iBannerAd.setInteractionListener(null);
            this.f19705b = null;
        }
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        return this.f19707d;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return MsATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19704a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return MsATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        IBannerAd iBannerAd = this.f19705b;
        return iBannerAd != null && iBannerAd.isAdValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19704a = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap) || context == null) {
            notifyATLoadFail("", "ms: unit_id or context is empty");
        } else if (this.f19708e) {
            MsATInitManager.getInstance().initSDK(context, map, new C5450a(context, map, map2));
        } else {
            notifyATLoadFail("", "ms request must be bidding");
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19708e = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16560a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        int i = -2;
        try {
            try {
                i = map2.containsKey(ATAdConst.KEY.AD_WIDTH) ? Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString()) : -1;
                if (map2.containsKey(ATAdConst.KEY.AD_HEIGHT)) {
                    i = Integer.parseInt(map2.get(ATAdConst.KEY.AD_HEIGHT).toString());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                notifyATLoadFail("", "context is not activity");
                return;
            }
            Thread.currentThread().getName();
            MsAdSlot msAdSlotBuild = new MsAdSlot.Builder().setPid(this.f19704a).setChannel(MsATInitManager.CHANNEL).build();
            FrameLayout frameLayout = new FrameLayout(context);
            this.f19707d = frameLayout;
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(i, i));
            BannerAdLoader bannerAdLoader = new BannerAdLoader(activity, msAdSlotBuild, new C5451b());
            this.f19706c = bannerAdLoader;
            bannerAdLoader.loadAd();
        } catch (Throwable th) {
            notifyATLoadFail("", "ms startLoadAd exception:" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16559a() {
        IBannerAd iBannerAd = this.f19705b;
        if (iBannerAd != null) {
            iBannerAd.setCloseButtonVisible(true);
            this.f19705b.setWidthAndHeight(this.f19707d.getMeasuredWidth(), this.f19707d.getMeasuredHeight());
            this.f19705b.setInteractionListener(new C5452c());
            this.f19705b.showAd(this.f19707d);
        }
    }
}
