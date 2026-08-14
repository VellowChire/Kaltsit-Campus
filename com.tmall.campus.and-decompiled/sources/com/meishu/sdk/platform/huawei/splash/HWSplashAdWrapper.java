package com.meishu.sdk.platform.huawei.splash;

import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.anythink.core.common.p117d.C4559i;
import com.huawei.hms.ads.AdParam;
import com.huawei.hms.ads.BiddingInfo;
import com.huawei.hms.ads.BiddingParam;
import com.huawei.hms.ads.ReportUrlListener;
import com.huawei.hms.ads.splash.SplashAd;
import com.huawei.hms.ads.splash.SplashAdDisplayListener;
import com.huawei.hms.ads.splash.SplashView;
import com.huawei.hms.ads.splash.listener.SplashListener;
import com.huawei.hms.ads.splash.listener.SplashLoadListener;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16124u0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.huawei.HWPlatformError;
import com.meishu.sdk.platform.huawei.splash.HWSplashAd;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class HWSplashAdWrapper extends BasePlatformLoader<SplashAdLoader, InterfaceC15938d> {
    private static final String TAG = "HWSplashAdWrapper";
    private HWBiddingSplashAd biddingSplashAd;
    private HWSplashAd hwSplashAd;
    private boolean isAdClosed;
    private boolean isAdShowed;
    private SplashAd splashAd;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.huawei.splash.HWSplashAdWrapper$2 */
    public class C164202 implements SplashLoadListener {
        public C164202() {
        }

        public void onAdFailed(int i) {
            new HWPlatformError("加载出错,code=" + i, i, HWSplashAdWrapper.this.getSdkAdInfo()).post(HWSplashAdWrapper.this.loadListener);
        }

        public void onAdLoaded() {
            try {
                HWSplashAdWrapper hWSplashAdWrapper = HWSplashAdWrapper.this;
                hWSplashAdWrapper.biddingSplashAd = new HWBiddingSplashAd(hWSplashAdWrapper, hWSplashAdWrapper.splashAd);
                try {
                    if (HWSplashAdWrapper.this.getSdkAdInfo() != null) {
                        HWSplashAdWrapper.this.getSdkAdInfo().setEcpm(String.valueOf((int) (HWSplashAdWrapper.this.splashAd.getBiddingInfo().getPrice().floatValue() * 100.0f)));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                View splashView = HWSplashAdWrapper.this.splashAd.getSplashView();
                HWSplashAdWrapper.this.biddingSplashAd.setAdView(splashView);
                splashView.setAdDisplayListener(new SplashAdDisplayListener() { // from class: com.meishu.sdk.platform.huawei.splash.HWSplashAdWrapper.2.1
                    public void onAdClick() {
                        if (HWSplashAdWrapper.this.getSdkAdInfo() != null && !TextUtils.isEmpty(HWSplashAdWrapper.this.getSdkAdInfo().getClk())) {
                            LogUtil.m71801d(HWSplashAdWrapper.TAG, "send onAdClicked");
                            C15973a.m71710a(HWSplashAdWrapper.this.getContext(), C16078f.m71854a(HWSplashAdWrapper.this.getSdkAdInfo().getClk(), HWSplashAdWrapper.this.biddingSplashAd));
                            HWSplashAdWrapper.this.getSdkAdInfo().getMsLoadedTime();
                            HWSplashAdWrapper.this.getAdLoader().getPosId();
                        }
                        if (HWSplashAdWrapper.this.biddingSplashAd != null && HWSplashAdWrapper.this.biddingSplashAd.getInteractionListener() != null) {
                            HWSplashAdWrapper.this.biddingSplashAd.getInteractionListener().onAdClicked();
                        }
                        SdkHandler.getInstance().postDelay(new RunnableC16036l() { // from class: com.meishu.sdk.platform.huawei.splash.HWSplashAdWrapper.2.1.1
                            @Override // com.meishu.sdk.core.safe.RunnableC16036l
                            public void safeRun() {
                                if (HWSplashAdWrapper.this.getLoaderListener() != null) {
                                    HWSplashAdWrapper.this.getLoaderListener().onAdClosed();
                                }
                                if (HWSplashAdWrapper.this.biddingSplashAd == null || HWSplashAdWrapper.this.biddingSplashAd.getInteractionListener() == null) {
                                    return;
                                }
                                HWSplashAdWrapper.this.biddingSplashAd.getInteractionListener().onAdClosed();
                            }
                        }, 1500L);
                    }
                });
                if (HWSplashAdWrapper.this.getLoaderListener() != null) {
                    HWSplashAdWrapper.this.getLoaderListener().onAdLoaded(HWSplashAdWrapper.this.biddingSplashAd);
                    HWSplashAdWrapper.this.getLoaderListener().onAdReady(HWSplashAdWrapper.this.biddingSplashAd);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.huawei.splash.HWSplashAdWrapper$3 */
    public class C164213 extends SplashView.SplashAdLoadListener {
        public final /* synthetic */ SplashView val$splashView;

        public C164213(SplashView splashView) {
            this.val$splashView = splashView;
        }

        public void onAdDismissed() {
            LogUtil.m71802e(HWSplashAdWrapper.TAG, "onAdDismissed: ");
            HWSplashAdWrapper.this.isAdClosed = true;
            if (HWSplashAdWrapper.this.isAdShowed) {
                new Handler().postDelayed(new RunnableC16036l() { // from class: com.meishu.sdk.platform.huawei.splash.HWSplashAdWrapper.3.2
                    @Override // com.meishu.sdk.core.safe.RunnableC16036l
                    public void safeRun() {
                        if (HWSplashAdWrapper.this.getLoaderListener() != null) {
                            HWSplashAdWrapper.this.getLoaderListener().onAdClosed();
                        }
                        if (HWSplashAdWrapper.this.hwSplashAd == null || HWSplashAdWrapper.this.hwSplashAd.getInteractionListener() == null) {
                            return;
                        }
                        HWSplashAdWrapper.this.hwSplashAd.getInteractionListener().onAdClosed();
                    }
                }, 800L);
            }
        }

        public void onAdFailedToLoad(int i) {
            LogUtil.m71802e(HWSplashAdWrapper.TAG, "onAdFailedToLoad: " + i);
            new HWPlatformError("加载出错", i, HWSplashAdWrapper.this.getSdkAdInfo()).post(HWSplashAdWrapper.this.loadListener);
        }

        public void onAdLoaded() {
            HWSplashAdWrapper hWSplashAdWrapper = HWSplashAdWrapper.this;
            hWSplashAdWrapper.hwSplashAd = new HWSplashAd(hWSplashAdWrapper);
            HWSplashAdWrapper.this.hwSplashAd.setOnAdShowListener(new HWSplashAd.IAdShowListener() { // from class: com.meishu.sdk.platform.huawei.splash.HWSplashAdWrapper.3.1
                @Override // com.meishu.sdk.platform.huawei.splash.HWSplashAd.IAdShowListener
                public void onShow() {
                    HWSplashAdWrapper.this.isAdShowed = true;
                    if (HWSplashAdWrapper.this.isAdClosed) {
                        new Handler().postDelayed(new RunnableC16036l() { // from class: com.meishu.sdk.platform.huawei.splash.HWSplashAdWrapper.3.1.1
                            @Override // com.meishu.sdk.core.safe.RunnableC16036l
                            public void safeRun() {
                                if (HWSplashAdWrapper.this.getLoaderListener() != null) {
                                    HWSplashAdWrapper.this.getLoaderListener().onAdClosed();
                                }
                                if (HWSplashAdWrapper.this.hwSplashAd == null || HWSplashAdWrapper.this.hwSplashAd.getInteractionListener() == null) {
                                    return;
                                }
                                HWSplashAdWrapper.this.hwSplashAd.getInteractionListener().onAdClosed();
                            }
                        }, 800L);
                    }
                }
            });
            HWSplashAdWrapper.this.hwSplashAd.setAdView(this.val$splashView);
            if (HWSplashAdWrapper.this.getLoaderListener() != null) {
                HWSplashAdWrapper.this.getLoaderListener().onAdLoaded(HWSplashAdWrapper.this.hwSplashAd);
                HWSplashAdWrapper.this.getLoaderListener().onAdReady(HWSplashAdWrapper.this.hwSplashAd);
            }
        }
    }

    public HWSplashAdWrapper(SplashAdLoader splashAdLoader, SdkAdInfo sdkAdInfo) {
        super(splashAdLoader, sdkAdInfo);
    }

    private void loadBiddingAd() {
        AdParam.Builder builder = new AdParam.Builder();
        try {
            builder.addBiddingParamMap(getSdkAdInfo().getPid(), new BiddingParam.Builder().setBidFloor(Float.valueOf(getSdkAdInfo().getPrice() / 100.0f)).setBidFloorCur(C4559i.k.f11438b).build());
        } catch (Exception e) {
            e.printStackTrace();
        }
        builder.setTMax(3000);
        SplashAd splashAd = new SplashAd(this.context);
        this.splashAd = splashAd;
        splashAd.setAdParam(getSdkAdInfo().getPid(), 1, builder.build());
        this.splashAd.setAudioFocusType(1);
        this.splashAd.setSplashListener(new SplashListener() { // from class: com.meishu.sdk.platform.huawei.splash.HWSplashAdWrapper.1
            public void onAdDismissed() {
                LogUtil.m71801d(HWSplashAdWrapper.TAG, "onAdDismissed");
                if (HWSplashAdWrapper.this.getLoaderListener() != null) {
                    HWSplashAdWrapper.this.getLoaderListener().onAdClosed();
                }
                if (HWSplashAdWrapper.this.biddingSplashAd == null || HWSplashAdWrapper.this.biddingSplashAd.getInteractionListener() == null) {
                    return;
                }
                HWSplashAdWrapper.this.biddingSplashAd.getInteractionListener().onAdClosed();
            }

            public void onAdError(int i) {
            }

            public void onAdShowStart() {
                LogUtil.m71801d(HWSplashAdWrapper.TAG, "onAdShowStart");
                if (HWSplashAdWrapper.this.getLoaderListener() != null) {
                    HWSplashAdWrapper.this.getLoaderListener().onAdExposure();
                }
                if (HWSplashAdWrapper.this.biddingSplashAd == null || HWSplashAdWrapper.this.biddingSplashAd.getInteractionListener() == null) {
                    return;
                }
                HWSplashAdWrapper.this.biddingSplashAd.getInteractionListener().onAdExposure();
            }
        });
        this.splashAd.loadAd(new C164202());
    }

    private void loadNormalAd() {
        SplashView splashView = new SplashView(((SplashAdLoader) this.adLoader).getContext());
        AdParam adParamBuild = new AdParam.Builder().build();
        C164213 c164213 = new C164213(splashView);
        splashView.setAdDisplayListener(new SplashAdDisplayListener() { // from class: com.meishu.sdk.platform.huawei.splash.HWSplashAdWrapper.4
            public void onAdClick() {
                LogUtil.m71802e(HWSplashAdWrapper.TAG, "onAdClick: ");
                if (HWSplashAdWrapper.this.isAdShowed) {
                    if (HWSplashAdWrapper.this.getSdkAdInfo() != null && !TextUtils.isEmpty(HWSplashAdWrapper.this.getSdkAdInfo().getClk())) {
                        LogUtil.m71801d(HWSplashAdWrapper.TAG, "send onAdClicked");
                        C15973a.m71710a(HWSplashAdWrapper.this.getContext(), C16078f.m71854a(HWSplashAdWrapper.this.getSdkAdInfo().getClk(), HWSplashAdWrapper.this.hwSplashAd));
                        HWSplashAdWrapper.this.getSdkAdInfo().getMsLoadedTime();
                        HWSplashAdWrapper.this.getAdLoader().getPosId();
                    }
                    if (HWSplashAdWrapper.this.hwSplashAd != null && HWSplashAdWrapper.this.hwSplashAd.getInteractionListener() != null) {
                        HWSplashAdWrapper.this.hwSplashAd.getInteractionListener().onAdClicked();
                    }
                    if (HWSplashAdWrapper.this.getLoaderListener() != null) {
                        HWSplashAdWrapper.this.getLoaderListener().onAdClosed();
                    }
                    if (HWSplashAdWrapper.this.hwSplashAd == null || HWSplashAdWrapper.this.hwSplashAd.getInteractionListener() == null) {
                        return;
                    }
                    HWSplashAdWrapper.this.hwSplashAd.getInteractionListener().onAdClosed();
                }
            }

            public void onAdShowed() {
                LogUtil.m71802e(HWSplashAdWrapper.TAG, "onAdShowed: ");
            }
        });
        splashView.setAudioFocusType(1);
        splashView.load(getSdkAdInfo().getPid(), 1, adParamBuild, c164213);
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C15973a.m71710a(((SplashAdLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()));
        loadBiddingAd();
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader
    public void sendGdtWinResult(boolean z, int i) {
        BiddingInfo biddingInfo;
        try {
            SplashAd splashAd = this.splashAd;
            if (splashAd != null && (biddingInfo = splashAd.getBiddingInfo()) != null) {
                if (z) {
                    HashMap map = new HashMap();
                    map.put("SECOND_PRICE", Float.valueOf((C16124u0.m71987a((int) (biddingInfo.getPrice().floatValue() * 100.0f), i, this.sdkAdInfo.getAt_rate(), this.sdkAdInfo.getPrice()) * 1.0f) / 100.0f));
                    map.put("AUCTION_CURRENCY", C4559i.k.f11438b);
                    this.splashAd.sendBiddingSuccess(map, new ReportUrlListener() { // from class: com.meishu.sdk.platform.huawei.splash.HWSplashAdWrapper.5
                        public void reportFailed(String str, int i2) {
                        }

                        public void reportSuccess() {
                        }
                    });
                } else {
                    HashMap map2 = new HashMap();
                    map2.put("AUCTION_PRICE", Float.valueOf((i * 1.0f) / 100.0f));
                    map2.put("AUCTION_CURRENCY", C4559i.k.f11438b);
                    map2.put("AUCTION_LOSS", 102);
                    map2.put("AUCTION_CP_ID", "100");
                    this.splashAd.sendBiddingFailed(map2, new ReportUrlListener() { // from class: com.meishu.sdk.platform.huawei.splash.HWSplashAdWrapper.6
                        public void reportFailed(String str, int i2) {
                        }

                        public void reportSuccess() {
                        }
                    });
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
