package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bumptech.glide.Glide;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener;
import com.p1274qq.p1275e.ads.banner2.UnifiedBannerView;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialAD;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener;
import com.p1274qq.p1275e.ads.nativ.ADSize;
import com.p1274qq.p1275e.ads.nativ.MediaView;
import com.p1274qq.p1275e.ads.nativ.NativeADEventListener;
import com.p1274qq.p1275e.ads.nativ.NativeADMediaListener;
import com.p1274qq.p1275e.ads.nativ.NativeADUnifiedListener;
import com.p1274qq.p1275e.ads.nativ.NativeExpressAD;
import com.p1274qq.p1275e.ads.nativ.NativeExpressADView;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedAD;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData;
import com.p1274qq.p1275e.ads.nativ.widget.NativeAdContainer;
import com.p1274qq.p1275e.ads.rewardvideo.RewardVideoAD;
import com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener;
import com.p1274qq.p1275e.ads.splash.SplashAD;
import com.p1274qq.p1275e.ads.splash.SplashADListener;
import com.p1274qq.p1275e.comm.managers.GDTAdSdk;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import com.p1274qq.p1275e.comm.managers.status.SDKStatus;
import com.p1274qq.p1275e.comm.util.AdError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.adex.GDTDownloadListener;
import p007cj.mobile.constants.RenderAdInfo;
import p007cj.mobile.listener.CJBannerListener;
import p007cj.mobile.listener.CJFullListener;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJMediaListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRenderListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.listener.CJVideoFlowListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.SPUtils;
import p007cj.mobile.utils.Utils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class TencentSDK {
    public int adType;
    public String adTypeStr;
    public UnifiedBannerView bannerAd;
    public CJSplashListener cjListener;
    public String cjPosId;
    public Context context;
    public int deduct;
    public NativeUnifiedADData drawAdData;
    public String extend;
    public UnifiedInterstitialAD fullScoreen;
    public UnifiedInterstitialAD interstitialAD;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isError;
    public boolean isServiceShow;
    public boolean isSplashRender;
    public NewLoadItemListener listener;
    public NativeExpressADView nativeExpressADView;
    public NativeUnifiedAD nativeUnifiedAD;
    public NativeUnifiedADData nativeUnifiedADData;
    public NativeUnifiedAD nativeUnifiedSplashAD;
    public String posId;
    public int priceCpm;
    public String requestId;
    public RewardVideoAD rewardVideoAD;
    public SplashAD splashAD;
    public String userId;
    public View videoFlowView;
    public final String plat = "gdt";
    public int autoPlay = 0;
    public boolean isCloseClick = false;
    public boolean isVideoSound = false;
    public int splashTime = 5;
    public RenderAdInfo renderAdInfo = new RenderAdInfo();
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.TencentSDK.17
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (TencentSDK.this.isCallBack) {
                return;
            }
            TencentSDK.this.isError = true;
            TencentSDK.this.isCallBack = true;
            LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str + "----timeOut");
            HttpUtils.httpTaskError("gdt", str, TencentSDK.this.requestId, "timeOut");
            if (TencentSDK.this.listener != null) {
                TencentSDK.this.listener.onError("gdt", str);
            }
        }
    };

    public static /* synthetic */ int access$1010(TencentSDK tencentSDK) {
        int i = tencentSDK.splashTime;
        tencentSDK.splashTime = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBean(NativeUnifiedADData nativeUnifiedADData) {
        this.renderAdInfo.setTitle(nativeUnifiedADData.getTitle());
        this.renderAdInfo.setDesc(nativeUnifiedADData.getDesc());
        this.renderAdInfo.setImgListUrls(nativeUnifiedADData.getImgList());
        this.renderAdInfo.setImgHeight(nativeUnifiedADData.getPictureHeight());
        this.renderAdInfo.setImgWidth(nativeUnifiedADData.getPictureWidth());
        this.renderAdInfo.setImgUrl(nativeUnifiedADData.getImgUrl());
        this.renderAdInfo.setAdIconUrl("https://static.wxcjgg.cn/assets/images/logo/plat_logo/ly_gdt_icon.png");
        int adPatternType = nativeUnifiedADData.getAdPatternType();
        if (adPatternType == 4 || adPatternType == 1) {
            this.renderAdInfo.setAdType(1);
        } else if (adPatternType == 3) {
            this.renderAdInfo.setAdType(2);
        } else if (adPatternType == 2) {
            this.renderAdInfo.setAdType(3);
        }
        this.renderAdInfo.setButtonText(nativeUnifiedADData.getButtonText());
        if (nativeUnifiedADData.getAppMiitInfo() != null) {
            this.renderAdInfo.setAppName(nativeUnifiedADData.getAppMiitInfo().getAppName());
            this.renderAdInfo.setAppAuthorName(nativeUnifiedADData.getAppMiitInfo().getAuthorName());
            this.renderAdInfo.setAppVersionName(nativeUnifiedADData.getAppMiitInfo().getVersionName());
        }
        this.renderAdInfo.setAppIconUrl(nativeUnifiedADData.getIconUrl());
    }

    public void biddingFail(int i, boolean z, String str) {
        NativeUnifiedADData nativeUnifiedADData;
        if (this.isBidding) {
            HashMap map = new HashMap();
            map.put("expectCostPrice", Integer.valueOf(i));
            if (this.isError) {
                map.put("lossReason", 2);
            } else {
                map.put("lossReason", 1);
            }
            map.put("adnId", str.equals("gdt") ? z ? "4" : "1" : "2");
            int i2 = this.adType;
            if (i2 == AdType.Reward) {
                RewardVideoAD rewardVideoAD = this.rewardVideoAD;
                if (rewardVideoAD != null) {
                    rewardVideoAD.sendLossNotification(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.Splash) {
                SplashAD splashAD = this.splashAD;
                if (splashAD != null) {
                    splashAD.sendLossNotification(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.Interstitial) {
                UnifiedInterstitialAD unifiedInterstitialAD = this.interstitialAD;
                if (unifiedInterstitialAD != null) {
                    unifiedInterstitialAD.sendLossNotification(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.VideoFlow) {
                NativeUnifiedADData nativeUnifiedADData2 = this.drawAdData;
                if (nativeUnifiedADData2 != null) {
                    nativeUnifiedADData2.sendLossNotification(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.Banner) {
                UnifiedBannerView unifiedBannerView = this.bannerAd;
                if (unifiedBannerView != null) {
                    unifiedBannerView.sendLossNotification(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.NativeExpress) {
                NativeExpressADView nativeExpressADView = this.nativeExpressADView;
                if (nativeExpressADView != null) {
                    nativeExpressADView.sendLossNotification(map);
                    return;
                }
                return;
            }
            if (i2 != AdType.RenderNative || (nativeUnifiedADData = this.nativeUnifiedADData) == null) {
                return;
            }
            nativeUnifiedADData.sendLossNotification(map);
        }
    }

    public void biddingSuccess(int i) {
        NativeUnifiedADData nativeUnifiedADData;
        if (this.isBidding) {
            HashMap map = new HashMap();
            map.put("expectCostPrice", Integer.valueOf(this.priceCpm));
            map.put("highestLossPrice", Integer.valueOf(i));
            int i2 = this.adType;
            if (i2 == AdType.Reward) {
                RewardVideoAD rewardVideoAD = this.rewardVideoAD;
                if (rewardVideoAD != null) {
                    rewardVideoAD.sendWinNotification(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.Splash) {
                SplashAD splashAD = this.splashAD;
                if (splashAD != null) {
                    splashAD.sendWinNotification(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.Interstitial) {
                UnifiedInterstitialAD unifiedInterstitialAD = this.interstitialAD;
                if (unifiedInterstitialAD != null) {
                    unifiedInterstitialAD.sendWinNotification(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.VideoFlow) {
                NativeUnifiedADData nativeUnifiedADData2 = this.drawAdData;
                if (nativeUnifiedADData2 != null) {
                    nativeUnifiedADData2.sendWinNotification(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.Banner) {
                UnifiedBannerView unifiedBannerView = this.bannerAd;
                if (unifiedBannerView != null) {
                    unifiedBannerView.sendWinNotification(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.NativeExpress) {
                NativeExpressADView nativeExpressADView = this.nativeExpressADView;
                if (nativeExpressADView != null) {
                    nativeExpressADView.sendWinNotification(map);
                    return;
                }
                return;
            }
            if (i2 != AdType.RenderNative || (nativeUnifiedADData = this.nativeUnifiedADData) == null) {
                return;
            }
            nativeUnifiedADData.sendWinNotification(map);
        }
    }

    public void bindMediaView(Context context, ViewGroup viewGroup, final CJMediaListener cJMediaListener) {
        MediaView mediaView = new MediaView(context);
        viewGroup.addView(mediaView);
        this.nativeUnifiedADData.bindMediaView(mediaView, new VideoOption.Builder().setAutoPlayMuted(!this.isVideoSound).setDetailPageMuted(false).setEnableDetailPage(false).setNeedCoverImage(true).setNeedProgressBar(false).setAutoPlayPolicy(1).build(), new NativeADMediaListener() { // from class: cj.mobile.ad.TencentSDK.21
            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoClicked() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoClicked();
                }
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoCompleted() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoCompleted();
                }
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoError(AdError adError) {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoError(adError.getErrorCode() + "", adError.getErrorMsg());
                }
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoInit() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoInit();
                }
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoLoaded(int i) {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoLoaded(i);
                }
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoLoading() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoLoading();
                }
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoPause() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoPause();
                }
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoReady() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoReady();
                }
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoResume() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoResume();
                }
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoStart() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoStart();
                }
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoStop() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoStop();
                }
            }
        });
        this.nativeUnifiedADData.startVideo();
    }

    public View bindRenderView(Context context, ViewGroup viewGroup, List<View> list) {
        NativeAdContainer nativeAdContainer = new NativeAdContainer(context);
        if (viewGroup.getParent() != null) {
            ((ViewGroup) viewGroup.getParent()).removeView(viewGroup);
        }
        nativeAdContainer.addView(viewGroup);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.width = 0;
        layoutParams.height = 0;
        this.nativeUnifiedADData.bindAdToView(context, nativeAdContainer, layoutParams, list);
        return nativeAdContainer;
    }

    public void destroyBanner() {
        UnifiedBannerView unifiedBannerView = this.bannerAd;
        if (unifiedBannerView != null) {
            unifiedBannerView.destroy();
        }
    }

    public void destroyFullScoreen() {
        UnifiedInterstitialAD unifiedInterstitialAD = this.fullScoreen;
        if (unifiedInterstitialAD != null) {
            unifiedInterstitialAD.destroy();
        }
    }

    public void destroyInformation() {
        NativeExpressADView nativeExpressADView = this.nativeExpressADView;
        if (nativeExpressADView != null) {
            nativeExpressADView.destroy();
        }
    }

    public void destroyInterstitial() {
        UnifiedInterstitialAD unifiedInterstitialAD = this.interstitialAD;
        if (unifiedInterstitialAD != null) {
            unifiedInterstitialAD.destroy();
        }
    }

    public void destroyRenderNative() {
        NativeUnifiedADData nativeUnifiedADData = this.nativeUnifiedADData;
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.destroy();
        }
    }

    public void destroyReward() {
        if (this.rewardVideoAD != null) {
            this.rewardVideoAD = null;
        }
    }

    public void destroySplash() {
    }

    public void destroyVideoFlow() {
        NativeUnifiedADData nativeUnifiedADData = this.drawAdData;
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.destroy();
        }
    }

    public View getNativeExpressView() {
        return this.nativeExpressADView;
    }

    public int getPriceCpm() {
        return this.priceCpm;
    }

    public RenderAdInfo getRenderAdInfo() {
        return this.renderAdInfo;
    }

    public NativeUnifiedADData getRenderNativeData() {
        return this.nativeUnifiedADData;
    }

    public View getSplashLandscape(final Activity activity, boolean z) {
        NativeAdContainer nativeAdContainer = new NativeAdContainer(activity);
        final View viewInflate = View.inflate(activity, C1244R.layout.ly_view_gdt_splash_landscape, null);
        nativeAdContainer.addView(viewInflate);
        ImageView imageView = (ImageView) viewInflate.findViewById(C1244R.id.f170iv);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(C1244R.id.f169fl);
        TextView textView = (TextView) viewInflate.findViewById(C1244R.id.tv_click);
        final TextView textView2 = (TextView) viewInflate.findViewById(C1244R.id.tv_time);
        textView2.setText("跳过  " + this.splashTime);
        this.handler.postDelayed(new Runnable() { // from class: cj.mobile.ad.TencentSDK.6
            @Override // java.lang.Runnable
            public void run() {
                Activity activity2 = activity;
                if (activity2 == null || activity2.isDestroyed() || activity.isFinishing()) {
                    return;
                }
                if (viewInflate.getGlobalVisibleRect(new Rect()) && viewInflate.hasWindowFocus()) {
                    TencentSDK.access$1010(TencentSDK.this);
                }
                LogUtils.logV("splash_native-gdt", "time:" + TencentSDK.this.splashTime);
                if (TencentSDK.this.splashTime < 0) {
                    TencentSDK.this.cjListener.onClose();
                    return;
                }
                textView2.setText("跳过  " + TencentSDK.this.splashTime + "s");
                TencentSDK.this.handler.postDelayed(this, 1000L);
            }
        }, 1000L);
        imageView.setVisibility(8);
        frameLayout.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        arrayList.add(textView);
        if (this.isCloseClick) {
            arrayList.add(textView2);
        } else {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.TencentSDK.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TencentSDK.this.cjListener.onClose();
                }
            });
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 85;
        this.nativeUnifiedADData.bindAdToView(activity, nativeAdContainer, layoutParams, arrayList);
        if (z) {
            frameLayout.setVisibility(0);
            frameLayout.removeAllViews();
            MediaView mediaView = new MediaView(activity);
            VideoOption videoOptionBuild = new VideoOption.Builder().setAutoPlayMuted(true).setDetailPageMuted(false).setEnableDetailPage(false).setNeedCoverImage(true).setNeedProgressBar(false).setAutoPlayPolicy(1).build();
            frameLayout.addView(mediaView);
            this.nativeUnifiedADData.bindMediaView(mediaView, videoOptionBuild, new NativeADMediaListener() { // from class: cj.mobile.ad.TencentSDK.8
                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoClicked() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoCompleted() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoError(AdError adError) {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoInit() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoLoaded(int i) {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoLoading() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoPause() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoReady() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoResume() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoStart() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoStop() {
                }
            });
            this.nativeUnifiedADData.startVideo();
        } else {
            imageView.setVisibility(0);
            if (activity != null) {
                Glide.with(this.context).load(this.nativeUnifiedADData.getImgUrl()).into(imageView);
            }
        }
        return nativeAdContainer;
    }

    public View getSplashVertical(final Activity activity, boolean z) {
        final NativeAdContainer nativeAdContainer = new NativeAdContainer(activity);
        final View viewInflate = View.inflate(activity, C1244R.layout.ly_view_gdt_splash_vertical, null);
        nativeAdContainer.addView(viewInflate);
        ImageView imageView = (ImageView) viewInflate.findViewById(C1244R.id.f170iv);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(C1244R.id.f169fl);
        TextView textView = (TextView) viewInflate.findViewById(C1244R.id.tv_click);
        final TextView textView2 = (TextView) viewInflate.findViewById(C1244R.id.tv_time);
        textView2.setText("跳过  " + this.splashTime);
        this.handler.postDelayed(new Runnable() { // from class: cj.mobile.ad.TencentSDK.9
            @Override // java.lang.Runnable
            public void run() {
                Activity activity2 = activity;
                if (activity2 == null || activity2.isDestroyed() || activity.isFinishing()) {
                    return;
                }
                if (viewInflate.getGlobalVisibleRect(new Rect()) && viewInflate.hasWindowFocus()) {
                    TencentSDK.access$1010(TencentSDK.this);
                }
                LogUtils.logV("splash_native-gdt", "time:" + TencentSDK.this.splashTime);
                if (TencentSDK.this.splashTime < 0) {
                    if (nativeAdContainer.isShown()) {
                        TencentSDK.this.cjListener.onClose();
                        return;
                    }
                    return;
                }
                textView2.setText("跳过  " + TencentSDK.this.splashTime + "s");
                TencentSDK.this.handler.postDelayed(this, 1000L);
            }
        }, 1000L);
        imageView.setVisibility(8);
        frameLayout.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        arrayList.add(textView);
        if (this.isCloseClick) {
            arrayList.add(textView2);
        } else {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.TencentSDK.10
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TencentSDK.this.cjListener.onClose();
                }
            });
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 85;
        this.nativeUnifiedADData.bindAdToView(activity, nativeAdContainer, layoutParams, arrayList);
        if (z) {
            frameLayout.setVisibility(0);
            frameLayout.removeAllViews();
            MediaView mediaView = new MediaView(activity);
            VideoOption videoOptionBuild = new VideoOption.Builder().setAutoPlayMuted(true).setDetailPageMuted(false).setEnableDetailPage(false).setNeedCoverImage(true).setNeedProgressBar(false).setAutoPlayPolicy(1).build();
            frameLayout.addView(mediaView);
            this.nativeUnifiedADData.bindMediaView(mediaView, videoOptionBuild, new NativeADMediaListener() { // from class: cj.mobile.ad.TencentSDK.11
                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoClicked() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoCompleted() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoError(AdError adError) {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoInit() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoLoaded(int i) {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoLoading() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoPause() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoReady() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoResume() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoStart() {
                }

                @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                public void onVideoStop() {
                }
            });
            this.nativeUnifiedADData.startVideo();
        } else {
            imageView.setVisibility(0);
            if (activity != null) {
                Glide.with(this.context).load(this.nativeUnifiedADData.getImgUrl()).into(imageView);
            }
        }
        return nativeAdContainer;
    }

    public View getVideoFlowView() {
        return this.videoFlowView;
    }

    public void init(final Context context, final String str) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TencentSDK.1
            @Override // java.lang.Runnable
            public void run() {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                TencentSDK.this.privacyCompliance(Common.privacyCompliance);
                TencentSDK.this.isCanUseAppList(Common.isCanUseAppList);
                TencentSDK.this.offPersonal(Common.offPersonal);
                if (!Common.isOpenShake) {
                    HashMap map = new HashMap();
                    map.put("shakable", "0");
                    GlobalSetting.setExtraUserData(map);
                }
                GDTAdSdk.initWithoutStart(context, str);
                GDTAdSdk.start(new GDTAdSdk.OnStartListener() { // from class: cj.mobile.ad.TencentSDK.1.1
                    @Override // com.qq.e.comm.managers.GDTAdSdk.OnStartListener
                    public void onStartFailed(Exception exc) {
                        Common.isInitSuccessGDT = 2;
                        LogUtils.logV("init-gdt", "error-version-" + SDKStatus.getIntegrationSDKVersion());
                    }

                    @Override // com.qq.e.comm.managers.GDTAdSdk.OnStartListener
                    public void onStartSuccess() {
                        Common.isInitSuccessGDT = 1;
                        LogUtils.logV("init-gdt", "success-version-" + SDKStatus.getIntegrationSDKVersion() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                });
            }
        });
    }

    public void isCanUseAppList(boolean z) {
        if (z) {
            return;
        }
        GlobalSetting.setEnableCollectAppInstallStatus(false);
    }

    public void loadBanner(final Activity activity, final String str, final String str2, final String str3, final CJBannerListener cJBannerListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest("gdt", str3, str2);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.posId = str3;
        this.context = activity;
        this.adType = AdType.Banner;
        this.adTypeStr = "banner";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "gdt-" + str3);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            UnifiedBannerView unifiedBannerView = new UnifiedBannerView(activity, str3, new UnifiedBannerADListener() { // from class: cj.mobile.ad.TencentSDK.12
                @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
                public void onADClicked() {
                    HttpUtils.httpTaskClick(activity, str, "gdt", str3, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str2);
                    CJBannerListener cJBannerListener2 = cJBannerListener;
                    if (cJBannerListener2 != null) {
                        cJBannerListener2.onClick();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
                public void onADClosed() {
                    CJBannerListener cJBannerListener2 = cJBannerListener;
                    if (cJBannerListener2 != null) {
                        cJBannerListener2.onClose();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
                public void onADExposure() {
                    HttpUtils.httpTaskShow(activity, str, "gdt", str3, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str2, "", "", "");
                    CJBannerListener cJBannerListener2 = cJBannerListener;
                    if (cJBannerListener2 != null) {
                        cJBannerListener2.onShow();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
                public void onADLeftApplication() {
                }

                @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
                public void onADReceive() {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    if (TencentSDK.this.bannerAd == null) {
                        HttpUtils.httpTaskError("gdt", str3, str2, "ad=null");
                        LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str3 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("gdt", str3);
                            return;
                        }
                        return;
                    }
                    if (TencentSDK.this.isBidding) {
                        if (TencentSDK.this.bannerAd.getECPM() < TencentSDK.this.priceCpm) {
                            HttpUtils.httpTaskError("gdt", str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str3 + "-" + TencentSDK.this.bannerAd.getECPM() + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError("gdt", str3);
                                return;
                            }
                            return;
                        }
                        TencentSDK tencentSDK = TencentSDK.this;
                        tencentSDK.priceCpm = tencentSDK.bannerAd.getECPM();
                    }
                    TencentSDK tencentSDK2 = TencentSDK.this;
                    tencentSDK2.priceCpm = (int) (((double) tencentSDK2.priceCpm) * (((double) (10000 - TencentSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("gdt", TencentSDK.this.priceCpm, TencentSDK.this.deduct, str3, str2, "", "");
                    TencentSDK.this.bannerAd.setDownloadConfirmListener(GDTDownloadListener.listener);
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad("gdt", str3, TencentSDK.this.priceCpm);
                    }
                }

                @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
                public void onNoAD(AdError adError) {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError("gdt", str3, str2, Integer.valueOf(adError.getErrorCode()));
                    LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str3 + "-" + adError.getErrorCode() + "---" + adError.getErrorMsg());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError("gdt", str3);
                    }
                }
            });
            this.bannerAd = unifiedBannerView;
            unifiedBannerView.loadAD();
            this.bannerAd.setRefresh(0);
            return;
        }
        HttpUtils.httpTaskError("gdt", str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "gdt-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("gdt", str3);
        }
    }

    public void loadDrawInformation(final Activity activity, final String str, final String str2, final String str3, final CJVideoFlowListener cJVideoFlowListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str;
        String str4 = "videoFlow-load";
        if (this.isBidding) {
            str4 = "videoFlow-load-bidding";
        }
        LogUtils.logV(str4, "gdt-" + str);
        this.listener = newLoadItemListener;
        this.cjPosId = str3;
        this.requestId = str2;
        this.context = activity;
        this.adType = AdType.VideoFlow;
        this.adTypeStr = "videoFlow";
        HttpUtils.httpTaskRequest("gdt", str, str2);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            NativeUnifiedAD nativeUnifiedAD = new NativeUnifiedAD(activity, str, new NativeADUnifiedListener() { // from class: cj.mobile.ad.TencentSDK.19
                @Override // com.p1274qq.p1275e.ads.nativ.NativeADUnifiedListener
                public void onADLoaded(List<NativeUnifiedADData> list) {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    if (list == null || list.size() == 0) {
                        LogUtils.logV("VideoFlow", "gdt---size=0");
                        HttpUtils.httpTaskError("gdt", str, str2, "size=0");
                        newLoadItemListener.onError("gdt", str);
                        return;
                    }
                    TencentSDK.this.drawAdData = list.get(0);
                    if (TencentSDK.this.isBidding) {
                        if (TencentSDK.this.drawAdData.getECPM() < TencentSDK.this.priceCpm) {
                            HttpUtils.httpTaskError("gdt", str, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV("reward", "gdt-" + str + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError("gdt", str);
                                return;
                            }
                            return;
                        }
                        TencentSDK tencentSDK = TencentSDK.this;
                        tencentSDK.priceCpm = tencentSDK.drawAdData.getECPM();
                    }
                    TencentSDK tencentSDK2 = TencentSDK.this;
                    tencentSDK2.priceCpm = (int) (((double) tencentSDK2.priceCpm) * (((double) (10000 - TencentSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("gdt", TencentSDK.this.priceCpm, TencentSDK.this.deduct, str, str2, "", "");
                    MediaView mediaView = new MediaView(activity);
                    NativeAdContainer nativeAdContainer = new NativeAdContainer(activity);
                    nativeAdContainer.addView(mediaView);
                    TencentSDK.this.videoFlowView = LayoutInflater.from(activity).inflate(C1244R.layout.ly_gdt_draw, (ViewGroup) null);
                    ((RelativeLayout) TencentSDK.this.videoFlowView.findViewById(C1244R.id.rl_draw)).addView(nativeAdContainer);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) nativeAdContainer.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    nativeAdContainer.setLayoutParams(layoutParams);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) mediaView.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    mediaView.setLayoutParams(layoutParams2);
                    VideoOption videoOptionBuild = new VideoOption.Builder().setAutoPlayMuted(false).setDetailPageMuted(false).setEnableDetailPage(false).setNeedProgressBar(false).setAutoPlayPolicy(1).build();
                    TencentSDK.this.drawAdData.bindAdToView(activity, nativeAdContainer, null, null, null);
                    TencentSDK.this.drawAdData.setDownloadConfirmListener(GDTDownloadListener.listener);
                    TencentSDK.this.drawAdData.bindMediaView(mediaView, videoOptionBuild, new NativeADMediaListener() { // from class: cj.mobile.ad.TencentSDK.19.1
                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                        public void onVideoClicked() {
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                        public void onVideoCompleted() {
                            C186419 c186419 = C186419.this;
                            cJVideoFlowListener.onVideoCompleted(TencentSDK.this.videoFlowView);
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                        public void onVideoError(AdError adError) {
                            LogUtils.logV("VideoFlow", "gdt" + adError.getErrorCode() + "---" + adError.getErrorMsg());
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                        public void onVideoInit() {
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                        public void onVideoLoaded(int i) {
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                        public void onVideoLoading() {
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                        public void onVideoPause() {
                            C186419 c186419 = C186419.this;
                            cJVideoFlowListener.onVideoPaused(TencentSDK.this.videoFlowView);
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                        public void onVideoReady() {
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                        public void onVideoResume() {
                            C186419 c186419 = C186419.this;
                            cJVideoFlowListener.onVideoResume(TencentSDK.this.videoFlowView);
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                        public void onVideoStart() {
                            C186419 c186419 = C186419.this;
                            cJVideoFlowListener.onVideoStart(TencentSDK.this.videoFlowView);
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
                        public void onVideoStop() {
                        }
                    });
                    TencentSDK.this.drawAdData.setNativeAdEventListener(new NativeADEventListener() { // from class: cj.mobile.ad.TencentSDK.19.2
                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
                        public void onADClicked() {
                            C186419 c186419 = C186419.this;
                            HttpUtils.httpTaskClick(activity, str3, "gdt", str, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str2);
                            C186419 c1864192 = C186419.this;
                            cJVideoFlowListener.onClick(TencentSDK.this.videoFlowView);
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
                        public void onADError(AdError adError) {
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
                        public void onADExposed() {
                            C186419 c186419 = C186419.this;
                            HttpUtils.httpTaskShow(activity, str3, "gdt", str, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str2, "", "", "");
                            C186419 c1864192 = C186419.this;
                            cJVideoFlowListener.onShow(TencentSDK.this.videoFlowView);
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
                        public void onADStatusChanged() {
                        }
                    });
                    newLoadItemListener.onLoad("gdt", str, TencentSDK.this.priceCpm);
                }

                @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
                public void onNoAD(AdError adError) {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isError = true;
                    TencentSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError("gdt", str, str2, Integer.valueOf(adError.getErrorCode()));
                    LogUtils.logV("VideoFlow", "gdt-" + str + "-" + adError.getErrorCode() + "---" + adError.getErrorMsg());
                    newLoadItemListener.onError("gdt", str);
                }
            });
            nativeUnifiedAD.setMaxVideoDuration(60);
            nativeUnifiedAD.setMinVideoDuration(15);
            nativeUnifiedAD.loadData(1);
            return;
        }
        HttpUtils.httpTaskError("gdt", str, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "gdt-" + str + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("gdt", str);
        }
    }

    public void loadFull(final Activity activity, final String str, final String str2, final String str3, final CJFullListener cJFullListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str2;
        this.listener = newLoadItemListener;
        this.cjPosId = str3;
        this.requestId = str;
        this.context = activity;
        this.adType = AdType.FullScreen;
        this.adTypeStr = "fullScreen";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "gdt-" + str2);
        HttpUtils.httpTaskRequest("gdt", str2, str);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.fullScoreen = new UnifiedInterstitialAD(activity, str2, new UnifiedInterstitialADListener() { // from class: cj.mobile.ad.TencentSDK.14
                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADClicked() {
                    HttpUtils.httpTaskClick(activity, str3, "gdt", str2, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str);
                    CJFullListener cJFullListener2 = cJFullListener;
                    if (cJFullListener2 != null) {
                        cJFullListener2.onClick();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADClosed() {
                    CJFullListener cJFullListener2 = cJFullListener;
                    if (cJFullListener2 != null) {
                        cJFullListener2.onClose();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADExposure() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADLeftApplication() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADOpened() {
                    HttpUtils.httpTaskShow(activity, str3, "gdt", str2, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str, "", "", "");
                    CJFullListener cJFullListener2 = cJFullListener;
                    if (cJFullListener2 != null) {
                        cJFullListener2.onShow();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADReceive() {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    if (TencentSDK.this.fullScoreen == null) {
                        HttpUtils.httpTaskError("gdt", str2, str, "ad=null");
                        LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str2 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("gdt", str2);
                            return;
                        }
                        return;
                    }
                    if (TencentSDK.this.isBidding) {
                        if (TencentSDK.this.fullScoreen.getECPM() < TencentSDK.this.priceCpm) {
                            HttpUtils.httpTaskError("gdt", str2, str, "bidding-eCpm<后台设定");
                            LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str2 + "-" + TencentSDK.this.interstitialAD.getECPM() + "-bidding-eCpm<后台设定");
                            newLoadItemListener.onError("gdt", str2);
                            return;
                        }
                        TencentSDK tencentSDK = TencentSDK.this;
                        tencentSDK.priceCpm = tencentSDK.fullScoreen.getECPM();
                    }
                    TencentSDK tencentSDK2 = TencentSDK.this;
                    tencentSDK2.priceCpm = (int) (((double) tencentSDK2.priceCpm) * (((double) (10000 - TencentSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("gdt", TencentSDK.this.priceCpm, TencentSDK.this.deduct, str2, str, "", "");
                    if (TencentSDK.this.fullScoreen != null) {
                        TencentSDK.this.fullScoreen.setDownloadConfirmListener(GDTDownloadListener.listener);
                    }
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad("gdt", str2, TencentSDK.this.priceCpm);
                    }
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onNoAD(AdError adError) {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError("gdt", str2, str, Integer.valueOf(adError.getErrorCode()));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError("gdt", str2);
                    }
                    LogUtils.logV(TencentSDK.this.adTypeStr, "gdt" + adError.getErrorCode() + "---" + adError.getErrorMsg());
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onRenderFail() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onRenderSuccess() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onVideoCached() {
                }
            });
            this.fullScoreen.setMediaListener(new UnifiedInterstitialMediaListener() { // from class: cj.mobile.ad.TencentSDK.15
                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
                public void onVideoComplete() {
                    CJFullListener cJFullListener2 = cJFullListener;
                    if (cJFullListener2 != null) {
                        cJFullListener2.onVideoEnd();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
                public void onVideoError(AdError adError) {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
                public void onVideoInit() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
                public void onVideoLoading() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
                public void onVideoPageClose() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
                public void onVideoPageOpen() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
                public void onVideoPause() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
                public void onVideoReady(long j) {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialMediaListener
                public void onVideoStart() {
                }
            });
            this.fullScoreen.setVideoOption(new VideoOption.Builder().setAutoPlayMuted(false).build());
            this.fullScoreen.loadFullScreenAD();
            return;
        }
        HttpUtils.httpTaskError("gdt", str2, str, "context=null");
        LogUtils.logV(this.adTypeStr, "gdt-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("gdt", str2);
        }
    }

    public void loadInterstitial(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str;
        this.listener = newLoadItemListener;
        this.cjPosId = str3;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "gdt-" + str);
        HttpUtils.httpTaskRequest("gdt", str, str2);
        if (context == null) {
            HttpUtils.httpTaskError("gdt", str, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "gdt-" + str + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError("gdt", str);
                return;
            }
            return;
        }
        if (context instanceof Activity) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            UnifiedInterstitialAD unifiedInterstitialAD = new UnifiedInterstitialAD((Activity) context, str, new UnifiedInterstitialADListener() { // from class: cj.mobile.ad.TencentSDK.13
                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADClicked() {
                    HttpUtils.httpTaskClick(context, str3, "gdt", str, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str2);
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClick();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADClosed() {
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClose();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADExposure() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADLeftApplication() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADOpened() {
                    HttpUtils.httpTaskShow(context, str3, "gdt", str, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str2, "", "", "");
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onShow();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onADReceive() {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    if (TencentSDK.this.interstitialAD == null) {
                        HttpUtils.httpTaskError("gdt", str, str2, "ad=null");
                        LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("gdt", str);
                            return;
                        }
                        return;
                    }
                    if (TencentSDK.this.isBidding) {
                        if (TencentSDK.this.interstitialAD.getECPM() < TencentSDK.this.priceCpm) {
                            HttpUtils.httpTaskError("gdt", str, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str + "-" + TencentSDK.this.interstitialAD.getECPM() + "-bidding-eCpm<后台设定");
                            newLoadItemListener.onError("gdt", str);
                            return;
                        }
                        TencentSDK tencentSDK = TencentSDK.this;
                        tencentSDK.priceCpm = tencentSDK.interstitialAD.getECPM();
                    }
                    TencentSDK tencentSDK2 = TencentSDK.this;
                    tencentSDK2.priceCpm = (int) (((double) tencentSDK2.priceCpm) * (((double) (10000 - TencentSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("gdt", TencentSDK.this.priceCpm, TencentSDK.this.deduct, str, str2, "", "");
                    if (TencentSDK.this.interstitialAD != null) {
                        TencentSDK.this.interstitialAD.setDownloadConfirmListener(GDTDownloadListener.listener);
                    }
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad("gdt", str, TencentSDK.this.priceCpm);
                    }
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onNoAD(AdError adError) {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError("gdt", str, str2, Integer.valueOf(adError.getErrorCode()));
                    LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str + "-" + adError.getErrorCode() + "---" + adError.getErrorMsg());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError("gdt", str);
                    }
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onRenderFail() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onRenderSuccess() {
                }

                @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
                public void onVideoCached() {
                }
            });
            this.interstitialAD = unifiedInterstitialAD;
            unifiedInterstitialAD.loadAD();
            return;
        }
        HttpUtils.httpTaskError("gdt", str, str2, "context不属于Activity");
        LogUtils.logV(this.adTypeStr, "gdt-" + str + "-context不属于Activity");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("gdt", str);
        }
    }

    public void loadRenderNative(final Context context, final String str, final String str2, final String str3, final CJRenderListener cJRenderListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str;
        this.listener = newLoadItemListener;
        this.cjPosId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.RenderNative;
        this.adTypeStr = "renderNative";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        HttpUtils.httpTaskRequest("gdt", str, str3);
        LogUtils.logV(str4, "gdt-" + str);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            NativeUnifiedAD nativeUnifiedAD = new NativeUnifiedAD(context, str, new NativeADUnifiedListener() { // from class: cj.mobile.ad.TencentSDK.20
                @Override // com.p1274qq.p1275e.ads.nativ.NativeADUnifiedListener
                public void onADLoaded(List<NativeUnifiedADData> list) {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    TencentSDK.this.nativeUnifiedADData = list.get(0);
                    if (TencentSDK.this.nativeUnifiedADData == null) {
                        HttpUtils.httpTaskError("gdt", str, str3, "ad=null");
                        LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("gdt", str);
                            return;
                        }
                        return;
                    }
                    if (TencentSDK.this.isBidding) {
                        if (TencentSDK.this.nativeUnifiedADData.getECPM() < TencentSDK.this.priceCpm) {
                            HttpUtils.httpTaskError("gdt", str, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError("gdt", str);
                                return;
                            }
                            return;
                        }
                        TencentSDK tencentSDK = TencentSDK.this;
                        tencentSDK.priceCpm = tencentSDK.nativeUnifiedADData.getECPM();
                    }
                    TencentSDK tencentSDK2 = TencentSDK.this;
                    tencentSDK2.priceCpm = (int) (((double) tencentSDK2.priceCpm) * (((double) (10000 - TencentSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("gdt", TencentSDK.this.priceCpm, TencentSDK.this.deduct, str, str3, "", "");
                    TencentSDK.this.nativeUnifiedADData.setNativeAdEventListener(new NativeADEventListener() { // from class: cj.mobile.ad.TencentSDK.20.1
                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
                        public void onADClicked() {
                            C186620 c186620 = C186620.this;
                            HttpUtils.httpTaskClick(context, str2, "gdt", str, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str3);
                            cJRenderListener.onClick();
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
                        public void onADError(AdError adError) {
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
                        public void onADExposed() {
                            C186620 c186620 = C186620.this;
                            HttpUtils.httpTaskShow(context, str2, "gdt", str, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str3, "", "", "");
                            cJRenderListener.onShow();
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
                        public void onADStatusChanged() {
                        }
                    });
                    TencentSDK tencentSDK3 = TencentSDK.this;
                    tencentSDK3.setBean(tencentSDK3.nativeUnifiedADData);
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad("gdt", str, TencentSDK.this.priceCpm);
                    }
                }

                @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
                public void onNoAD(AdError adError) {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError("gdt", str, str3, Integer.valueOf(adError.getErrorCode()));
                    LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str + adError.getErrorCode() + "---" + adError.getErrorMsg());
                    newLoadItemListener.onError("gdt", str);
                }
            });
            this.nativeUnifiedAD = nativeUnifiedAD;
            nativeUnifiedAD.setMinVideoDuration(10);
            this.nativeUnifiedAD.loadData(1);
            return;
        }
        HttpUtils.httpTaskError("gdt", str, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "gdt-" + str + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("gdt", str);
        }
    }

    public void loadReward(final Context context, final String str, final String str2, final String str3, final CJRewardListener cJRewardListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str;
        String str4 = "reward-load";
        if (this.isBidding) {
            str4 = "reward-load-bidding";
        }
        LogUtils.logV(str4, "gdt-" + str);
        this.listener = newLoadItemListener;
        this.cjPosId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Reward;
        this.adTypeStr = "reward";
        HttpUtils.httpTaskRequest("gdt", str, str3);
        if (this.context != null) {
            this.isCallBack = false;
            RewardVideoAD rewardVideoAD = new RewardVideoAD(context, str, new RewardVideoADListener() { // from class: cj.mobile.ad.TencentSDK.16
                @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
                public void onADClick() {
                    HttpUtils.httpTaskClick(context, str2, "gdt", str, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str3);
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onClick();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
                public void onADClose() {
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onClose();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
                public void onADExpose() {
                    HttpUtils.httpTaskShow(context, str2, "gdt", str, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str3, "", "", "");
                    SPUtils.putGDTAddCount(context);
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onShow();
                        cJRewardListener.onVideoStart();
                    }
                    if (!TencentSDK.this.isServiceShow || TencentSDK.this.userId == null || TencentSDK.this.userId.equals("")) {
                        return;
                    }
                    Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TencentSDK.16.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused) {
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            String md5 = Utils.getMD5(str2 + str3 + jCurrentTimeMillis + TencentSDK.this.userId + Common.getSecret());
                            HttpUtils httpUtils = new HttpUtils();
                            C186116 c186116 = C186116.this;
                            httpUtils.httpRewardService(context, jCurrentTimeMillis, str2, TencentSDK.this.userId, TencentSDK.this.extend, str3, md5);
                        }
                    });
                }

                @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
                public void onADLoad() {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    if (TencentSDK.this.rewardVideoAD == null) {
                        HttpUtils.httpTaskError("gdt", str, str3, "ad=null");
                        LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("gdt", str);
                            return;
                        }
                        return;
                    }
                    if (TencentSDK.this.isBidding) {
                        if (TencentSDK.this.rewardVideoAD.getECPM() < TencentSDK.this.priceCpm) {
                            HttpUtils.httpTaskError("gdt", str, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV("reward", "gdt-" + str + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError("gdt", str);
                                return;
                            }
                            return;
                        }
                        TencentSDK tencentSDK = TencentSDK.this;
                        tencentSDK.priceCpm = tencentSDK.rewardVideoAD.getECPM();
                    }
                    TencentSDK tencentSDK2 = TencentSDK.this;
                    tencentSDK2.priceCpm = (int) (((double) tencentSDK2.priceCpm) * (((double) (10000 - TencentSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("gdt", TencentSDK.this.priceCpm, TencentSDK.this.deduct, str, str3, "", "");
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad("gdt", str, TencentSDK.this.priceCpm);
                    }
                }

                @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
                public void onADShow() {
                }

                @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
                public void onError(AdError adError) {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isError = true;
                    TencentSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError("gdt", str, str3, Integer.valueOf(adError.getErrorCode()));
                    LogUtils.logV("reward", "gdt-" + str + "-" + adError.getErrorCode() + "---" + adError.getErrorMsg());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError("gdt", str);
                    }
                }

                @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
                public void onReward(Map<String, Object> map) {
                    if (!TencentSDK.this.isServiceShow && TencentSDK.this.userId != null && !TencentSDK.this.userId.equals("")) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        new HttpUtils().httpRewardService(context, jCurrentTimeMillis, str2, TencentSDK.this.userId, TencentSDK.this.extend, str3, Utils.getMD5(str2 + str3 + jCurrentTimeMillis + TencentSDK.this.userId + Common.getSecret()));
                    }
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onReward(Utils.getMD5(str3 + Common.getSecret()));
                    }
                }

                @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
                public void onVideoCached() {
                }

                @Override // com.p1274qq.p1275e.ads.rewardvideo.RewardVideoADListener
                public void onVideoComplete() {
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onVideoEnd();
                    }
                }
            }, this.isVideoSound);
            this.rewardVideoAD = rewardVideoAD;
            rewardVideoAD.setDownloadConfirmListener(GDTDownloadListener.listener);
            Message message = new Message();
            message.obj = str;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.rewardVideoAD.loadAD();
            return;
        }
        HttpUtils.httpTaskError("gdt", str, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "gdt-" + str + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("gdt", str);
        }
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest("gdt", str2, str3);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.posId = str2;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TencentSDK.2
            @Override // java.lang.Runnable
            public void run() {
                while (Common.isInitSuccessGDT == 0) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
                Message message = new Message();
                message.obj = str2;
                TencentSDK.this.handler.sendMessageDelayed(message, C3774b.f5560a);
                TencentSDK.this.handler.post(new Runnable() { // from class: cj.mobile.ad.TencentSDK.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RunnableC18652 runnableC18652 = RunnableC18652.this;
                        TencentSDK.this.loadSplashTemp(context, str, str2, str3, cJSplashListener, newLoadItemListener);
                    }
                });
            }
        });
    }

    public void loadSplashRender(final Context context, final String str, final String str2, final String str3, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest("gdt", str2, str3);
        this.isSplashRender = true;
        this.listener = newLoadItemListener;
        this.cjListener = cJSplashListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.posId = str2;
        this.context = context.getApplicationContext();
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TencentSDK.4
            @Override // java.lang.Runnable
            public void run() {
                while (Common.isInitSuccessGDT == 0) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
                Message message = new Message();
                message.obj = str2;
                TencentSDK.this.handler.sendMessageDelayed(message, C3774b.f5560a);
                TencentSDK.this.handler.post(new Runnable() { // from class: cj.mobile.ad.TencentSDK.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RunnableC18694 runnableC18694 = RunnableC18694.this;
                        TencentSDK.this.loadSplashRenderTemp(context, str, str2, str3, cJSplashListener, newLoadItemListener);
                    }
                });
            }
        });
    }

    public void loadSplashRenderTemp(final Context context, final String str, final String str2, final String str3, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "gdt-" + str2);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            NativeUnifiedAD nativeUnifiedAD = new NativeUnifiedAD(context, str2, new NativeADUnifiedListener() { // from class: cj.mobile.ad.TencentSDK.5
                @Override // com.p1274qq.p1275e.ads.nativ.NativeADUnifiedListener
                public void onADLoaded(List<NativeUnifiedADData> list) {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    TencentSDK.this.nativeUnifiedADData = list.get(0);
                    if (TencentSDK.this.nativeUnifiedADData == null) {
                        HttpUtils.httpTaskError("gdt", str2, str3, "ad=null");
                        LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str2 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("gdt", str2);
                            return;
                        }
                        return;
                    }
                    if (TencentSDK.this.isBidding) {
                        if (TencentSDK.this.nativeUnifiedADData.getECPM() < TencentSDK.this.priceCpm) {
                            HttpUtils.httpTaskError("gdt", str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError("gdt", str2);
                                return;
                            }
                            return;
                        }
                        TencentSDK tencentSDK = TencentSDK.this;
                        tencentSDK.priceCpm = tencentSDK.nativeUnifiedADData.getECPM();
                    }
                    TencentSDK tencentSDK2 = TencentSDK.this;
                    tencentSDK2.priceCpm = (int) (((double) tencentSDK2.priceCpm) * (((double) (10000 - TencentSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("gdt", TencentSDK.this.priceCpm, TencentSDK.this.deduct, str2, str3, "", "");
                    TencentSDK.this.nativeUnifiedADData.setNativeAdEventListener(new NativeADEventListener() { // from class: cj.mobile.ad.TencentSDK.5.1
                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
                        public void onADClicked() {
                            C18705 c18705 = C18705.this;
                            HttpUtils.httpTaskClick(context, str, "gdt", str2, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str3);
                            cJSplashListener.onClick();
                            if (TencentSDK.this.isCloseClick) {
                                cJSplashListener.onClose();
                            }
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
                        public void onADError(AdError adError) {
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
                        public void onADExposed() {
                            C18705 c18705 = C18705.this;
                            HttpUtils.httpTaskShow(context, str, "gdt", str2, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str3, "", "", "");
                            cJSplashListener.onShow();
                        }

                        @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
                        public void onADStatusChanged() {
                        }
                    });
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad("gdt", str2, TencentSDK.this.priceCpm);
                    }
                }

                @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
                public void onNoAD(AdError adError) {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError("gdt", str2, str3, Integer.valueOf(adError.getErrorCode()));
                    LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str2 + adError.getErrorCode() + "---" + adError.getErrorMsg());
                    newLoadItemListener.onError("gdt", str2);
                }
            });
            this.nativeUnifiedAD = nativeUnifiedAD;
            nativeUnifiedAD.loadData(1);
            return;
        }
        HttpUtils.httpTaskError("gdt", str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "gdt-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("gdt", str2);
        }
    }

    public void loadSplashTemp(final Context context, final String str, final String str2, final String str3, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "gdt-" + str2);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            SplashAD splashAD = new SplashAD(context, str2, new SplashADListener() { // from class: cj.mobile.ad.TencentSDK.3
                @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
                public void onADClicked() {
                    HttpUtils.httpTaskClick(context, str, "gdt", str2, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str3);
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClick();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
                public void onADDismissed() {
                    cJSplashListener.onClose();
                }

                @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
                public void onADExposure() {
                }

                @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
                public void onADLoaded(long j) {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    if (TencentSDK.this.splashAD == null) {
                        HttpUtils.httpTaskError("gdt", str2, str3, "ad=null");
                        LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str2 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("gdt", str2);
                            return;
                        }
                        return;
                    }
                    if (TencentSDK.this.isBidding) {
                        if (TencentSDK.this.splashAD.getECPM() < TencentSDK.this.priceCpm) {
                            HttpUtils.httpTaskError("gdt", str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str2 + "-" + TencentSDK.this.splashAD.getECPM() + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError("gdt", str2);
                                return;
                            }
                            return;
                        }
                        TencentSDK tencentSDK = TencentSDK.this;
                        tencentSDK.priceCpm = tencentSDK.splashAD.getECPM();
                    }
                    TencentSDK tencentSDK2 = TencentSDK.this;
                    tencentSDK2.priceCpm = (int) (((double) tencentSDK2.priceCpm) * (((double) (10000 - TencentSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("gdt", TencentSDK.this.priceCpm, TencentSDK.this.deduct, str2, str3, "", "");
                    TencentSDK.this.splashAD.setDownloadConfirmListener(GDTDownloadListener.listener);
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad("gdt", str2, TencentSDK.this.priceCpm);
                    }
                }

                @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
                public void onADPresent() {
                    HttpUtils.httpTaskShow(context, str, "gdt", str2, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str3, "", "", "");
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onShow();
                    }
                }

                @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
                public void onADTick(long j) {
                }

                @Override // com.p1274qq.p1275e.ads.splash.SplashADListener
                public void onNoAD(AdError adError) {
                    if (TencentSDK.this.isCallBack) {
                        return;
                    }
                    TencentSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError("gdt", str2, str3, Integer.valueOf(adError.getErrorCode()));
                    LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str2 + "-" + adError.getErrorCode() + "---" + adError.getErrorMsg());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError("gdt", str2);
                    }
                }
            }, 3000);
            this.splashAD = splashAD;
            splashAD.fetchAdOnly();
            return;
        }
        HttpUtils.httpTaskError("gdt", str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "gdt-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("gdt", str2);
        }
    }

    public void offPersonal(boolean z) {
        if (z) {
            GlobalSetting.setPersonalizedState(1);
        } else {
            GlobalSetting.setPersonalizedState(0);
        }
    }

    public void privacyCompliance(boolean z) {
        HashMap map = new HashMap();
        boolean z2 = !z;
        map.put("android_id", Boolean.valueOf(z2));
        map.put("oaid", Boolean.valueOf(z2));
        Boolean bool = Boolean.FALSE;
        map.put("mipaddr", bool);
        map.put("wipaddr", bool);
        GlobalSetting.setAgreeReadPrivacyInfo(map);
        HashMap map2 = new HashMap();
        map2.put("hieib", Boolean.valueOf(z2));
        GlobalSetting.setConvOptimizeInfo(map2);
    }

    public TencentSDK setAutoPlay(int i) {
        this.autoPlay = i;
        return this;
    }

    public TencentSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public TencentSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public TencentSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public TencentSDK setIsCloseClick(boolean z) {
        this.isCloseClick = z;
        return this;
    }

    public TencentSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public TencentSDK setIsVideoSound(boolean z) {
        this.isVideoSound = z;
        return this;
    }

    public TencentSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showBanner(ViewGroup viewGroup) {
        UnifiedBannerView unifiedBannerView = this.bannerAd;
        if (unifiedBannerView != null) {
            viewGroup.addView(unifiedBannerView);
        }
    }

    public void showFullAd(Activity activity) {
        UnifiedInterstitialAD unifiedInterstitialAD = this.fullScoreen;
        if (unifiedInterstitialAD != null) {
            unifiedInterstitialAD.setVideoOption(new VideoOption.Builder().setAutoPlayPolicy(1).setAutoPlayMuted(true ^ this.isVideoSound).build());
        }
        this.fullScoreen.showFullScreenAD(activity);
    }

    public void showInformation(final Context context, final String str, final String str2, int i, int i2, int i3, final String str3, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str3;
        String str4 = "nativeExpress-load";
        if (this.isBidding) {
            str4 = "nativeExpress-load-bidding";
        }
        LogUtils.logV(str4, "gdt-" + str3);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.NativeExpress;
        this.adTypeStr = "nativeExpress";
        HttpUtils.httpTaskRequest("gdt", str3, str2);
        if (this.context == null) {
            HttpUtils.httpTaskError("gdt", str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "gdt-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError("gdt", str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        int iPx2dip = Utils.px2dip(context, i);
        int iPx2dip2 = Utils.px2dip(context, i2);
        if (i == 0) {
            iPx2dip = -2;
        }
        if (i2 == 0) {
            iPx2dip2 = -2;
        }
        NativeExpressAD nativeExpressAD = new NativeExpressAD(context, new ADSize(iPx2dip, iPx2dip2), str3, new NativeExpressAD.NativeExpressADListener() { // from class: cj.mobile.ad.TencentSDK.18
            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onADClicked(NativeExpressADView nativeExpressADView) {
                HttpUtils.httpTaskClick(context, str, "gdt", str3, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str2);
                cJNativeExpressListener.onClick(nativeExpressADView);
            }

            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onADClosed(NativeExpressADView nativeExpressADView) {
                cJNativeExpressListener.onClose(nativeExpressADView);
                nativeExpressADView.destroy();
            }

            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onADExposure(NativeExpressADView nativeExpressADView) {
                HttpUtils.httpTaskShow(context, str, "gdt", str3, TencentSDK.this.priceCpm, TencentSDK.this.deduct, TencentSDK.this.userId, str2, "", "", "");
                cJNativeExpressListener.onShow(nativeExpressADView);
            }

            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onADLeftApplication(NativeExpressADView nativeExpressADView) {
            }

            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onADLoaded(List<NativeExpressADView> list) {
                if (TencentSDK.this.isCallBack) {
                    return;
                }
                if (list != null && list.size() != 0) {
                    list.get(0).render();
                } else {
                    LogUtils.logV(TencentSDK.this.adTypeStr, "gdt---list.size()=0");
                    newLoadItemListener.onError("gdt", str3);
                }
            }

            @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
            public void onNoAD(AdError adError) {
                if (TencentSDK.this.isCallBack) {
                    return;
                }
                TencentSDK.this.isCallBack = true;
                HttpUtils.httpTaskError("gdt", str3, str2, Integer.valueOf(adError.getErrorCode()));
                LogUtils.logV("NativeExpress", "gdt-" + str3 + adError.getErrorCode() + "---" + adError.getErrorMsg());
                newLoadItemListener.onError("gdt", str3);
            }

            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onRenderFail(NativeExpressADView nativeExpressADView) {
                if (TencentSDK.this.isCallBack) {
                    return;
                }
                TencentSDK.this.isCallBack = true;
                HttpUtils.httpTaskError("gdt", str3, str2, "renderFail");
                LogUtils.logV("NativeExpress", "gdt-" + str3 + "---renderFail");
                newLoadItemListener.onError("gdt", str3);
            }

            @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
            public void onRenderSuccess(NativeExpressADView nativeExpressADView) {
                if (TencentSDK.this.isCallBack) {
                    return;
                }
                TencentSDK.this.isCallBack = true;
                TencentSDK.this.nativeExpressADView = nativeExpressADView;
                if (TencentSDK.this.nativeExpressADView == null) {
                    HttpUtils.httpTaskError("gdt", str3, str2, "ad=null");
                    LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str3 + "-ad=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError("gdt", str3);
                        return;
                    }
                    return;
                }
                if (TencentSDK.this.isBidding) {
                    if (TencentSDK.this.nativeExpressADView.getECPM() < TencentSDK.this.priceCpm) {
                        HttpUtils.httpTaskError("gdt", str3, str2, "bidding-eCpm<后台设定");
                        LogUtils.logV(TencentSDK.this.adTypeStr, "gdt-" + str3 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError("gdt", str3);
                            return;
                        }
                        return;
                    }
                    TencentSDK tencentSDK = TencentSDK.this;
                    tencentSDK.priceCpm = tencentSDK.nativeExpressADView.getECPM();
                }
                TencentSDK.this.nativeExpressADView.setTag("0");
                TencentSDK tencentSDK2 = TencentSDK.this;
                tencentSDK2.priceCpm = (int) (((double) tencentSDK2.priceCpm) * (((double) (10000 - TencentSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess("gdt", TencentSDK.this.priceCpm, TencentSDK.this.deduct, str3, str2, "", "");
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad("gdt", str3, TencentSDK.this.priceCpm);
                }
            }
        });
        nativeExpressAD.setVideoOption(new VideoOption.Builder().setAutoPlayPolicy(this.autoPlay).setAutoPlayMuted(!this.isVideoSound).build());
        nativeExpressAD.loadAD(1);
    }

    public void showInterstitial(Activity activity) {
        UnifiedInterstitialAD unifiedInterstitialAD = this.interstitialAD;
        if (unifiedInterstitialAD != null) {
            unifiedInterstitialAD.setVideoOption(new VideoOption.Builder().setAutoPlayPolicy(1).setAutoPlayMuted(true ^ this.isVideoSound).build());
            this.interstitialAD.show(activity);
        }
    }

    public void showReward(Activity activity) {
        RewardVideoAD rewardVideoAD = this.rewardVideoAD;
        if (rewardVideoAD != null) {
            rewardVideoAD.showAD();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void showSplash(Activity activity, ViewGroup viewGroup) {
        View splashLandscape;
        if (!this.isSplashRender) {
            SplashAD splashAD = this.splashAD;
            if (splashAD != null) {
                splashAD.showAd(viewGroup);
                return;
            }
            return;
        }
        NativeUnifiedADData nativeUnifiedADData = this.nativeUnifiedADData;
        if (nativeUnifiedADData != null) {
            int adPatternType = nativeUnifiedADData.getAdPatternType();
            if (adPatternType == 1) {
                splashLandscape = this.nativeUnifiedADData.getPictureWidth() > this.nativeUnifiedADData.getPictureHeight() ? getSplashLandscape(activity, false) : getSplashVertical(activity, false);
            } else if (adPatternType == 2) {
                splashLandscape = this.nativeUnifiedADData.getPictureWidth() > this.nativeUnifiedADData.getPictureHeight() ? getSplashLandscape(activity, true) : getSplashVertical(activity, true);
            } else if (adPatternType != 3 && adPatternType != 4) {
                splashLandscape = null;
            }
            viewGroup.addView(splashLandscape);
        }
    }
}
