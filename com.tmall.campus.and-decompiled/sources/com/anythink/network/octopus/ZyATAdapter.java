package com.anythink.network.octopus;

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
import com.anythink.network.octopus.ZyATNativeAd;
import com.octopus.p1218ad.IBidding;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATAdapter extends CustomNativeAdapter {
    public static final String TAG = "ZyATAdapter";

    /* JADX INFO: renamed from: a */
    private String f19840a;

    /* JADX INFO: renamed from: b */
    private String f19841b = "0";

    /* JADX INFO: renamed from: c */
    boolean f19842c = false;

    /* JADX INFO: renamed from: d */
    private ZyATNativeAd f19843d;

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATAdapter$a */
    public class C5480a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19844a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19845b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19846c;

        public C5480a(Context context, Map map, Map map2) {
            this.f19844a = context;
            this.f19845b = map;
            this.f19846c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            ZyATAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            ZyATAdapter.this.m16681a(this.f19844a, this.f19845b, this.f19846c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATAdapter$b */
    public class C5481b implements ZyATNativeAd.AdListener {
        public C5481b() {
        }

        @Override // com.anythink.network.octopus.ZyATNativeAd.AdListener
        public void onNativeAdFailToLoad(String str, String str2) {
            String str3 = ZyATAdapter.TAG;
            ZyATAdapter.this.notifyATLoadFail(str, str2);
        }

        @Override // com.anythink.network.octopus.ZyATNativeAd.AdListener
        public void onNativeAdLoadSuccess(List<CustomNativeAd> list, IBidding iBidding, double d) {
            String str = ZyATAdapter.TAG;
            Objects.toString(list);
            if (list == null || list.isEmpty()) {
                ZyATAdapter.this.notifyATLoadFail("", "nativeAdDataList is null");
                return;
            }
            CustomNativeAd[] customNativeAdArr = (CustomNativeAd[]) list.toArray(new CustomNativeAd[list.size()]);
            ZyATAdapter zyATAdapter = ZyATAdapter.this;
            if (!zyATAdapter.f19842c) {
                if (((ATBaseAdInternalAdapter) zyATAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) ZyATAdapter.this).mLoadListener.onAdCacheLoaded(customNativeAdArr);
                    return;
                }
                return;
            }
            ATBiddingListener aTBiddingListener = zyATAdapter.mBiddingListener;
            if (aTBiddingListener != null) {
                if (d <= 0.0d) {
                    aTBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + d));
                    return;
                }
                ZyATBiddingNotice zyATBiddingNotice = new ZyATBiddingNotice(iBidding);
                ZyATAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(d, System.currentTimeMillis() + "", zyATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), customNativeAdArr[0]);
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return ZyATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        ZyATNativeAd zyATNativeAd = this.f19843d;
        if (zyATNativeAd != null) {
            zyATNativeAd.destroy();
            this.f19843d = null;
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return ZyATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19840a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return ZyATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19840a = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19841b = ATInitMediation.getStringFromMap(map, "unit_type", "0");
        if (TextUtils.isEmpty(this.f19840a) || context == null) {
            notifyATLoadFail("", "octopus: unit_id or context is empty");
        } else {
            ZyATInitManager.getInstance().initSDK(context.getApplicationContext(), map, new C5480a(context, map, map2));
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19842c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m16681a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        byte b;
        try {
            Thread.currentThread().getName();
            C5481b c5481b = new C5481b();
            String str = this.f19841b;
            int iHashCode = str.hashCode();
            if (iHashCode != 48) {
                if (iHashCode != 49) {
                    b = (iHashCode == 51 && str.equals("3")) ? (byte) 2 : (byte) -1;
                } else if (str.equals("1")) {
                    b = 1;
                }
            } else if (str.equals("0")) {
                b = 0;
            }
            if (b == 0) {
                this.f19843d = new ZyATNativeFeedAd(this.f19842c, false, c5481b);
            } else if (b == 1) {
                this.f19843d = new ZyATNativeFeedAd(this.f19842c, true, c5481b);
            } else {
                if (b != 2) {
                    notifyATLoadFail("", "octopus not support this type");
                    return;
                }
                this.f19843d = new ZyATNativeExpressAd(this.f19842c, c5481b);
            }
            this.f19843d.loadAd(context, this.f19840a, map, map2);
        } catch (Throwable th) {
            notifyATLoadFail("", "octopus startLoadAd exception:" + th.getMessage());
        }
    }
}
