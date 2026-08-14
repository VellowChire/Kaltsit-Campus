package com.anythink.network.beizi;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.anythink.nativead.unitgroup.api.CustomNativeAdapter;
import com.anythink.network.beizi.BzATNativeAd;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class BzATAdapter extends CustomNativeAdapter {
    public static final String TAG = "BzATAdapter";

    /* JADX INFO: renamed from: a */
    private String f19238a;

    /* JADX INFO: renamed from: d */
    private BzATNativeAd f19241d;

    /* JADX INFO: renamed from: b */
    private String f19239b = "0";

    /* JADX INFO: renamed from: c */
    boolean f19240c = false;

    /* JADX INFO: renamed from: e */
    private int f19242e = 1;

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATAdapter$a */
    public class C5361a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19243a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19244b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19245c;

        public C5361a(Context context, Map map, Map map2) {
            this.f19243a = context;
            this.f19244b = map;
            this.f19245c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            BzATAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            BzATAdapter.this.m16125a(this.f19243a, this.f19244b, this.f19245c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.beizi.BzATAdapter$b */
    public class C5362b implements BzATNativeAd.AdListener {
        public C5362b() {
        }

        @Override // com.anythink.network.beizi.BzATNativeAd.AdListener
        public void onNativeAdFailToLoad(String str, String str2) {
            String str3 = BzATAdapter.TAG;
            BzATAdapter.this.notifyATLoadFail(str, str2);
        }

        @Override // com.anythink.network.beizi.BzATNativeAd.AdListener
        public void onNativeAdLoadSuccess(List<CustomNativeAd> list, Object obj, double d) {
            String str = BzATAdapter.TAG;
            Objects.toString(list);
            if (list == null || list.isEmpty()) {
                BzATAdapter.this.notifyATLoadFail("", "nativeAdDataList is null");
                return;
            }
            CustomNativeAd[] customNativeAdArr = (CustomNativeAd[]) list.toArray(new CustomNativeAd[list.size()]);
            BzATAdapter bzATAdapter = BzATAdapter.this;
            if (!bzATAdapter.f19240c) {
                if (((ATBaseAdInternalAdapter) bzATAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) BzATAdapter.this).mLoadListener.onAdCacheLoaded(customNativeAdArr);
                    return;
                }
                return;
            }
            ATBiddingListener aTBiddingListener = bzATAdapter.mBiddingListener;
            if (aTBiddingListener != null) {
                if (d <= 0.0d) {
                    aTBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + d));
                    return;
                }
                BzATBiddingNotice bzATBiddingNotice = new BzATBiddingNotice(obj);
                BzATAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(d, System.currentTimeMillis() + "", bzATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), customNativeAdArr[0]);
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return BzATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        BzATNativeAd bzATNativeAd = this.f19241d;
        if (bzATNativeAd != null) {
            bzATNativeAd.destroy();
            this.f19241d = null;
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return BzATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19238a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return BzATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19238a = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19239b = ATInitMediation.getStringFromMap(map, "unit_type", "0");
        this.f19242e = ATInitMediation.getIntFromMap(map, "template_type", 1);
        if (TextUtils.isEmpty(this.f19238a) || context == null) {
            notifyATLoadFail("", "beizi: unit_id or context is empty");
        } else {
            BzATInitManager.getInstance().initSDK(context.getApplicationContext(), map, new C5361a(context, map, map2));
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19240c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16125a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        try {
            Thread.currentThread().getName();
            C5362b c5362b = new C5362b();
            if (this.f19239b.equals("0")) {
                this.f19241d = new BzATNativeUnifiedAd(this.f19240c, c5362b, 5000);
            } else if (this.f19239b.equals("1")) {
                this.f19241d = new BzATNativeExpressAd(this.f19240c, c5362b, this.f19242e, 5000);
            } else {
                notifyATLoadFail("", "beizi not support this type");
                return;
            }
            this.f19241d.loadAd(context, this.f19238a, map, map2);
        } catch (Throwable th) {
            notifyATLoadFail("", "beizi startLoadAd exception:" + th.getMessage());
        }
    }
}
