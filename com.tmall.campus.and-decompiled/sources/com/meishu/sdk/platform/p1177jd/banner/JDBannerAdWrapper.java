package com.meishu.sdk.platform.p1177jd.banner;

import android.util.DisplayMetrics;
import com.jd.ad.sdk.banner.JADBanner;
import com.jd.ad.sdk.dl.model.JADSlot;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.banner.BannerAdLoader;
import com.meishu.sdk.core.p1175ad.banner.InterfaceC15905b;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16099m;
import com.meishu.sdk.platform.BasePlatformLoader;

/* JADX INFO: loaded from: classes5.dex */
public class JDBannerAdWrapper extends BasePlatformLoader<BannerAdLoader, InterfaceC15905b> {
    private JADBanner bannerAd;
    private MeishuAdInfo meishuAdInfo;

    public JDBannerAdWrapper(BannerAdLoader bannerAdLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        super(bannerAdLoader, sdkAdInfo);
        this.meishuAdInfo = meishuAdInfo;
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        super.destroy();
        if (this.bannerAd != null) {
            this.bannerAd = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    @Override // com.meishu.sdk.core.loader.IAdLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void loadAd() {
        int iIntValue;
        int iIntValue2;
        DisplayMetrics displayMetrics;
        int i;
        try {
            C16063a0.m71815a(((BannerAdLoader) this.adLoader).getContext().getApplicationContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
            if (((BannerAdLoader) this.adLoader).getAcceptWidth() == null || ((BannerAdLoader) this.adLoader).getAcceptHeight() == null) {
                iIntValue = 180;
                try {
                    displayMetrics = ((BannerAdLoader) this.adLoader).getContext().getApplicationContext().getResources().getDisplayMetrics();
                    i = displayMetrics.widthPixels;
                } catch (Exception unused) {
                }
                if (i > 0) {
                    if (displayMetrics.heightPixels > 0) {
                        try {
                            iIntValue = i / 6;
                        } catch (Exception unused2) {
                        }
                        iIntValue2 = i;
                    } else {
                        iIntValue2 = 1080;
                    }
                }
            } else {
                iIntValue2 = ((BannerAdLoader) this.adLoader).getAcceptWidth().intValue();
                iIntValue = ((BannerAdLoader) this.adLoader).getAcceptHeight().intValue();
            }
            JADSlot jADSlotBuild = new JADSlot.Builder().setSlotID(getSdkAdInfo().getPid()).setSize(C16099m.m71931b(((BannerAdLoader) this.adLoader).getContext(), iIntValue2), C16099m.m71931b(((BannerAdLoader) this.adLoader).getContext(), iIntValue)).build();
            JDBannerAd jDBannerAd = new JDBannerAd(this);
            JADBanner jADBanner = new JADBanner(((BannerAdLoader) this.adLoader).getContext().getApplicationContext(), jADSlotBuild);
            this.bannerAd = jADBanner;
            jDBannerAd.setJDBanner(jADBanner);
            this.bannerAd.loadAd(new JDBannerAdListenerImpl(this, (InterfaceC15905b) this.loadListener, jDBannerAd));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
