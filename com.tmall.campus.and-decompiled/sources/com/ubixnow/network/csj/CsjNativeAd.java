package com.ubixnow.network.csj;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ComplianceInfo;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTImage;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.mediation.p831ad.MediationViewBinder;
import com.p1574uc.webview.export.media.MessageID;
import com.ubixnow.adtype.nativead.api.UMNNativeMaterial;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd;
import com.ubixnow.core.bean.UMNNativeExtraInfo;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00o0;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class CsjNativeAd extends UMNCustomNativeAd {
    private final String OooO00o = "-----" + CsjNativeAd.class.getSimpleName();
    public AdSlot OooO0O0;
    public TTAdNative OooO0OO;
    public TTFeedAd OooO0Oo;
    public Activity OooO0o;
    private WeakReference<Context> OooO0o0;

    public CsjNativeAd(Context context, UMNNativeParams uMNNativeParams, String str, o0OoOo0 o0oooo0) {
        this.OooO0o0 = new WeakReference<>(context);
        if (!uMNNativeParams.cacheAd && (context instanceof Activity)) {
            this.OooO0o = (Activity) context;
        }
        this.configInfo = o0oooo0;
        int i = uMNNativeParams.width;
        i = i <= 0 ? -1 : i;
        int i2 = uMNNativeParams.height;
        i2 = i2 <= 0 ? -2 : i2;
        if (i <= 0 || i2 <= 0) {
            i = 640;
            i2 = 320;
        }
        this.OooO0OO = TTAdSdk.getAdManager().createAdNative(context.getApplicationContext());
        this.OooO0O0 = new AdSlot.Builder().setCodeId(str).setAdCount(1).setImageAcceptedSize(i, i2).build();
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000OO
    public void destroy() {
        showLog(this.OooO00o, "destroy");
        TTFeedAd tTFeedAd = this.OooO0Oo;
        if (tTFeedAd != null) {
            tTFeedAd.destroy();
        }
        this.OooO0o0.clear();
        this.OooO0o = null;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public View getAdMediaView(Object... objArr) {
        try {
            return this.OooO0Oo.getAdView();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return null;
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd
    public View getShakeView(View view) {
        return getNativeShakeView(BaseUtils.getContext());
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public boolean isNativeExpress() {
        return false;
    }

    public void loadAd(final String str, final o0OoOo0 o0oooo0, final o000O00 o000o00) {
        this.loadListener = o000o00;
        this.OooO0OO.loadFeedAd(this.OooO0O0, new TTAdNative.FeedAdListener() { // from class: com.ubixnow.network.csj.CsjNativeAd.1
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
            public void onError(int i, String str2) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, " onError " + str2);
                o000O00 o000o002 = o000o00;
                if (o000o002 != null) {
                    o000o002.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str2).setInfo((Object) o0oooo0));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
            public void onFeedAdLoad(List<TTFeedAd> list) {
                if (list != null) {
                    try {
                        if (list.size() > 0) {
                            CsjNativeAd.this.OooO0Oo = list.get(0);
                            try {
                                if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                                    o0oooo0.csjPriceMethod = "1";
                                    int integerValue = CsjNativeAd.this.getIntegerValue(list.get(0).getMediationManager().getBestEcpm().getEcpm());
                                    CsjNativeAd csjNativeAd = CsjNativeAd.this;
                                    csjNativeAd.showLog(csjNativeAd.OooO00o, "price:" + integerValue);
                                    if (integerValue <= 0) {
                                        integerValue = (int) CsjUtils.getBestPriceInCacheNew(CsjNativeAd.this.OooO0Oo, o0oooo0);
                                        CsjNativeAd csjNativeAd2 = CsjNativeAd.this;
                                        csjNativeAd2.showLog(csjNativeAd2.OooO00o, "price1:" + integerValue);
                                    }
                                    o0oooo0.setBiddingEcpm(integerValue);
                                }
                            } catch (Exception e) {
                                oO00o00O.OooO00o(e);
                            }
                            CsjNativeAd csjNativeAd3 = CsjNativeAd.this;
                            csjNativeAd3.showLog(csjNativeAd3.OooO00o, "onFeedAdLoad");
                            if (CsjNativeAd.this.OooO0Oo.getMediationManager().isExpress()) {
                                if (CsjNativeAd.this.loadListener != null) {
                                    o0oooo0.nativeException = 3;
                                    CsjNativeAd.this.loadListener.onAdCacheSuccess(o0oooo0);
                                    return;
                                }
                                return;
                            }
                            CsjNativeAd csjNativeAd4 = CsjNativeAd.this;
                            csjNativeAd4.setAdData(csjNativeAd4.OooO0Oo);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(CsjNativeAd.this);
                            o0oooo0.OooO00o = arrayList;
                            CsjNativeAd.this.loadCallback(((CsjNativeAd) arrayList.get(0)).getAdType() == "1", str, 17);
                        }
                    } catch (Exception e2) {
                        oO00o00O.OooO00o(e2);
                    }
                }
            }
        });
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public void regist(ViewGroup viewGroup, UMNNativeExtraInfo uMNNativeExtraInfo) {
        Activity activity;
        if (viewGroup == null || viewGroup.getContext() == null || !(viewGroup.getContext() instanceof Activity)) {
            WeakReference<Context> weakReference = this.OooO0o0;
            if (weakReference == null || weakReference.get() == null || !(this.OooO0o0.get() instanceof Activity)) {
                activity = this.OooO0o;
                if (activity == null) {
                    activity = null;
                }
            } else {
                activity = (Activity) this.OooO0o0.get();
            }
        } else {
            activity = (Activity) viewGroup.getContext();
        }
        if (this.OooO0Oo == null || uMNNativeExtraInfo.getClickViewList() == null || activity == null) {
            showLog(this.OooO00o, "getClickViewList 为null");
            return;
        }
        this.OooO0Oo.registerViewForInteraction(activity, viewGroup, uMNNativeExtraInfo.getClickViewList(), uMNNativeExtraInfo.getCreativeClickViewList(), (List<View>) null, new TTNativeAd.AdInteractionListener() { // from class: com.ubixnow.network.csj.CsjNativeAd.3
            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
            public void onAdClicked(View view, TTNativeAd tTNativeAd) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onAdClicked");
                CsjNativeAd.this.notifyAdClicked();
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
            public void onAdCreativeClick(View view, TTNativeAd tTNativeAd) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onAdCreativeClick");
                CsjNativeAd.this.notifyAdClicked();
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
            public void onAdShow(TTNativeAd tTNativeAd) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onAdShow");
                CsjNativeAd.this.notifyAdExposure();
            }
        }, new MediationViewBinder.Builder(1).build());
        this.OooO0Oo.setVideoAdListener(new TTFeedAd.VideoAdListener() { // from class: com.ubixnow.network.csj.CsjNativeAd.4
            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onProgressUpdate(long j, long j2) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onVideoAdComplete(TTFeedAd tTFeedAd) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onVideoAdComplete");
                CsjNativeAd.this.notifyAdVideoEnd();
            }

            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onVideoAdContinuePlay(TTFeedAd tTFeedAd) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onVideoAdContinuePlay");
            }

            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onVideoAdPaused(TTFeedAd tTFeedAd) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onVideoAdPaused");
            }

            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onVideoAdStartPlay(TTFeedAd tTFeedAd) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onVideoAdStartPlay");
                CsjNativeAd.this.notifyAdVideoStart();
            }

            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onVideoError(int i, int i2) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onVideoError");
                CsjNativeAd.this.notifyAdVideoError();
            }

            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onVideoLoad(TTFeedAd tTFeedAd) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onVideoLoad");
            }
        });
        this.OooO0Oo.setDislikeCallback(activity, new TTAdDislike.DislikeInteractionCallback() { // from class: com.ubixnow.network.csj.CsjNativeAd.5
            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onCancel() {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onCancel");
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onSelected(int i, String str, boolean z) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onDislikeClicked");
                CsjNativeAd.this.notifyAdDislikeClick();
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onShow() {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, MessageID.onShow);
            }
        });
        this.OooO0Oo.setDownloadListener(new TTAppDownloadListener() { // from class: com.ubixnow.network.csj.CsjNativeAd.6
            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onDownloadActive(long j, long j2, String str, String str2) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onDownloadFailed(long j, long j2, String str, String str2) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onDownloadFailed");
                CsjNativeAd.this.apkDownloadFailed();
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onDownloadFinished(long j, String str, String str2) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onDownloadFinished");
                CsjNativeAd.this.apkDownloadFinished();
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onDownloadPaused(long j, long j2, String str, String str2) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onDownloadPaused");
                CsjNativeAd.this.apkDownloadPaused(0);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onIdle() {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onIdle");
                CsjNativeAd.this.apkDownloadIdle();
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onInstalled(String str, String str2) {
                CsjNativeAd csjNativeAd = CsjNativeAd.this;
                csjNativeAd.showLog(csjNativeAd.OooO00o, "onInstalled");
                CsjNativeAd.this.apkInstall();
            }
        });
    }

    public void setAdData(TTFeedAd tTFeedAd) {
        if (tTFeedAd.getComplianceInfo() == null || TextUtils.isEmpty(tTFeedAd.getComplianceInfo().getAppName())) {
            this.configInfo.feedbackMaterialBean = new o00O00o0(tTFeedAd.getTitle(), tTFeedAd.getSource());
        } else {
            this.configInfo.feedbackMaterialBean = new o00O00o0(tTFeedAd.getTitle(), tTFeedAd.getComplianceInfo().getAppName());
        }
        setTitle(tTFeedAd.getTitle());
        setAdSource("穿山甲广告");
        setDescriptionText(tTFeedAd.getDescription());
        List<TTImage> imageList = tTFeedAd.getImageList();
        ArrayList arrayList = new ArrayList();
        if (imageList != null && imageList.size() > 0) {
            Iterator<TTImage> it = imageList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getImageUrl());
            }
            setMainImageUrl((String) arrayList.get(0));
            setMainImgHeight(imageList.get(0).getHeight());
            setMainImgWidth(imageList.get(0).getWidth());
        }
        setImageUrlList(arrayList);
        setIconImageUrl(tTFeedAd.getIcon().getImageUrl());
        if (tTFeedAd.getImageMode() == 5 || tTFeedAd.getImageMode() == 15) {
            this.mAdSourceType = "1";
        } else {
            this.mAdSourceType = "2";
        }
        setAdType(this.mAdSourceType);
        if (tTFeedAd.getInteractionType() == 4) {
            setNativeInteractionType(1);
        }
        if (tTFeedAd.getCustomVideo() != null) {
            setVideoUrl(tTFeedAd.getCustomVideo().getVideoUrl());
        }
        setButtonText(tTFeedAd.getButtonText());
        if (tTFeedAd.getComplianceInfo() != null) {
            final ComplianceInfo complianceInfo = tTFeedAd.getComplianceInfo();
            this.downloadAppinfo = new UMNNativeMaterial.DownloadAppinfo() { // from class: com.ubixnow.network.csj.CsjNativeAd.2
                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
                public String getAppName() {
                    return complianceInfo.getAppName();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
                public String getAppPublisher() {
                    return complianceInfo.getDeveloperName();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
                public long getAppSize() {
                    return 0L;
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
                public String getAppVersionName() {
                    return complianceInfo.getAppVersion();
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
                public String getFunctionUrl() {
                    try {
                        String functionDescUrl = complianceInfo.getFunctionDescUrl();
                        return functionDescUrl == null ? "" : functionDescUrl;
                    } catch (Exception unused) {
                        return "";
                    }
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
                public String getPermissionUrl() {
                    try {
                        return complianceInfo.getPermissionUrl();
                    } catch (Throwable unused) {
                        return "";
                    }
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
                public String getPrivacyAgreementUrl() {
                    return complianceInfo.getPrivacyUrl();
                }
            };
        }
    }
}
