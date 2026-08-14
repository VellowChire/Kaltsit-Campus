package com.anythink.network.octopus;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.anythink.banner.unitgroup.api.CustomBannerAdapter;
import com.anythink.banner.unitgroup.api.CustomBannerEventListener;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.octopus.p1218ad.BannerAd;
import com.octopus.p1218ad.BannerAdListener;
import com.octopus.p1218ad.NativeAdResponse;
import com.octopus.p1218ad.internal.nativead.NativeAdEventListener;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATBannerAdapter extends CustomBannerAdapter {
    public static final String TAG = "ZyATBannerAdapter";

    /* JADX INFO: renamed from: a */
    private String f19849a;

    /* JADX INFO: renamed from: b */
    boolean f19850b = false;

    /* JADX INFO: renamed from: c */
    private BannerAd f19851c;

    /* JADX INFO: renamed from: d */
    private View f19852d;

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATBannerAdapter$a */
    public class C5482a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19853a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19854b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19855c;

        public C5482a(Context context, Map map, Map map2) {
            this.f19853a = context;
            this.f19854b = map;
            this.f19855c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            ZyATBannerAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            ZyATBannerAdapter.this.m16686a(this.f19853a, this.f19854b, this.f19855c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATBannerAdapter$b */
    public class C5483b implements BannerAdListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f19857a;

        public C5483b(int i) {
            this.f19857a = i;
        }

        @Override // com.octopus.p1218ad.NativeAdListener
        public void onAdFailed(int i) {
            String str = ZyATBannerAdapter.TAG;
            ZyATBannerAdapter.this.notifyATLoadFail(String.valueOf(i), "i:" + i);
        }

        @Override // com.octopus.p1218ad.NativeAdListener
        public void onAdLoaded(NativeAdResponse nativeAdResponse) {
            String str = ZyATBannerAdapter.TAG;
            Objects.toString(nativeAdResponse);
            Objects.toString(ZyATBannerAdapter.this.f19851c);
            if (nativeAdResponse == null || ZyATBannerAdapter.this.f19851c == null) {
                ZyATBannerAdapter.this.notifyATLoadFail("", "mBannerAd is null");
                return;
            }
            nativeAdResponse.setAdWidth(this.f19857a);
            ZyATBannerAdapter.this.m16689a(nativeAdResponse);
            ZyATBannerAdapter.this.f19852d = nativeAdResponse.getNativeView();
            if (ZyATBannerAdapter.this.f19852d == null) {
                ZyATBannerAdapter.this.notifyATLoadFail("", "mBannerView is null");
                return;
            }
            ZyATBannerAdapter zyATBannerAdapter = ZyATBannerAdapter.this;
            if (!zyATBannerAdapter.f19850b) {
                if (((ATBaseAdInternalAdapter) zyATBannerAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) ZyATBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (zyATBannerAdapter.mBiddingListener != null) {
                ZyATBannerAdapter.this.f19851c.getPrice();
                int price = ZyATBannerAdapter.this.f19851c.getPrice();
                if (price <= 0) {
                    ZyATBannerAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + price));
                    return;
                }
                ZyATBiddingNotice zyATBiddingNotice = new ZyATBiddingNotice(ZyATBannerAdapter.this.f19851c);
                ZyATBannerAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(price, System.currentTimeMillis() + "", zyATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATBannerAdapter$c */
    public class C5484c implements NativeAdEventListener {
        public C5484c() {
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onADExposed() {
            String str = ZyATBannerAdapter.TAG;
            CustomBannerEventListener customBannerEventListener = ZyATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdShow();
            }
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onAdClick() {
            String str = ZyATBannerAdapter.TAG;
            CustomBannerEventListener customBannerEventListener = ZyATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClicked();
            }
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onAdClose() {
            String str = ZyATBannerAdapter.TAG;
            CustomBannerEventListener customBannerEventListener = ZyATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClose();
            }
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onAdRenderFailed(int i) {
            String str = ZyATBannerAdapter.TAG;
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return ZyATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        BannerAd bannerAd = this.f19851c;
        if (bannerAd != null) {
            bannerAd.destroy();
            this.f19851c = null;
        }
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        return this.f19852d;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return ZyATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19849a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return ZyATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        BannerAd bannerAd = this.f19851c;
        return (bannerAd == null || !bannerAd.isValid() || this.f19852d == null) ? false : true;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19849a = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap) || context == null) {
            notifyATLoadFail("", "octopus: unit_id or context is empty");
        } else {
            Context applicationContext = context.getApplicationContext();
            ZyATInitManager.getInstance().initSDK(applicationContext, map, new C5482a(applicationContext, map, map2));
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19850b = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16686a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        try {
            int i = context.getResources().getDisplayMetrics().widthPixels;
            try {
                if (map2.containsKey(ATAdConst.KEY.AD_WIDTH)) {
                    i = Integer.parseInt(map2.get(ATAdConst.KEY.AD_WIDTH).toString());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            Thread.currentThread().getName();
            BannerAd bannerAd = new BannerAd(context, this.f19849a, new C5483b(i));
            this.f19851c = bannerAd;
            bannerAd.openAdInNativeBrowser(true);
            this.f19851c.loadAd();
        } catch (Throwable th) {
            notifyATLoadFail("", "octopus startLoadAd exception:" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16689a(NativeAdResponse nativeAdResponse) {
        if (nativeAdResponse != null) {
            nativeAdResponse.setNativeAdEventListener(new C5484c());
        }
    }
}
