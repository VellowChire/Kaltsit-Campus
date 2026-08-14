package com.anythink.network.lingye;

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
import com.anythink.network.lingye.LyATNativeAd;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class LyATAdapter extends CustomNativeAdapter {
    public static final String TAG = "LyATAdapter";

    /* JADX INFO: renamed from: a */
    private String f19616a;

    /* JADX INFO: renamed from: b */
    private String f19617b = "0";

    /* JADX INFO: renamed from: c */
    boolean f19618c = false;

    /* JADX INFO: renamed from: d */
    private LyATNativeAd f19619d;

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATAdapter$a */
    public class C5432a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19620a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19621b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19622c;

        public C5432a(Context context, Map map, Map map2) {
            this.f19620a = context;
            this.f19621b = map;
            this.f19622c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            LyATAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            LyATAdapter.this.m16487a(this.f19620a, this.f19621b, this.f19622c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.lingye.LyATAdapter$b */
    public class C5433b implements LyATNativeAd.AdListener {
        public C5433b() {
        }

        @Override // com.anythink.network.lingye.LyATNativeAd.AdListener
        public void onNativeAdFailToLoad(String str, String str2) {
            String str3 = LyATAdapter.TAG;
            LyATAdapter.this.notifyATLoadFail(str, str2);
        }

        @Override // com.anythink.network.lingye.LyATNativeAd.AdListener
        public void onNativeAdLoadSuccess(List<CustomNativeAd> list, Object obj, double d) {
            String str = LyATAdapter.TAG;
            Objects.toString(list);
            if (list == null || list.isEmpty()) {
                LyATAdapter.this.notifyATLoadFail("", "nativeAdDataList is null");
                return;
            }
            CustomNativeAd[] customNativeAdArr = (CustomNativeAd[]) list.toArray(new CustomNativeAd[list.size()]);
            LyATAdapter lyATAdapter = LyATAdapter.this;
            if (!lyATAdapter.f19618c) {
                if (((ATBaseAdInternalAdapter) lyATAdapter).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) LyATAdapter.this).mLoadListener.onAdCacheLoaded(customNativeAdArr);
                    return;
                }
                return;
            }
            ATBiddingListener aTBiddingListener = lyATAdapter.mBiddingListener;
            if (aTBiddingListener != null) {
                if (d <= 0.0d) {
                    aTBiddingListener.onC2SBidResult(ATBiddingResult.fail("error price: " + d));
                    return;
                }
                LyATBiddingNotice lyATBiddingNotice = new LyATBiddingNotice(obj);
                LyATAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(d, System.currentTimeMillis() + "", lyATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), customNativeAdArr[0]);
            }
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return LyATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        LyATNativeAd lyATNativeAd = this.f19619d;
        if (lyATNativeAd != null) {
            lyATNativeAd.destroy();
            this.f19619d = null;
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return LyATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19616a;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return LyATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.f19616a = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19617b = ATInitMediation.getStringFromMap(map, "unit_type", "0");
        if (TextUtils.isEmpty(this.f19616a) || context == null) {
            notifyATLoadFail("", "lingye: unit_id or context is empty");
        } else {
            LyATInitManager.getInstance().initSDK(context.getApplicationContext(), map, new C5432a(context, map, map2));
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19618c = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m16487a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        byte b;
        try {
            Thread.currentThread().getName();
            C5433b c5433b = new C5433b();
            String str = this.f19617b;
            int iHashCode = str.hashCode();
            if (iHashCode != 48) {
                b = (iHashCode == 49 && str.equals("1")) ? (byte) 1 : (byte) -1;
            } else if (str.equals("0")) {
                b = 0;
            }
            if (b == 0) {
                this.f19619d = new LyATNativeUnifiedAd(this.f19618c, c5433b);
            } else {
                if (b != 1) {
                    notifyATLoadFail("", "lingye not support this type");
                    return;
                }
                this.f19619d = new LyATNativeExpressAd(this.f19618c, c5433b);
            }
            this.f19619d.loadAd(context, this.f19616a, map, map2);
        } catch (Throwable th) {
            notifyATLoadFail("", "lingye startLoadAd exception:" + th.getMessage());
        }
    }
}
