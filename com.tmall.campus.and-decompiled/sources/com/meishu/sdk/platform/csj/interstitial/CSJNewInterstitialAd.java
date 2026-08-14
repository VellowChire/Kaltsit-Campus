package com.meishu.sdk.platform.csj.interstitial;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.byazt.p545nl.PluginConstants;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.p1175ad.interstitial.InterfaceC15919b;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.lifecycle.C16218c;

/* JADX INFO: loaded from: classes5.dex */
public class CSJNewInterstitialAd extends InterstitialAd {
    private static final String TAG = "CSJNewInterstitialAd";

    /* JADX INFO: renamed from: ad */
    private TTFullScreenVideoAd f61133ad;
    private InterfaceC15919b adListener;
    private CSJInterstitialAdWrapper adWrapper;
    private boolean isClick;
    private Application.ActivityLifecycleCallbacks lifecycleCallbacks;
    private C16218c lifecycleHelper;

    public CSJNewInterstitialAd(CSJInterstitialAdWrapper cSJInterstitialAdWrapper, InterfaceC15919b interfaceC15919b, TTFullScreenVideoAd tTFullScreenVideoAd) {
        super(cSJInterstitialAdWrapper, "CSJ");
        this.lifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.meishu.sdk.platform.csj.interstitial.CSJNewInterstitialAd.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                try {
                    LogUtil.m71802e(CSJNewInterstitialAd.TAG, "onActivityPaused,className=" + activity.getComponentName().getClassName() + ",isClick=" + CSJNewInterstitialAd.this.isClick);
                    if (!activity.getComponentName().getClassName().equals(PluginConstants.STUB_STANDARD_PORTRAIT_ACTIVITY_T) || CSJNewInterstitialAd.this.isClick) {
                        CSJNewInterstitialAd.this.isClick = false;
                    } else {
                        activity.finish();
                        activity.getApplication().unregisterActivityLifecycleCallbacks(CSJNewInterstitialAd.this.lifecycleCallbacks);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
            }
        };
        this.adWrapper = cSJInterstitialAdWrapper;
        this.adListener = interfaceC15919b;
        this.f61133ad = tTFullScreenVideoAd;
    }

    public void setClick() {
        this.isClick = true;
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd() {
        CSJInterstitialAdWrapper cSJInterstitialAdWrapper;
        try {
            if (this.adWrapper.getContext() != null) {
                if (AdSdk.adConfig().getEnableInterstitialAutoClose()) {
                    ((Activity) this.adWrapper.getContext()).getApplication().registerActivityLifecycleCallbacks(this.lifecycleCallbacks);
                }
                TTFullScreenVideoAd tTFullScreenVideoAd = this.f61133ad;
                if (tTFullScreenVideoAd != null && (cSJInterstitialAdWrapper = this.adWrapper) != null) {
                    tTFullScreenVideoAd.showFullScreenVideoAd((Activity) cSJInterstitialAdWrapper.getContext());
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.showAd();
    }

    @Override // com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd
    public void showAd(Activity activity) {
        if (activity != null) {
            try {
                if (AdSdk.adConfig().getEnableInterstitialAutoClose()) {
                    activity.getApplication().registerActivityLifecycleCallbacks(this.lifecycleCallbacks);
                }
                TTFullScreenVideoAd tTFullScreenVideoAd = this.f61133ad;
                if (tTFullScreenVideoAd != null && this.adWrapper != null) {
                    tTFullScreenVideoAd.showFullScreenVideoAd(activity);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        super.showAd(activity);
    }
}
