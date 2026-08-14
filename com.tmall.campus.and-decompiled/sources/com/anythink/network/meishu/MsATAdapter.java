package com.anythink.network.meishu;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.anythink.nativead.unitgroup.api.CustomNativeAdapter;
import com.anythink.network.meishu.MsNativeAd;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class MsATAdapter extends CustomNativeAdapter {
    public static final String TAG = "MsATAdapter";

    /* JADX INFO: renamed from: a */
    private String f19694a;

    /* JADX INFO: renamed from: b */
    MsNativeAd f19695b;

    /* JADX INFO: renamed from: c */
    String f19696c = "0";

    /* JADX INFO: renamed from: d */
    boolean f19697d = false;

    /* JADX INFO: renamed from: e */
    private int f19698e = 0;

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATAdapter$a */
    public class C5448a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19699a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19700b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19701c;

        public C5448a(Context context, Map map, Map map2) {
            this.f19699a = context;
            this.f19700b = map;
            this.f19701c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            MsATAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            MsATAdapter.this.m16554a(this.f19699a, this.f19700b, this.f19701c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATAdapter$b */
    public class C5449b implements MsNativeAd.AdListener {
        public C5449b() {
        }

        @Override // com.anythink.network.meishu.MsNativeAd.AdListener
        public void onNativeAdFailToLoad(String str, String str2) {
            String str3 = MsATAdapter.TAG;
            MsATAdapter.this.notifyATLoadFail(str, str2);
        }

        @Override // com.anythink.network.meishu.MsNativeAd.AdListener
        public void onNativeAdLoadSuccess(List<CustomNativeAd> list, Object obj, double d) {
            String str = MsATAdapter.TAG;
            Objects.toString(list);
            CustomNativeAd[] customNativeAdArr = (CustomNativeAd[]) list.toArray(new CustomNativeAd[list.size()]);
            MsATAdapter msATAdapter = MsATAdapter.this;
            if (!msATAdapter.f19697d) {
                if (((ATBaseAdInternalAdapter) msATAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) MsATAdapter.this).mLoadListener.onAdCacheLoaded(customNativeAdArr);
                    return;
                }
                return;
            }
            ATBiddingListener aTBiddingListener = msATAdapter.mBiddingListener;
            if (aTBiddingListener != null) {
                if (d <= 0.0d) {
                    aTBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + d));
                    return;
                }
                MsATBiddingNotice msATBiddingNotice = new MsATBiddingNotice(obj);
                MsATAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(d, System.currentTimeMillis() + "", msATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), customNativeAdArr[0]);
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return MsATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        MsNativeAd msNativeAd = this.f19695b;
        if (msNativeAd != null) {
            msNativeAd.destroy();
            this.f19695b = null;
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return MsATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19694a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return MsATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19694a = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19696c = ATInitMediation.getStringFromMap(map, "unit_type", "0");
        this.f19698e = ATInitMediation.getIntFromMap(map, "video_muted", 0);
        Boolean bool = ATSDKGlobalSetting.isGlobalMute;
        if (bool != null) {
            this.f19698e = bool.booleanValue() ? 1 : 0;
        }
        if (TextUtils.isEmpty(this.f19694a) || context == null) {
            notifyATLoadFail("", "ms: unit_id or context is empty");
        } else if (!this.f19697d) {
            notifyATLoadFail("", "ms request must be bidding");
        } else {
            MsATInitManager.getInstance().initSDK(context.getApplicationContext(), map, new C5448a(context, map, map2));
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19697d = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16554a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        try {
            Thread.currentThread().getName();
            C5449b c5449b = new C5449b();
            if (!this.f19696c.equals("0")) {
                notifyATLoadFail("", "ms native only support native");
                return;
            }
            MsNativeExpressAd msNativeExpressAd = new MsNativeExpressAd(this.f19697d, this.mRequestNum, this.f19698e, c5449b);
            this.f19695b = msNativeExpressAd;
            msNativeExpressAd.loadAd(context, this.f19694a, map, map2);
        } catch (Throwable th) {
            notifyATLoadFail("", "ms startLoadAd exception:" + th.getMessage());
        }
    }
}
