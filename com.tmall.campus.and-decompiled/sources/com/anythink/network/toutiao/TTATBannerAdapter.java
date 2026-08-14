package com.anythink.network.toutiao;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.anythink.banner.unitgroup.api.CustomBannerAdapter;
import com.anythink.banner.unitgroup.api.CustomBannerEventListener;
import com.anythink.china.api.CustomAdapterDownloadListener;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class TTATBannerAdapter extends CustomBannerAdapter {

    /* JADX INFO: renamed from: c */
    private TTNativeExpressAd f20028c;

    /* JADX INFO: renamed from: d */
    Context f20029d;

    /* JADX INFO: renamed from: e */
    View f20030e;

    /* JADX INFO: renamed from: f */
    int f20031f;

    /* JADX INFO: renamed from: g */
    int f20032g;

    /* JADX INFO: renamed from: h */
    int f20033h;

    /* JADX INFO: renamed from: i */
    private Map<String, Object> f20034i;

    /* JADX INFO: renamed from: j */
    String f20035j;

    /* JADX INFO: renamed from: k */
    boolean f20036k;

    /* JADX INFO: renamed from: m */
    private boolean f20038m;

    /* JADX INFO: renamed from: a */
    private final String f20026a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b */
    String f20027b = "";

    /* JADX INFO: renamed from: l */
    boolean f20037l = false;

    /* JADX INFO: renamed from: n */
    TTAdNative.NativeExpressAdListener f20039n = new C5518a();

    /* JADX INFO: renamed from: o */
    TTNativeExpressAd.ExpressAdInteractionListener f20040o = new C5519b();

    /* JADX INFO: renamed from: p */
    private boolean f20041p = false;

    /* JADX INFO: renamed from: q */
    TTAppDownloadListener f20042q = new C5523f();

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATBannerAdapter$a */
    public class C5518a implements TTAdNative.NativeExpressAdListener {
        public C5518a() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
        public void onError(int i, String str) {
            TTATBannerAdapter.this.notifyATLoadFail(i + "", str);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
        public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
            if (list == null || list.size() <= 0) {
                TTATBannerAdapter.this.notifyATLoadFail("", "Return Ad list is empty.");
                return;
            }
            TTATBannerAdapter.this.f20028c = list.get(0);
            TTATBannerAdapter tTATBannerAdapter = TTATBannerAdapter.this;
            if (tTATBannerAdapter.f20033h > 0) {
                tTATBannerAdapter.f20028c.setSlideIntervalTime(TTATBannerAdapter.this.f20033h);
            } else {
                tTATBannerAdapter.f20028c.setSlideIntervalTime(0);
            }
            TTATBannerAdapter.this.m16830a();
            Map<String, Object> mediaExtraInfo = TTATBannerAdapter.this.f20028c.getMediaExtraInfo();
            TTATBannerAdapter.this.f20034i = TTATInitManager.getInstance().m16872a(mediaExtraInfo, TTATBannerAdapter.this.f20034i);
            if (TTATBannerAdapter.this.f20038m) {
                TTATBannerAdapter tTATBannerAdapter2 = TTATBannerAdapter.this;
                tTATBannerAdapter2.f20030e = tTATBannerAdapter2.f20028c.getExpressAdView();
                String unused = TTATBannerAdapter.this.f20026a;
                Objects.toString(TTATBannerAdapter.this.f20030e);
                if (TTATBannerAdapter.this.f20030e != null) {
                    TTATInitManager tTATInitManager = TTATInitManager.getInstance();
                    TTATBannerAdapter tTATBannerAdapter3 = TTATBannerAdapter.this;
                    tTATInitManager.notifyAdDataLoad(tTATBannerAdapter3.f20037l, tTATBannerAdapter3.f20034i, TTATBannerAdapter.this.f20028c, ((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mLoadListener, TTATBannerAdapter.this.mBiddingListener, new BaseAd[0]);
                }
            }
            TTATBannerAdapter.this.f20028c.render();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATBannerAdapter$b */
    public class C5519b implements TTNativeExpressAd.ExpressAdInteractionListener {
        public C5519b() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onAdClicked(View view, int i) {
            CustomBannerEventListener customBannerEventListener = TTATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onAdShow(View view, int i) {
            try {
                TTATBannerAdapter tTATBannerAdapter = TTATBannerAdapter.this;
                TTATInitManager tTATInitManager = TTATInitManager.getInstance();
                TTATBannerAdapter tTATBannerAdapter2 = TTATBannerAdapter.this;
                tTATBannerAdapter.f20034i = tTATInitManager.m16871a(tTATBannerAdapter2.f20030e, tTATBannerAdapter2.f20034i);
                ViewParent parent = TTATBannerAdapter.this.f20030e.getParent();
                while (!(parent instanceof ViewGroup) && parent != null) {
                    parent = parent.getParent();
                }
                if (parent != null) {
                    Context context = ((ViewGroup) parent).getContext();
                    if (context instanceof Activity) {
                        TTATBannerAdapter tTATBannerAdapter3 = TTATBannerAdapter.this;
                        tTATBannerAdapter3.m16831a((Activity) context, tTATBannerAdapter3.f20028c, false);
                    } else {
                        Log.d(TTATBannerAdapter.this.f20026a, "bindDislike fail:ATBannerView is not instanceof Activity");
                    }
                } else if (view == null || !(view.getContext() instanceof Activity)) {
                    Log.d(TTATBannerAdapter.this.f20026a, "bindDislike fail:mActivity is not instanceof Activity");
                } else {
                    TTATBannerAdapter.this.m16831a((Activity) view.getContext(), TTATBannerAdapter.this.f20028c, false);
                }
            } catch (Throwable th) {
                Log.e(TTATBannerAdapter.this.f20026a, "bindDislike fail:" + th.getMessage());
            }
            TTATBannerAdapter tTATBannerAdapter4 = TTATBannerAdapter.this;
            CustomBannerEventListener customBannerEventListener = tTATBannerAdapter4.mImpressionEventListener;
            if (customBannerEventListener == null || tTATBannerAdapter4.f20036k) {
                return;
            }
            customBannerEventListener.onBannerAdShow();
            TTATBannerAdapter.this.f20036k = true;
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onRenderFail(View view, String str, int i) {
            TTATBannerAdapter.this.notifyATLoadFail(i + "", str);
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onRenderSuccess(View view, float f, float f2) {
            String unused = TTATBannerAdapter.this.f20026a;
            Objects.toString(view);
            TTATBannerAdapter tTATBannerAdapter = TTATBannerAdapter.this;
            tTATBannerAdapter.f20030e = view;
            tTATBannerAdapter.f20036k = false;
            if (tTATBannerAdapter.f20037l) {
                try {
                    TTATInitManager.getInstance().m16876a(TTATBannerAdapter.this.f20034i, TTATBannerAdapter.this.f20028c, TTATBannerAdapter.this.mBiddingListener);
                } catch (Throwable unused2) {
                }
            } else if (((ATBaseAdInternalAdapter) tTATBannerAdapter).mLoadListener != null) {
                ((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATBannerAdapter$c */
    public class RunnableC5520c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f20045a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f20046b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Context f20047c;

        public RunnableC5520c(Map map, Map map2, Context context) {
            this.f20045a = map;
            this.f20046b = map2;
            this.f20047c = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int i;
            int i2;
            int i3;
            TTAdManager adManager = TTAdSdk.getAdManager();
            String stringFromMap = ATInitMediation.getStringFromMap(this.f20045a, "size");
            int intFromMap = ATInitMediation.getIntFromMap(this.f20045a, "layout_type", 1);
            int i4 = 0;
            int intFromMap2 = ATInitMediation.getIntFromMap(this.f20045a, "media_size", 0);
            int i5 = 100;
            int i6 = 640;
            if (intFromMap == 1) {
                i2 = 600;
                switch (intFromMap2) {
                    case 0:
                        i3 = 90;
                        break;
                    case 1:
                        i3 = 100;
                        i2 = 640;
                        break;
                    case 2:
                        i3 = 150;
                        break;
                    case 3:
                        i3 = MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME;
                        break;
                    case 4:
                        i3 = 300;
                        break;
                    case 5:
                        i3 = 200;
                        break;
                    case 6:
                        i2 = 690;
                        i3 = MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT;
                        break;
                    case 7:
                        i3 = 400;
                        break;
                    case 8:
                        i3 = 500;
                        break;
                    default:
                        i2 = 0;
                        i3 = 0;
                        break;
                }
            } else {
                try {
                    if (!TextUtils.isEmpty(stringFromMap)) {
                        String[] strArrSplit = stringFromMap.split("x");
                        i = Integer.parseInt(strArrSplit[0]);
                        try {
                            i3 = Integer.parseInt(strArrSplit[1]);
                            i2 = i;
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            i2 = i;
                            i3 = 0;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    i = 0;
                }
            }
            if (i2 != 0 && i3 != 0) {
                i6 = i2;
                i5 = i3;
            }
            TTATBannerAdapter tTATBannerAdapter = TTATBannerAdapter.this;
            tTATBannerAdapter.f20031f = i6 / 2;
            tTATBannerAdapter.f20032g = i5 / 2;
            Map map = this.f20046b;
            if (map != null && map.containsKey(ATAdConst.KEY.AD_WIDTH)) {
                try {
                    i4 = (int) (Double.parseDouble(this.f20046b.get(ATAdConst.KEY.AD_WIDTH).toString()) / ((double) this.f20047c.getResources().getDisplayMetrics().density));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (i4 > 0) {
                    TTATBannerAdapter tTATBannerAdapter2 = TTATBannerAdapter.this;
                    tTATBannerAdapter2.f20032g = (i4 / tTATBannerAdapter2.f20031f) * tTATBannerAdapter2.f20032g;
                    tTATBannerAdapter2.f20031f = i4;
                }
            }
            TTAdNative tTAdNativeCreateAdNative = adManager.createAdNative(this.f20047c);
            TTATCustomAdSlotBuilder tTATCustomAdSlotBuilder = new TTATCustomAdSlotBuilder(TTATBannerAdapter.this.f20027b, this.f20045a, this.f20046b);
            tTATCustomAdSlotBuilder.setAdCount(1);
            TTATBannerAdapter tTATBannerAdapter3 = TTATBannerAdapter.this;
            tTATCustomAdSlotBuilder.setExpressViewAcceptedSize(tTATBannerAdapter3.f20031f, tTATBannerAdapter3.f20032g);
            tTAdNativeCreateAdNative.loadBannerExpressAd(tTATCustomAdSlotBuilder.build(), TTATBannerAdapter.this.f20039n);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATBannerAdapter$d */
    public class C5521d implements TTAdDislike.DislikeInteractionCallback {
        public C5521d() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
        public void onCancel() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
        public void onSelected(int i, String str, boolean z) {
            CustomBannerEventListener customBannerEventListener = TTATBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClose();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
        public void onShow() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATBannerAdapter$e */
    public class C5522e implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f20050a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f20051b;

        public C5522e(Map map, Map map2) {
            this.f20050a = map;
            this.f20051b = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            TTATBannerAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            try {
                TTATBannerAdapter tTATBannerAdapter = TTATBannerAdapter.this;
                tTATBannerAdapter.m16832a(tTATBannerAdapter.f20029d, (Map<String, Object>) this.f20050a, (Map<String, Object>) this.f20051b);
            } catch (Throwable th) {
                TTATBannerAdapter.this.notifyATLoadFail("", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATBannerAdapter$f */
    public class C5523f implements TTAppDownloadListener {
        public C5523f() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadActive(long j, long j2, String str, String str2) {
            if (TTATBannerAdapter.this.f20041p) {
                if (((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                    return;
                }
                ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener).onDownloadUpdate(j, j2, str, str2);
                return;
            }
            TTATBannerAdapter.this.f20041p = true;
            if (((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener).onDownloadStart(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFailed(long j, long j2, String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener).onDownloadFail(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadFinished(long j, String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener).onDownloadFinish(j, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onDownloadPaused(long j, long j2, String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener).onDownloadPause(j, j2, str, str2);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onIdle() {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
        public void onInstalled(String str, String str2) {
            if (((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener == null || !(((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener instanceof CustomAdapterDownloadListener)) {
                return;
            }
            ((CustomAdapterDownloadListener) ((ATBaseAdInternalAdapter) TTATBannerAdapter.this).mDownloadListener).onInstalled(str, str2);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return TTATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        this.f20030e = null;
        TTNativeExpressAd tTNativeExpressAd = this.f20028c;
        if (tTNativeExpressAd != null) {
            tTNativeExpressAd.setExpressInteractionListener((TTNativeExpressAd.AdInteractionListener) null);
            this.f20028c.destroy();
            this.f20028c = null;
        }
        this.f20040o = null;
        this.f20039n = null;
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        return this.f20030e;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdInternalAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        HashMap map = new HashMap();
        map.put(0, TTATAdapter.class);
        return map;
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        return this.f20034i;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return TTATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f20027b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return TTATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (!m16836a(map, map2)) {
            notifyATLoadFail("", "app_id or slot_id is empty!");
            return;
        }
        this.f20029d = context.getApplicationContext();
        this.f20038m = ATInitMediation.getIntFromMap(map, "ad_s_reqf_mode", -1) == 2;
        TTATInitManager.getInstance().initSDK(this.f20029d, map, new C5522e(map, map2));
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f20037l = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16832a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        runOnNetworkRequestThread(new RunnableC5520c(map, map2, context.getApplicationContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16831a(Activity activity, TTNativeExpressAd tTNativeExpressAd, boolean z) {
        tTNativeExpressAd.setDislikeCallback(activity, new C5521d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16830a() {
        TTNativeExpressAd tTNativeExpressAd = this.f20028c;
        if (tTNativeExpressAd != null) {
            tTNativeExpressAd.setExpressInteractionListener(this.f20040o);
            this.f20028c.setDownloadListener(this.f20042q);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m16836a(Map<String, Object> map, Map<String, Object> map2) {
        String stringFromMap = ATInitMediation.getStringFromMap(map, "app_id");
        this.f20027b = ATInitMediation.getStringFromMap(map, "slot_id");
        if (TextUtils.isEmpty(stringFromMap) || TextUtils.isEmpty(this.f20027b)) {
            return false;
        }
        this.f20033h = ATInitMediation.getIntFromMap(map, "nw_rft", 0);
        this.f20035j = ATInitMediation.getStringFromMap(map, "payload");
        return true;
    }
}
