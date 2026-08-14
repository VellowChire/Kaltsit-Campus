package com.anythink.network.lingye;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.anythink.banner.unitgroup.api.CustomBannerAdapter;
import com.anythink.banner.unitgroup.api.CustomBannerEventListener;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import java.util.Map;
import p007cj.mobile.CJBanner;
import p007cj.mobile.listener.CJBannerListener;

/* JADX INFO: loaded from: classes2.dex */
public class LyATBannerAdapter extends CustomBannerAdapter {
    public static final String TAG = "LyATBannerAdapter";

    /* JADX INFO: renamed from: a */
    private String f19625a;

    /* JADX INFO: renamed from: b */
    private CJBanner f19626b;

    /* JADX INFO: renamed from: c */
    private FrameLayout f19627c;

    /* JADX INFO: renamed from: d */
    boolean f19628d = false;

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATBannerAdapter$a */
    public class C5434a implements CJBannerListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19629a;

        public C5434a(Context context) {
            this.f19629a = context;
        }

        @Override // p007cj.mobile.listener.CJBannerListener
        public void onClick() {
            String str = LyATBannerAdapter.TAG;
            CustomBannerEventListener customBannerEventListener = LyATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClicked();
            }
        }

        @Override // p007cj.mobile.listener.CJBannerListener
        public void onClose() {
            String str = LyATBannerAdapter.TAG;
            CustomBannerEventListener customBannerEventListener = LyATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClose();
            }
        }

        @Override // p007cj.mobile.listener.CJBannerListener
        public void onError(String str, String str2) {
            String str3 = LyATBannerAdapter.TAG;
            LyATBannerAdapter.this.notifyATLoadFail(str, str2);
        }

        @Override // p007cj.mobile.listener.CJBannerListener
        public void onLoad() {
            String str = LyATBannerAdapter.TAG;
            LyATBannerAdapter.this.m16491a(this.f19629a);
            LyATBannerAdapter lyATBannerAdapter = LyATBannerAdapter.this;
            if (!lyATBannerAdapter.f19628d) {
                if (((ATBaseAdInternalAdapter) lyATBannerAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LyATBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
                    return;
                }
                return;
            }
            if (lyATBannerAdapter.mBiddingListener != null) {
                int ecpm = lyATBannerAdapter.f19626b.getEcpm();
                if (ecpm <= 0) {
                    LyATBannerAdapter.this.mBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + ecpm));
                    return;
                }
                LyATBiddingNotice lyATBiddingNotice = new LyATBiddingNotice(LyATBannerAdapter.this.f19626b);
                LyATBannerAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", lyATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), null);
            }
        }

        @Override // p007cj.mobile.listener.CJBannerListener
        public void onShow() {
            String str = LyATBannerAdapter.TAG;
            CustomBannerEventListener customBannerEventListener = LyATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdShow();
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return LyATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        CJBanner cJBanner = this.f19626b;
        if (cJBanner != null) {
            cJBanner.destroy();
            this.f19626b = null;
        }
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        return this.f19627c;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return LyATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19625a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return LyATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        CJBanner cJBanner = this.f19626b;
        return cJBanner != null && cJBanner.isValid();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19625a = ATInitMediation.getStringFromMap(map, "unit_id");
        notifyATLoadFail("", "not support LingYe banner");
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19628d = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m16492a(Context context, Map<String, Object> map) {
        int i;
        int i2;
        try {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                notifyATLoadFail("", "context is not activity");
                return;
            }
            int i3 = context.getResources().getDisplayMetrics().widthPixels;
            try {
                if (map.containsKey(ATAdConst.KEY.AD_WIDTH)) {
                    i3 = Integer.parseInt(map.get(ATAdConst.KEY.AD_WIDTH).toString());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (map.containsKey(ATAdConst.KEY.AD_HEIGHT)) {
                i2 = Integer.parseInt(map.get(ATAdConst.KEY.AD_HEIGHT).toString());
                i = i3;
            } else {
                i = i3;
                i2 = 0;
            }
            Thread.currentThread().getName();
            CJBanner cJBanner = new CJBanner();
            this.f19626b = cJBanner;
            cJBanner.loadAd(activity, this.f19625a, i, i2, new C5434a(context));
        } catch (Throwable th) {
            notifyATLoadFail("", "lingye startLoadAd exception:" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16491a(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.f19627c = frameLayout;
        CJBanner cJBanner = this.f19626b;
        if (cJBanner != null) {
            cJBanner.showAd(frameLayout);
        }
    }
}
