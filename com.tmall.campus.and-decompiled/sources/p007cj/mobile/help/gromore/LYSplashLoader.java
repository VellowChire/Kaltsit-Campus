package p007cj.mobile.help.gromore;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.mediation.bridge.custom.splash.MediationCustomSplashLoader;
import com.bytedance.sdk.openadsdk.mediation.custom.MediationCustomServiceConfig;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.CJSplash;
import p007cj.mobile.listener.CJInitListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.SPUtils;

/* JADX INFO: loaded from: classes.dex */
public class LYSplashLoader extends MediationCustomSplashLoader {
    public Context context;
    public CJSplash cjSplash = new CJSplash();
    public Activity activity = null;

    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.custom.MediationCustomAdBaseLoader
    public void load(Context context, AdSlot adSlot, MediationCustomServiceConfig mediationCustomServiceConfig) {
        this.context = context;
        if (Common.initState == 0 && !SPUtils.getString(context, "gm-appId").equals("")) {
            CJMobileAd.init(context, SPUtils.getString(context, "gm-appId"), new CJInitListener() { // from class: cj.mobile.help.gromore.LYSplashLoader.2
                @Override // p007cj.mobile.listener.CJInitListener
                public void initFailed(String str) {
                }

                @Override // p007cj.mobile.listener.CJInitListener
                public void initSuccess() {
                }
            });
        }
        this.cjSplash.loadAd(context, mediationCustomServiceConfig.getADNNetworkSlotId(), adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight(), new CJSplashListener() { // from class: cj.mobile.help.gromore.LYSplashLoader.3
            @Override // p007cj.mobile.listener.CJSplashListener
            public void onClick() {
                LYSplashLoader.this.callSplashAdClicked();
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onClose() {
                LYSplashLoader.this.callSplashAdDismiss();
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onError(String str, String str2) {
                LYSplashLoader.this.callLoadFail(0, str2);
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onLoad() {
                if (LYSplashLoader.this.getBiddingType() != 1) {
                    LYSplashLoader.this.callLoadSuccess();
                } else {
                    LYSplashLoader.this.callLoadSuccess(r0.cjSplash.getEcpm());
                }
            }

            @Override // p007cj.mobile.listener.CJSplashListener
            public void onShow() {
                LYSplashLoader.this.callSplashAdShow();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.custom.MediationCustomAdBaseLoader
    public void onDestroy() {
        super.onDestroy();
        this.context = null;
        this.cjSplash.destroy();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.custom.splash.MediationCustomSplashLoader
    public void showAd(final ViewGroup viewGroup) {
        Context context = this.context;
        if (context != null && (context instanceof Activity)) {
            this.activity = (Activity) context;
        }
        if (viewGroup.getWidth() == 0) {
            viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: cj.mobile.help.gromore.LYSplashLoader.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    LYSplashLoader.this.cjSplash.showAd(LYSplashLoader.this.activity, viewGroup);
                    viewGroup.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
        } else {
            this.cjSplash.showAd(this.activity, viewGroup);
        }
    }
}
