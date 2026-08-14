package com.anythink.network.toutiao;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.ali.user.mobile.login.model.LoginConstant;
import com.amap.api.services.core.AMapException;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDKUtils;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.core.common.C4813k;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.anythink.nativead.unitgroup.api.CustomNativeAdapter;
import com.anythink.network.toutiao.TTATNativeExpressHandler;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTClientBidding;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.p1574uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TTATAdapter extends CustomNativeAdapter {

    /* JADX INFO: renamed from: b */
    String f19981b;

    /* JADX INFO: renamed from: c */
    String f19982c;

    /* JADX INFO: renamed from: d */
    String f19983d;

    /* JADX INFO: renamed from: a */
    private final String f19980a = getClass().getSimpleName();

    /* JADX INFO: renamed from: e */
    int f19984e = 0;

    /* JADX INFO: renamed from: f */
    String f19985f = "";

    /* JADX INFO: renamed from: g */
    boolean f19986g = false;

    /* JADX INFO: renamed from: h */
    boolean f19987h = false;

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATAdapter$a */
    public class C5515a implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19988a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19989b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19990c;

        public C5515a(Context context, Map map, Map map2) {
            this.f19988a = context;
            this.f19989b = map;
            this.f19990c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            TTATAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            TTATAdapter tTATAdapter = TTATAdapter.this;
            tTATAdapter.m16818a(this.f19988a, (Map<String, Object>) this.f19989b, (Map<String, Object>) this.f19990c, tTATAdapter.f19986g ? 1 : ((ATBaseAdInternalAdapter) tTATAdapter).mRequestNum);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATAdapter$b */
    public class RunnableC5516b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19992a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19993b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19994c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f19995d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Context f19996e;

        /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATAdapter$b$a */
        public class a implements TTAdNative.NativeExpressAdListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ boolean f19998a;

            public a(boolean z) {
                this.f19998a = z;
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
            public void onError(int i, String str) {
                TTATAdapter.this.notifyATLoadFail(String.valueOf(i), str);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
            public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
                RunnableC5516b runnableC5516b = RunnableC5516b.this;
                TTATAdapter.this.m16817a(runnableC5516b.f19992a, list, this.f19998a, false);
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATAdapter$b$b */
        public class b implements TTAdNative.NativeExpressAdListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ boolean f20000a;

            public b(boolean z) {
                this.f20000a = z;
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
            public void onError(int i, String str) {
                TTATAdapter.this.notifyATLoadFail(String.valueOf(i), str);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
            public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
                RunnableC5516b runnableC5516b = RunnableC5516b.this;
                TTATAdapter.this.m16817a(runnableC5516b.f19992a, list, this.f20000a, true);
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATAdapter$b$c */
        public class c implements TTAdNative.FeedAdListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ boolean f20002a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Bitmap f20003b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ int f20004c;

            public c(boolean z, Bitmap bitmap, int i) {
                this.f20002a = z;
                this.f20003b = bitmap;
                this.f20004c = i;
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
            public void onError(int i, String str) {
                TTATAdapter.this.notifyATLoadFail(String.valueOf(i), str);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
            public void onFeedAdLoad(List<TTFeedAd> list) {
                ArrayList arrayList = new ArrayList();
                for (TTFeedAd tTFeedAd : list) {
                    RunnableC5516b runnableC5516b = RunnableC5516b.this;
                    Context context = runnableC5516b.f19992a;
                    TTATAdapter tTATAdapter = TTATAdapter.this;
                    arrayList.add(new TTATNativeAd(context, tTATAdapter.f19981b, tTFeedAd, this.f20002a, this.f20003b, this.f20004c, tTATAdapter.f19987h));
                }
                TTATAdapter.this.m16825c(list, (CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]));
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATAdapter$b$d */
        public class d implements TTAdNative.DrawFeedAdListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ boolean f20006a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Bitmap f20007b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ int f20008c;

            public d(boolean z, Bitmap bitmap, int i) {
                this.f20006a = z;
                this.f20007b = bitmap;
                this.f20008c = i;
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.DrawFeedAdListener
            public void onDrawFeedAdLoad(List<TTDrawFeedAd> list) {
                ArrayList arrayList = new ArrayList();
                for (TTDrawFeedAd tTDrawFeedAd : list) {
                    RunnableC5516b runnableC5516b = RunnableC5516b.this;
                    Context context = runnableC5516b.f19992a;
                    TTATAdapter tTATAdapter = TTATAdapter.this;
                    arrayList.add(new TTATNativeAd(context, tTATAdapter.f19981b, tTDrawFeedAd, this.f20006a, this.f20007b, this.f20008c, tTATAdapter.f19987h));
                }
                TTATAdapter.this.m16825c(list, (CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]));
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.DrawFeedAdListener
            public void onError(int i, String str) {
                TTATAdapter.this.notifyATLoadFail(String.valueOf(i), str);
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATAdapter$b$e */
        public class e implements TTAdNative.NativeAdListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ boolean f20010a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Bitmap f20011b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ int f20012c;

            public e(boolean z, Bitmap bitmap, int i) {
                this.f20010a = z;
                this.f20011b = bitmap;
                this.f20012c = i;
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeAdListener
            public void onError(int i, String str) {
                TTATAdapter.this.notifyATLoadFail(String.valueOf(i), str);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeAdListener
            public void onNativeAdLoad(List<TTNativeAd> list) {
                ArrayList arrayList = new ArrayList();
                for (TTNativeAd tTNativeAd : list) {
                    RunnableC5516b runnableC5516b = RunnableC5516b.this;
                    Context context = runnableC5516b.f19992a;
                    TTATAdapter tTATAdapter = TTATAdapter.this;
                    arrayList.add(new TTATNativeAd(context, tTATAdapter.f19981b, tTNativeAd, this.f20010a, this.f20011b, this.f20012c, tTATAdapter.f19987h));
                }
                TTATAdapter.this.m16825c(list, (CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]));
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATAdapter$b$f */
        public class f implements TTAdNative.NativeAdListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ boolean f20014a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Bitmap f20015b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ int f20016c;

            public f(boolean z, Bitmap bitmap, int i) {
                this.f20014a = z;
                this.f20015b = bitmap;
                this.f20016c = i;
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeAdListener
            public void onError(int i, String str) {
                TTATAdapter.this.notifyATLoadFail(String.valueOf(i), str);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeAdListener
            public void onNativeAdLoad(List<TTNativeAd> list) {
                ArrayList arrayList = new ArrayList();
                for (TTNativeAd tTNativeAd : list) {
                    RunnableC5516b runnableC5516b = RunnableC5516b.this;
                    Context context = runnableC5516b.f19992a;
                    TTATAdapter tTATAdapter = TTATAdapter.this;
                    arrayList.add(new TTATNativeAd(context, tTATAdapter.f19981b, tTNativeAd, this.f20014a, this.f20015b, this.f20016c, tTATAdapter.f19987h));
                }
                TTATAdapter.this.m16825c(list, (CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]));
            }
        }

        /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATAdapter$b$g */
        public class g implements TTAdNative.FeedAdListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ boolean f20018a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Bitmap f20019b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ int f20020c;

            public g(boolean z, Bitmap bitmap, int i) {
                this.f20018a = z;
                this.f20019b = bitmap;
                this.f20020c = i;
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
            public void onError(int i, String str) {
                TTATAdapter.this.notifyATLoadFail(String.valueOf(i), str);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
            public void onFeedAdLoad(List<TTFeedAd> list) {
                if (list == null || list.isEmpty()) {
                    TTATAdapter.this.notifyATLoadFail("", "Ad list is empty.");
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (TTFeedAd tTFeedAd : list) {
                    RunnableC5516b runnableC5516b = RunnableC5516b.this;
                    Context context = runnableC5516b.f19992a;
                    TTATAdapter tTATAdapter = TTATAdapter.this;
                    arrayList.add(new TTATNativePatchAd(context, tTATAdapter.f19981b, tTFeedAd, this.f20018a, this.f20019b, this.f20020c, tTATAdapter.f19987h));
                }
                TTATAdapter.this.m16825c(list, (CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]));
            }
        }

        public RunnableC5516b(Context context, Map map, Map map2, int i, Context context2) {
            this.f19992a = context;
            this.f19993b = map;
            this.f19994c = map2;
            this.f19995d = i;
            this.f19996e = context2;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00d3  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00d9  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            byte b2;
            boolean z;
            int i;
            Bitmap bitmap;
            TTAdManager adManager = TTAdSdk.getAdManager();
            int i2 = this.f19992a.getResources().getDisplayMetrics().widthPixels;
            int i3 = this.f19992a.getResources().getDisplayMetrics().heightPixels;
            Map map = this.f19993b;
            if (map != null) {
                Object obj = map.containsKey(ATAdConst.KEY.AD_WIDTH) ? this.f19993b.get(ATAdConst.KEY.AD_WIDTH) : null;
                Object obj2 = this.f19993b.containsKey(TTATConst.NATIVE_AD_IMAGE_HEIGHT) ? this.f19993b.get(TTATConst.NATIVE_AD_IMAGE_HEIGHT) : this.f19993b.containsKey(ATAdConst.KEY.AD_HEIGHT) ? this.f19993b.get(ATAdConst.KEY.AD_HEIGHT) : null;
                Object obj3 = this.f19993b.get(TTATConst.NATIVE_AD_INTERRUPT_VIDEOPLAY);
                Object obj4 = this.f19993b.get(TTATConst.NATIVE_AD_VIDEOPLAY_BTN_BITMAP);
                Object obj5 = this.f19993b.get(TTATConst.NATIVE_AD_VIDEOPLAY_BTN_SIZE);
                if (obj == null || obj2 == null) {
                    int i4 = TTATAdapter.this.f19984e;
                    if (i4 == 1) {
                        i2 = 690;
                        i3 = MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT;
                    } else if (i4 == 2) {
                        i2 = 228;
                        i3 = 150;
                    } else if (i4 == 3) {
                        i2 = LogType.UNEXP_ANR;
                        i3 = LoginConstant.RESULT_WINDWANE_CLOSEW;
                    } else {
                        b2 = 4;
                        if (i4 == 4) {
                            i2 = AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS;
                            i3 = MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_REND_FIRST_FRAME_TIME;
                        } else if (i4 == 5) {
                            i2 = 640;
                            i3 = 640;
                        }
                        z = !(obj3 instanceof Boolean) ? Boolean.parseBoolean(obj3.toString()) : true;
                        Bitmap bitmap2 = !(obj4 instanceof Bitmap) ? (Bitmap) obj4 : null;
                        i = !(obj5 instanceof Integer) ? Integer.parseInt(obj5.toString()) : 0;
                        bitmap = bitmap2;
                    }
                } else {
                    try {
                        i2 = (int) Double.parseDouble(obj.toString());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    try {
                        i3 = (int) Double.parseDouble(obj2.toString());
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
                b2 = 4;
                if (!(obj3 instanceof Boolean)) {
                }
                if (!(obj4 instanceof Bitmap)) {
                }
                if (!(obj5 instanceof Integer)) {
                }
                bitmap = bitmap2;
            } else {
                b2 = 4;
                z = true;
                i = 0;
                bitmap = null;
            }
            TTAdNative tTAdNativeCreateAdNative = adManager.createAdNative(this.f19992a);
            TTATCustomAdSlotBuilder tTATCustomAdSlotBuilder = new TTATCustomAdSlotBuilder(TTATAdapter.this.f19981b, this.f19994c, this.f19993b);
            tTATCustomAdSlotBuilder.setAdCount(Math.min(this.f19995d, 3));
            tTATCustomAdSlotBuilder.setSupportDeepLink(true);
            if (TextUtils.equals("0", TTATAdapter.this.f19983d) && TextUtils.equals("0", TTATAdapter.this.f19982c)) {
                Log.i(TTATAdapter.this.f19980a, "load Native Express Ad");
                if (TTATAdapter.this.isNativeMixToBanner()) {
                    Pair pairM16814a = TTATAdapter.this.m16814a(this.f19996e, (Map<String, Object>) this.f19994c);
                    int iIntValue = ((Integer) pairM16814a.first).intValue();
                    int iIntValue2 = ((Integer) pairM16814a.second).intValue();
                    String unused = TTATAdapter.this.f19980a;
                    i3 = iIntValue2;
                    i2 = iIntValue;
                }
                tTATCustomAdSlotBuilder.setExpressViewAcceptedSize(ATSDKUtils.px2dip(this.f19992a, i2), ATSDKUtils.px2dip(this.f19992a, i3));
                tTAdNativeCreateAdNative.loadNativeExpressAd(tTATCustomAdSlotBuilder.build(), new a(z));
            }
            if (TextUtils.equals("1", TTATAdapter.this.f19983d) && TextUtils.equals("0", TTATAdapter.this.f19982c)) {
                Log.i(TTATAdapter.this.f19980a, "load Native Express Video");
                if (TTATAdapter.this.isNativeMixToBanner()) {
                    Pair pairM16814a2 = TTATAdapter.this.m16814a(this.f19996e, (Map<String, Object>) this.f19994c);
                    int iIntValue3 = ((Integer) pairM16814a2.first).intValue();
                    int iIntValue4 = ((Integer) pairM16814a2.second).intValue();
                    String unused2 = TTATAdapter.this.f19980a;
                    i3 = iIntValue4;
                    i2 = iIntValue3;
                }
                tTATCustomAdSlotBuilder.setExpressViewAcceptedSize(ATSDKUtils.px2dip(this.f19992a, i2), ATSDKUtils.px2dip(this.f19992a, i3));
                tTAdNativeCreateAdNative.loadExpressDrawFeedAd(tTATCustomAdSlotBuilder.build(), new b(z));
                return;
            }
            if (i2 <= 0 || i3 <= 0) {
                tTATCustomAdSlotBuilder.setImageAcceptedSize(640, 320);
            } else {
                tTATCustomAdSlotBuilder.setImageAcceptedSize(i2, i3);
            }
            String str = TTATAdapter.this.f19983d;
            str.hashCode();
            switch (str.hashCode()) {
                case 48:
                    b2 = !str.equals("0") ? (byte) -1 : (byte) 0;
                    break;
                case 49:
                    b2 = !str.equals("1") ? (byte) -1 : (byte) 1;
                    break;
                case 50:
                    b2 = !str.equals("2") ? (byte) -1 : (byte) 2;
                    break;
                case 51:
                    b2 = !str.equals("3") ? (byte) -1 : (byte) 3;
                    break;
                case 52:
                    if (!str.equals("4")) {
                        b2 = -1;
                    }
                    break;
                default:
                    b2 = -1;
                    break;
            }
            switch (b2) {
                case 0:
                    tTAdNativeCreateAdNative.loadFeedAd(tTATCustomAdSlotBuilder.build(), new c(z, bitmap, i));
                    break;
                case 1:
                    tTAdNativeCreateAdNative.loadDrawFeedAd(tTATCustomAdSlotBuilder.build(), new d(z, bitmap, i));
                    break;
                case 2:
                    tTATCustomAdSlotBuilder.setNativeAdType(1);
                    tTAdNativeCreateAdNative.loadNativeAd(tTATCustomAdSlotBuilder.build(), new e(z, bitmap, i));
                    break;
                case 3:
                    tTATCustomAdSlotBuilder.setNativeAdType(2);
                    tTAdNativeCreateAdNative.loadNativeAd(tTATCustomAdSlotBuilder.build(), new f(z, bitmap, i));
                    break;
                case 4:
                    tTAdNativeCreateAdNative.loadStream(tTATCustomAdSlotBuilder.build(), new g(z, bitmap, i));
                    break;
                default:
                    TTATAdapter.this.notifyATLoadFail("", "The Native type is not exit.");
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.toutiao.TTATAdapter$c */
    public class C5517c implements TTATNativeExpressHandler.RenderCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f20022a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f20023b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f20024c;

        public C5517c(Context context, boolean z, boolean z2) {
            this.f20022a = context;
            this.f20023b = z;
            this.f20024c = z2;
        }

        @Override // com.anythink.network.toutiao.TTATNativeExpressHandler.RenderCallback
        public void onRenderFail(String str, int i) {
            TTATAdapter.this.notifyATLoadFail(String.valueOf(i), str);
        }

        @Override // com.anythink.network.toutiao.TTATNativeExpressHandler.RenderCallback
        public void onRenderSuccess(List<TTATNativeExpressHandler.TTNativeExpressAdWrapper> list) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (TTATNativeExpressHandler.TTNativeExpressAdWrapper tTNativeExpressAdWrapper : list) {
                arrayList.add(new TTATNativeExpressAd(this.f20022a, TTATAdapter.this.f19981b, tTNativeExpressAdWrapper.ttNativeExpressAd, this.f20023b, this.f20024c, tTNativeExpressAdWrapper.expressWidth, tTNativeExpressAdWrapper.expressHeight));
                arrayList2.add(tTNativeExpressAdWrapper.ttNativeExpressAd);
            }
            TTATAdapter.this.m16825c(arrayList2, (CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m16825c(List<? extends TTClientBidding> list, CustomNativeAd... customNativeAdArr) {
        if (list.size() == 0 || customNativeAdArr.length == 0) {
            notifyATLoadFail("", "Ad list is empty.");
            return;
        }
        if (this.f19986g) {
            if (this.mBiddingListener != null) {
                TTATInitManager.getInstance().m16875a(m16816a(list, customNativeAdArr), customNativeAdArr[0], list.get(0), this.mBiddingListener);
                this.mBiddingListener = null;
                return;
            }
            return;
        }
        ATCustomLoadListener aTCustomLoadListener = this.mLoadListener;
        if (aTCustomLoadListener != null) {
            aTCustomLoadListener.onAdCacheLoaded(customNativeAdArr);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return TTATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return TTATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19981b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return TTATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (m16822a(map, map2)) {
            TTATInitManager.getInstance().initSDK(context, map, new C5515a(context, map, map2));
        } else {
            notifyATLoadFail("", "app_id or slot_id is empty!");
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19986g = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m16824b(List<? extends TTClientBidding> list, CustomNativeAd... customNativeAdArr) {
        if (list.size() == 0 || customNativeAdArr.length == 0) {
            notifyATLoadFail("", "Ad list is empty.");
        } else {
            TTATInitManager.getInstance().notifyAdDataLoad(this.f19986g, m16816a(list, customNativeAdArr), list.get(0), this.mLoadListener, this.mBiddingListener, customNativeAdArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16818a(Context context, Map<String, Object> map, Map<String, Object> map2, int i) {
        Context applicationContext = context.getApplicationContext();
        if (TextUtils.isEmpty(this.f19983d)) {
            notifyATLoadFail("", "nativeType is empty");
        } else {
            runOnNetworkRequestThread(new RunnableC5516b(applicationContext, map2, map, i, context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16817a(Context context, List<TTNativeExpressAd> list, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        Iterator<TTNativeExpressAd> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TTATNativeExpressAd(context, this.f19981b, it.next(), z, z2));
        }
        m16824b(list, (CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]));
        new TTATNativeExpressHandler(list).startRender(new C5517c(context, z, z2));
    }

    /* JADX INFO: renamed from: a */
    private Map<String, Object> m16816a(List<? extends TTClientBidding> list, CustomNativeAd... customNativeAdArr) {
        TTClientBidding tTClientBidding = list.get(0);
        HashMap map = new HashMap(3);
        if (tTClientBidding instanceof TTNativeAd) {
            try {
                Map<String, Object> mediaExtraInfo = ((TTNativeAd) tTClientBidding).getMediaExtraInfo();
                if (mediaExtraInfo != null) {
                    map.putAll(mediaExtraInfo);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (tTClientBidding instanceof TTNativeExpressAd) {
            try {
                Map<String, Object> mediaExtraInfo2 = ((TTNativeExpressAd) tTClientBidding).getMediaExtraInfo();
                if (mediaExtraInfo2 != null) {
                    map.putAll(mediaExtraInfo2);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    private boolean m16822a(Map<String, Object> map, Map<String, Object> map2) {
        String str = (String) map.get("app_id");
        this.f19981b = (String) map.get("slot_id");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.f19981b)) {
            return false;
        }
        this.f19982c = "1";
        if (map.containsKey("layout_type")) {
            this.f19982c = (String) map.get("layout_type");
        } else {
            this.f19982c = "0";
        }
        if (map.containsKey("is_video")) {
            this.f19983d = map.get("is_video").toString();
        }
        try {
            if (map.containsKey("media_size")) {
                this.f19984e = Integer.parseInt(map.get("media_size").toString());
            }
        } catch (Exception unused) {
        }
        if (map.containsKey("payload")) {
            this.f19985f = map.get("payload").toString();
        }
        this.f19987h = ATInitMediation.getIntFromMap(map, C4813k.f14655aJ, 2) == 2;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public Pair<Integer, Integer> m16814a(Context context, Map<String, Object> map) {
        try {
            String stringFromMap = ATInitMediation.getStringFromMap(map, "size");
            if (!TextUtils.isEmpty(stringFromMap)) {
                if (stringFromMap.split("x").length == 2) {
                    return new Pair<>(Integer.valueOf(ATSDKUtils.dip2px(context, Integer.parseInt(r4[0]))), Integer.valueOf(ATSDKUtils.dip2px(context, Integer.parseInt(r4[1]))));
                }
            }
        } catch (Throwable unused) {
        }
        return new Pair<>(Integer.valueOf(ATSDKUtils.dip2px(context, 300.0f)), Integer.valueOf(ATSDKUtils.dip2px(context, 250.0f)));
    }
}
