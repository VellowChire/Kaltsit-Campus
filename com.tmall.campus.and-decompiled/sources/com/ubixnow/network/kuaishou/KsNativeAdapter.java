package com.ubixnow.network.kuaishou;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAdapter;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o0OOOO00;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00o00;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class KsNativeAdapter extends UMNCustomNativeAdapter {
    private final String OooO00o = this.customTag + KsInitManager.getInstance().getName();
    public int OooO0O0 = 1;
    public WeakReference<Context> OooO0OO;

    public void loadAd() {
        BaseDevConfig baseDevConfig = this.mBaseAdConfig.OooO0o0;
        if (baseDevConfig instanceof UMNNativeParams) {
            UMNNativeParams uMNNativeParams = (UMNNativeParams) baseDevConfig;
            if (uMNNativeParams.adStyle == 1) {
                loadNative(uMNNativeParams);
            } else {
                loadExpress(uMNNativeParams);
            }
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void loadCustomAd(Context context, o0000O o0000o, Object... objArr) {
        createNativeInfo(o0000o);
        this.OooO0OO = new WeakReference<>(context);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0) && objArr != null) {
            KsInitManager.getInstance().initSDK(context, o0000o, new o000O() { // from class: com.ubixnow.network.kuaishou.KsNativeAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = KsNativeAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", KsInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) KsNativeAdapter.this.nativeInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    KsNativeAdapter.this.loadAd();
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, KsInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.nativeInfo));
        }
    }

    public void loadExpress(UMNNativeParams uMNNativeParams) {
        KsAdSDK.getLoadManager().loadConfigFeedAd(new KsScene.Builder(KsInitManager.getKSLongValue(this.mBaseAdConfig.OooO00o.OooO0o0)).width(uMNNativeParams.width).adNum(this.OooO0O0).build(), new KsLoadManager.FeedAdListener() { // from class: com.ubixnow.network.kuaishou.KsNativeAdapter.2
            @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
            public void onError(int i, String str) {
                KsNativeAdapter ksNativeAdapter = KsNativeAdapter.this;
                ksNativeAdapter.showLog(ksNativeAdapter.OooO00o, "express onError code:" + i + ",msg:" + str);
                o000O00 o000o00 = KsNativeAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) KsNativeAdapter.this.nativeInfo));
                }
            }

            @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
            public void onFeedAdLoad(List<KsFeedAd> list) {
                KsNativeAdapter ksNativeAdapter = KsNativeAdapter.this;
                ksNativeAdapter.showLog(ksNativeAdapter.OooO00o, "onNativeAdLoad ");
                if (list == null || list.size() == 0) {
                    o000O00 o000o00 = KsNativeAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg).setInfo((Object) KsNativeAdapter.this.nativeInfo));
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                KsNativeExpressAd ksNativeExpressAd = new KsNativeExpressAd(KsNativeAdapter.this.OooO0OO.get(), list.get(0), KsNativeAdapter.this.nativeInfo);
                KsNativeAdapter.this.customNativeAd = ksNativeExpressAd;
                arrayList.add(ksNativeExpressAd);
                if (KsNativeAdapter.this.nativeInfo.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                    KsNativeAdapter ksNativeAdapter2 = KsNativeAdapter.this;
                    ksNativeAdapter2.showLog(ksNativeAdapter2.OooO00o, "price:" + list.get(0).getECPM());
                    KsNativeAdapter.this.nativeInfo.setBiddingEcpm(list.get(0).getECPM());
                }
                KsNativeAdapter ksNativeAdapter3 = KsNativeAdapter.this;
                o0OoOo0<UMNCustomNativeAdapter> o0oooo0 = ksNativeAdapter3.nativeInfo;
                o0oooo0.OooO00o = arrayList;
                o000O00 o000o002 = ksNativeAdapter3.loadListener;
                if (o000o002 != null) {
                    o000o002.onAdCacheSuccess(o0oooo0);
                }
            }
        });
    }

    public void loadNative(UMNNativeParams uMNNativeParams) {
        Context context = this.OooO0OO.get();
        o0000O o0000o = this.mBaseAdConfig;
        o0OOOO00 o0oooo00 = o0000o.OooO00o;
        KsNativeAd ksNativeAd = new KsNativeAd(context, o0oooo00.OooO0o0, "", o0000o.OooOOOO, o0oooo00);
        this.customNativeAd = ksNativeAd;
        ksNativeAd.loadAd("3", this.nativeInfo, this.loadListener);
    }
}
