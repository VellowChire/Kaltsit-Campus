package com.meishu.sdk.platform.duomeng.splash;

import android.app.Activity;
import com.domob.sdk.common.config.DMAdConfig;
import com.domob.sdk.platform.DMAdSdk;
import com.domob.sdk.platform.interfaces.ad.DMSplashAdListener;
import com.domob.sdk.platform.interfaces.ad.DMTemplateAd;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;
import com.meishu.sdk.core.utils.C16099m;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.custom.splash.MsCustomSplashAdapter;
import com.meishu.sdk.platform.duomeng.DmInitManager;

/* JADX INFO: loaded from: classes5.dex */
public class DMSplashAdapter extends MsCustomSplashAdapter {
    private static final String TAG = "DMSplashAdapter";

    public DMSplashAdapter(SplashAdLoader splashAdLoader, SdkAdInfo sdkAdInfo) {
        super(splashAdLoader, sdkAdInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAdWithCallback(String str) {
        try {
            DMAdConfig codeId = new DMAdConfig().setTemplateViewSize(C16099m.m71931b(getContext(), getAdLoader().getAccept_ad_width().intValue()), C16099m.m71931b(getContext(), getAdLoader().getAccept_ad_height().intValue())).setCodeId(str);
            if (getContext() instanceof Activity) {
                DMAdSdk.getInstance().loadSplashAdTemplate((Activity) getContext(), codeId, new DMSplashAdListener() { // from class: com.meishu.sdk.platform.duomeng.splash.DMSplashAdapter.2
                    public void onLoadFail(int i, String str2) {
                        DMSplashAdapter.this.onError(i, str2);
                    }

                    public void onLoadSuccess(DMTemplateAd dMTemplateAd) {
                        StringBuilder sbM71655a = C15897a.m71655a("onLoadSuccess: ");
                        sbM71655a.append(dMTemplateAd.getBidPrice());
                        LogUtil.m71801d(DMSplashAdapter.TAG, sbM71655a.toString());
                        dMTemplateAd.startRender();
                    }

                    public void onRenderFail(int i, String str2) {
                        DMSplashAdapter.this.onRenderFail(i, str2);
                    }

                    public void onRenderSuccess(DMTemplateAd dMTemplateAd) {
                        try {
                            long bidPrice = dMTemplateAd.getBidPrice();
                            final DMSplashAd dMSplashAd = new DMSplashAd(DMSplashAdapter.this, dMTemplateAd);
                            if (DMSplashAdapter.this.getSdkAdInfo() != null) {
                                DMSplashAdapter.this.getSdkAdInfo().setEcpm(String.valueOf(bidPrice));
                            }
                            dMTemplateAd.setSplashAdListener(new DMTemplateAd.SplashAdListener() { // from class: com.meishu.sdk.platform.duomeng.splash.DMSplashAdapter.2.1
                                public void onAdClick() {
                                    DMSplashAdapter.this.onAdClick(dMSplashAd);
                                }

                                public void onAdClose() {
                                    DMSplashAdapter.this.onAdSkip(dMSplashAd);
                                }

                                public void onAdShow() {
                                    DMSplashAdapter.this.onAdExposure(dMSplashAd);
                                }
                            });
                            DMSplashAdapter.this.onRenderSuccess(dMSplashAd.getAdView(), dMSplashAd);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.platform.custom.splash.MsCustomSplashAdapter
    public void loadCustomAd(String str, String str2, final String str3, String str4) {
        DmInitManager.getInstance().initSdk(getContext(), str, new DmInitManager.InitCallback() { // from class: com.meishu.sdk.platform.duomeng.splash.DMSplashAdapter.1
            @Override // com.meishu.sdk.platform.duomeng.DmInitManager.InitCallback
            public void onError(int i, String str5) {
            }

            @Override // com.meishu.sdk.platform.duomeng.DmInitManager.InitCallback
            public void onSuccess() {
                DMSplashAdapter.this.loadAdWithCallback(str3);
            }
        });
    }
}
