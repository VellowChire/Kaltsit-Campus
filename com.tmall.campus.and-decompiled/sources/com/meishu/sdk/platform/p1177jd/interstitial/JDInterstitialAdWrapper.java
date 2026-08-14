package com.meishu.sdk.platform.p1177jd.interstitial;

import android.app.Activity;
import android.util.DisplayMetrics;
import com.jd.ad.sdk.dl.model.JADSlot;
import com.jd.ad.sdk.interstitial.JADInterstitial;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.interstitial.InterfaceC15919b;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.platform.BasePlatformLoader;

/* JADX INFO: loaded from: classes5.dex */
public class JDInterstitialAdWrapper extends BasePlatformLoader<InterstitialAdLoader, InterfaceC15919b> {
    private JADInterstitial interstitialAd;
    private MeishuAdInfo meishuAdInfo;

    public JDInterstitialAdWrapper(InterstitialAdLoader interstitialAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        super(interstitialAdLoader, sdkAdInfo);
        this.meishuAdInfo = meishuAdInfo;
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        super.destroy();
        if (this.interstitialAd != null) {
            this.interstitialAd = null;
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        float fFloatValue;
        float fFloatValue2;
        try {
            C16063a0.m71815a(((InterstitialAdLoader) this.adLoader).getContext().getApplicationContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
            DisplayMetrics displayMetrics = ((InterstitialAdLoader) this.adLoader).getContext().getResources().getDisplayMetrics();
            Float f = (Float) this.localParams.get("KEY_WIDTH");
            Float f2 = (Float) this.localParams.get("KEY_HEIGHT");
            if (f == null || f2 == null || f.floatValue() == 0.0f) {
                fFloatValue = ((displayMetrics.widthPixels / displayMetrics.density) * 3.0f) / 4.0f;
                fFloatValue2 = fFloatValue / 0.65f;
            } else {
                fFloatValue = f.floatValue();
                fFloatValue2 = f2.floatValue();
            }
            JADSlot jADSlotBuild = new JADSlot.Builder().setSlotID(getSdkAdInfo().getPid()).setSize(fFloatValue, fFloatValue2).build();
            JDIntersititialAd jDIntersititialAd = new JDIntersititialAd(this, (Activity) ((InterstitialAdLoader) this.adLoader).getContext());
            JADInterstitial jADInterstitial = new JADInterstitial(((InterstitialAdLoader) this.adLoader).getContext(), jADSlotBuild);
            this.interstitialAd = jADInterstitial;
            jDIntersititialAd.setInterstitialAd(jADInterstitial);
            this.interstitialAd.loadAd(new JDInterstitialAdListenerImpl(this, (InterfaceC15919b) this.loadListener, jDIntersititialAd));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
