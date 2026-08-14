package com.anythink.network.baidu;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingListenerExt;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATCustomLoadListenerExt;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.common.C4813k;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.anythink.nativead.unitgroup.api.CustomNativeAdapter;
import com.anythink.network.baidu.BaiduATNativeExpressFeedAd;
import com.anythink.network.baidu.BaiduATNativePortraitVideoAd;
import com.baidu.mobads.sdk.api.BaiduNativeManager;
import com.baidu.mobads.sdk.api.ExpressResponse;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.StyleParams;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduATAdapter extends CustomNativeAdapter {

    /* JADX INFO: renamed from: a */
    String f19050a;

    /* JADX INFO: renamed from: b */
    String f19051b;

    /* JADX INFO: renamed from: c */
    String f19052c;

    /* JADX INFO: renamed from: e */
    private BaiduNativeManager f19054e;

    /* JADX INFO: renamed from: k */
    int f19060k;

    /* JADX INFO: renamed from: l */
    int f19061l;

    /* JADX INFO: renamed from: m */
    boolean f19062m;

    /* JADX INFO: renamed from: d */
    private double f19053d = 0.0d;

    /* JADX INFO: renamed from: f */
    StyleParams.Builder f19055f = new StyleParams.Builder();

    /* JADX INFO: renamed from: g */
    int f19056g = 0;

    /* JADX INFO: renamed from: h */
    boolean f19057h = false;

    /* JADX INFO: renamed from: i */
    boolean f19058i = true;

    /* JADX INFO: renamed from: j */
    boolean f19059j = false;

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATAdapter$a */
    public class C5330a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19063a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19064b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19065c;

        public C5330a(Context context, Map map, Map map2) {
            this.f19063a = context;
            this.f19064b = map;
            this.f19065c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            BaiduATAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            try {
                BaiduATAdapter.this.m15973a(this.f19063a, (Map<String, Object>) this.f19064b, (Map<String, Object>) this.f19065c);
            } catch (Throwable th) {
                BaiduATAdapter.this.notifyATLoadFail("", "Baidu: init error, " + th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATAdapter$b */
    public class C5331b implements BaiduATNativePortraitVideoAd.LoadCallbackListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19067a;

        public C5331b(Context context) {
            this.f19067a = context;
        }

        @Override // com.anythink.network.baidu.BaiduATNativePortraitVideoAd.LoadCallbackListener
        public void onFail(String str, String str2) {
            BaiduATAdapter.this.notifyATLoadFail(str, str2);
        }

        @Override // com.anythink.network.baidu.BaiduATNativePortraitVideoAd.LoadCallbackListener
        public void onSuccess(NativeResponse nativeResponse, CustomNativeAd customNativeAd) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(nativeResponse);
            BaiduATAdapter.this.m15976a(arrayList, this.f19067a, customNativeAd);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATAdapter$c */
    public static class C5332c implements BaiduNativeManager.ExpressAdListener {

        /* JADX INFO: renamed from: a */
        private final Context f19069a;

        /* JADX INFO: renamed from: b */
        private final boolean f19070b;

        /* JADX INFO: renamed from: c */
        private final BaiduATAdapter f19071c;

        /* JADX INFO: renamed from: d */
        private final ATBiddingListener f19072d;

        /* JADX INFO: renamed from: e */
        private final ATCustomLoadListener f19073e;

        /* JADX INFO: renamed from: f */
        int f19074f;

        /* JADX INFO: renamed from: g */
        int f19075g;

        /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATAdapter$c$a */
        public class a implements BaiduATNativeExpressFeedAd.RenderCallback {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ ATBiddingResult f19076a;

            public a(ATBiddingResult aTBiddingResult) {
                this.f19076a = aTBiddingResult;
            }

            @Override // com.anythink.network.baidu.BaiduATNativeExpressFeedAd.RenderCallback
            public void onAdRenderFail() {
                if (C5332c.this.f19072d != null) {
                    C5332c.this.f19072d.onC2SBidResult(ATBiddingResult.fail("BaiduATNativeExpressFeedAd Render Failed."));
                }
            }

            @Override // com.anythink.network.baidu.BaiduATNativeExpressFeedAd.RenderCallback
            public void onAdRenderSuccess(CustomNativeAd customNativeAd) {
                if (C5332c.this.f19072d != null) {
                    C5332c.this.f19072d.onC2SBiddingResultWithCache(this.f19076a, customNativeAd);
                }
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATAdapter$c$b */
        public class b implements BaiduATNativeExpressFeedAd.RenderCallback {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ List f19078a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ AtomicInteger f19079b;

            public b(List list, AtomicInteger atomicInteger) {
                this.f19078a = list;
                this.f19079b = atomicInteger;
            }

            @Override // com.anythink.network.baidu.BaiduATNativeExpressFeedAd.RenderCallback
            public void onAdRenderFail() {
                if (this.f19079b.decrementAndGet() == 0 && this.f19078a.size() == 0 && C5332c.this.f19073e != null) {
                    C5332c.this.f19073e.onAdLoadError("", "All BaiduATNativeExpressFeedAd Render Failed.");
                }
            }

            @Override // com.anythink.network.baidu.BaiduATNativeExpressFeedAd.RenderCallback
            public void onAdRenderSuccess(CustomNativeAd customNativeAd) {
                this.f19078a.add(customNativeAd);
                if (this.f19079b.decrementAndGet() != 0 || C5332c.this.f19073e == null) {
                    return;
                }
                C5332c.this.f19073e.onAdCacheLoaded((CustomNativeAd[]) this.f19078a.toArray(new CustomNativeAd[this.f19078a.size()]));
            }
        }

        public C5332c(Context context, boolean z, BaiduATAdapter baiduATAdapter, ATBiddingListener aTBiddingListener, ATCustomLoadListener aTCustomLoadListener, int i, int i2) {
            this.f19069a = context;
            this.f19070b = z;
            this.f19071c = baiduATAdapter;
            this.f19072d = aTBiddingListener;
            this.f19073e = aTCustomLoadListener;
            this.f19074f = i;
            this.f19075g = i2;
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
        public void onLpClosed() {
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
        public void onNativeFail(int i, String str, ExpressResponse expressResponse) {
            BaiduATBiddingNotice baiduATBiddingNotice = new BaiduATBiddingNotice(expressResponse);
            this.f19071c.notifyATLoadFail(i + "", str, baiduATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT);
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
        public void onNativeLoad(List<ExpressResponse> list) {
            double d;
            if (list == null || list.size() == 0) {
                this.f19071c.notifyATLoadFail("", "Baidu ad return empty.");
                return;
            }
            if (this.f19070b) {
                ExpressResponse expressResponse = list.get(0);
                BaiduATBiddingNotice baiduATBiddingNotice = new BaiduATBiddingNotice(expressResponse);
                try {
                    d = Double.parseDouble(expressResponse.getECPMLevel());
                } catch (Throwable unused) {
                    d = 0.0d;
                }
                ATBiddingResult aTBiddingResultSuccess = ATBiddingResult.success(d, expressResponse.hashCode() + "", baiduATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT);
                aTBiddingResultSuccess.setExtra(expressResponse.getPECPM());
                BaiduATNativeExpressFeedAd baiduATNativeExpressFeedAd = new BaiduATNativeExpressFeedAd(this.f19069a, expressResponse, this.f19074f, this.f19075g, this.f19070b);
                baiduATNativeExpressFeedAd.setRenderCallback(new a(aTBiddingResultSuccess));
                baiduATNativeExpressFeedAd.startRender();
                ATBiddingListener aTBiddingListener = this.f19072d;
                if (aTBiddingListener instanceof ATBiddingListenerExt) {
                    ((ATBiddingListenerExt) aTBiddingListener).onC2SBiddingResultWithData(aTBiddingResultSuccess, baiduATNativeExpressFeedAd);
                    return;
                }
                return;
            }
            List listSynchronizedList = Collections.synchronizedList(new ArrayList());
            List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
            AtomicInteger atomicInteger = new AtomicInteger(list.size());
            for (int i = 0; i < list.size(); i++) {
                BaiduATNativeExpressFeedAd baiduATNativeExpressFeedAd2 = new BaiduATNativeExpressFeedAd(this.f19069a, list.get(i), this.f19074f, this.f19075g, this.f19070b);
                listSynchronizedList2.add(baiduATNativeExpressFeedAd2);
                baiduATNativeExpressFeedAd2.setRenderCallback(new b(listSynchronizedList, atomicInteger));
                baiduATNativeExpressFeedAd2.startRender();
            }
            try {
                CustomNativeAd[] customNativeAdArr = new CustomNativeAd[listSynchronizedList2.size()];
                ATCustomLoadListener aTCustomLoadListener = this.f19073e;
                if (aTCustomLoadListener instanceof ATCustomLoadListenerExt) {
                    ((ATCustomLoadListenerExt) aTCustomLoadListener).onAdDataLoadedWithAds((BaseAd[]) listSynchronizedList2.toArray(customNativeAdArr));
                }
            } catch (Throwable th) {
                Log.e("anythink_BaiduATAdapter", "onNativeLoad failed: " + th.getMessage());
            }
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
        public void onNoAd(int i, String str, ExpressResponse expressResponse) {
            BaiduATBiddingNotice baiduATBiddingNotice = new BaiduATBiddingNotice(expressResponse);
            this.f19071c.notifyATLoadFail(i + "", str, baiduATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT);
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
        public void onVideoDownloadFailed() {
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
        public void onVideoDownloadSuccess() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATAdapter$d */
    public class C5333d implements BaiduNativeManager.FeedAdListener {

        /* JADX INFO: renamed from: a */
        private final Context f19081a;

        public C5333d(Context context) {
            this.f19081a = context;
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
        public void onLpClosed() {
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
        public void onNativeFail(int i, String str, NativeResponse nativeResponse) {
            BaiduATBiddingNotice baiduATBiddingNotice = new BaiduATBiddingNotice(nativeResponse);
            BaiduATAdapter.this.notifyATLoadFail(i + "", str, baiduATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT);
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
        public void onNativeLoad(List<NativeResponse> list) {
            if (list == null || list.size() == 0) {
                BaiduATAdapter.this.notifyATLoadFail("", "callback onNativeLoad but no ad");
            } else {
                BaiduATAdapter.this.m15976a(list, this.f19081a, (CustomNativeAd) null);
            }
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
        public void onNoAd(int i, String str, NativeResponse nativeResponse) {
            BaiduATBiddingNotice baiduATBiddingNotice = new BaiduATBiddingNotice(nativeResponse);
            BaiduATAdapter.this.notifyATLoadFail(i + "", str, baiduATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT);
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
        public void onVideoDownloadFailed() {
        }

        @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
        public void onVideoDownloadSuccess() {
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return BaiduATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return BaiduATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19051b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return BaiduATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        m15977a(map, map2);
        if (TextUtils.isEmpty(this.f19050a) || TextUtils.isEmpty(this.f19051b)) {
            notifyATLoadFail("", "app_id or ad_place_id is empty.");
        } else {
            Context applicationContext = context.getApplicationContext();
            BaiduATInitManager.getInstance().initSDK(applicationContext, map, new C5330a(applicationContext, map, map2));
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19057h = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m15977a(Map<String, Object> map, Map<String, Object> map2) {
        this.f19050a = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19051b = ATInitMediation.getStringFromMap(map, "ad_place_id");
        this.f19052c = ATInitMediation.getStringFromMap(map, "payload");
        this.f19056g = ATInitMediation.getIntFromMap(map, "unit_type");
        this.f19053d = ATInitMediation.getDoubleFromMap(map, "bid_floor");
        this.f19060k = ATInitMediation.getIntFromMap(map2, BaiduATConst.EXPECTED_SIZE_WIDTH, 0);
        this.f19061l = ATInitMediation.getIntFromMap(map2, BaiduATConst.EXPECTED_SIZE_HEIGHT, 0);
        this.f19062m = ATInitMediation.getBooleanFromMap(map2, BaiduATConst.BD_NATIVE_REWARD, false);
        try {
            if (map2.containsKey(BaiduATConst.STYLE_BUILDER)) {
                Object obj = map2.get(BaiduATConst.STYLE_BUILDER);
                if (obj instanceof StyleParams.Builder) {
                    this.f19055f = (StyleParams.Builder) obj;
                }
            }
            if (map.containsKey("cta_button")) {
                this.f19055f.setShowActionButton(ATInitMediation.getStringFromMap(map, "cta_button").equals("1"));
            }
            if (map.containsKey(C4813k.f14655aJ)) {
                this.f19055f.setRegionClick(ATInitMediation.getStringFromMap(map, C4813k.f14655aJ).equals("2"));
            }
            if (map.containsKey("dl_type")) {
                this.f19055f.setShowDialogFrame(ATInitMediation.getStringFromMap(map, "dl_type").equals("2"));
            }
            this.f19058i = ATInitMediation.getIntFromMap(map, "video_autoplay", 1) == 1;
        } catch (Exception unused) {
        }
        this.f19059j = ATInitMediation.getIntFromMap(map, C4813k.f14655aJ, -1) == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15973a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        BaiduNativeManager baiduNativeManager = new BaiduNativeManager(context, this.f19051b);
        this.f19054e = baiduNativeManager;
        baiduNativeManager.setAppSid(BaiduATInitManager.getInstance().getApp_id());
        RequestParameters.Builder builder = new RequestParameters.Builder();
        BaiduATInitManager.getInstance().m15990a(this.f19051b, builder, map, map2);
        RequestParameters requestParametersBuild = builder.build();
        if (this.f19057h && this.f19053d > 0.0d) {
            if (ATSDK.isNetworkLogDebug()) {
                Log.i("BaiduATAdapter", "setBidFloor:" + ((int) this.f19053d));
            }
            this.f19054e.setBidFloor((int) this.f19053d);
        }
        try {
            if (this.f19062m) {
                this.f19054e.setAdReward(true);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        int i = this.f19056g;
        if (i == 3) {
            new BaiduATNativePortraitVideoAd(context, this.f19054e, requestParametersBuild, this.f19058i).load(new C5331b(context));
        } else if (i == 2) {
            this.f19054e.loadExpressAd(requestParametersBuild, new C5332c(context, this.f19057h, this, this.mBiddingListener, this.mLoadListener, this.f19060k, this.f19061l));
        } else {
            this.f19054e.loadFeedAd(requestParametersBuild, new C5333d(context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15976a(List<NativeResponse> list, Context context, CustomNativeAd customNativeAd) {
        double d;
        ArrayList arrayList = new ArrayList();
        this.f19055f.build();
        if (this.f19057h) {
            NativeResponse nativeResponse = list.get(0);
            if (this.f19056g != 3) {
                customNativeAd = new BaiduATNativeAd(context, nativeResponse, this.f19059j, this.f19057h);
            }
            BaiduATBiddingNotice baiduATBiddingNotice = new BaiduATBiddingNotice(nativeResponse);
            try {
                d = Double.parseDouble(nativeResponse.getECPMLevel());
            } catch (Throwable th) {
                th.printStackTrace();
                d = 0.0d;
            }
            if (this.mBiddingListener != null) {
                if (d <= 0.0d) {
                    notifyATLoadFail("", "Price is less than or equal to 0. Price: " + d);
                    return;
                }
                ATBiddingResult aTBiddingResultSuccess = ATBiddingResult.success(d, nativeResponse.hashCode() + "", baiduATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT);
                aTBiddingResultSuccess.setExtra(nativeResponse.getPECPM());
                this.mBiddingListener.onC2SBiddingResultWithCache(aTBiddingResultSuccess, customNativeAd);
                return;
            }
            return;
        }
        if (this.f19056g == 3) {
            arrayList.add(customNativeAd);
        } else {
            Iterator<NativeResponse> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new BaiduATNativeAd(context, it.next(), this.f19059j, this.f19057h));
            }
        }
        CustomNativeAd[] customNativeAdArr = (CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]);
        ATCustomLoadListener aTCustomLoadListener = this.mLoadListener;
        if (aTCustomLoadListener != null) {
            aTCustomLoadListener.onAdCacheLoaded(customNativeAdArr);
        }
    }
}
