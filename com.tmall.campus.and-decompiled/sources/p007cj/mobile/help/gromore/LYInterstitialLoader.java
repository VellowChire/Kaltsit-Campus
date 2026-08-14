package p007cj.mobile.help.gromore;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.mediation.bridge.custom.interstitial.MediationCustomInterstitialLoader;
import com.bytedance.sdk.openadsdk.mediation.custom.MediationCustomServiceConfig;
import p007cj.mobile.CJInterstitial;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.listener.CJInitListener;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.SPUtils;

/* JADX INFO: loaded from: classes.dex */
public class LYInterstitialLoader extends MediationCustomInterstitialLoader {
    public CJInterstitial cjInterstitial = new CJInterstitial();

    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.custom.MediationCustomAdBaseLoader
    public void load(Context context, AdSlot adSlot, MediationCustomServiceConfig mediationCustomServiceConfig) {
        if (Common.initState == 0 && !SPUtils.getString(context, "gm-appId").equals("")) {
            CJMobileAd.init(context, SPUtils.getString(context, "gm-appId"), new CJInitListener() { // from class: cj.mobile.help.gromore.LYInterstitialLoader.1
                @Override // p007cj.mobile.listener.CJInitListener
                public void initFailed(String str) {
                }

                @Override // p007cj.mobile.listener.CJInitListener
                public void initSuccess() {
                }
            });
        }
        this.cjInterstitial.loadAd(context, mediationCustomServiceConfig.getADNNetworkSlotId(), new CJInterstitialListener() { // from class: cj.mobile.help.gromore.LYInterstitialLoader.2
            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClick() {
                LYInterstitialLoader.this.callInterstitialAdClick();
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onClose() {
                LYInterstitialLoader.this.callInterstitialClosed();
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onError(String str, String str2) {
                LYInterstitialLoader.this.callLoadFail(0, str2);
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onLoad() {
                if (LYInterstitialLoader.this.getBiddingType() != 1) {
                    LYInterstitialLoader.this.callLoadSuccess();
                } else {
                    LYInterstitialLoader.this.callLoadSuccess(r0.cjInterstitial.getEcpm());
                }
            }

            @Override // p007cj.mobile.listener.CJInterstitialListener
            public void onShow() {
                LYInterstitialLoader.this.callInterstitialShow();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.custom.MediationCustomAdBaseLoader
    public void onDestroy() {
        super.onDestroy();
        this.cjInterstitial.destroy();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.custom.interstitial.MediationCustomInterstitialLoader
    public void showAd(Activity activity) {
        this.cjInterstitial.showAd(activity);
    }
}
