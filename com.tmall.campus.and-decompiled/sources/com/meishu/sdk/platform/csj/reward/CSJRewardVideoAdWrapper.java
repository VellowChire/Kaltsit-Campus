package com.meishu.sdk.platform.csj.reward;

import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.p1175ad.reward.RewardAdMediaListener;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.csj.CSJAdConfig;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes5.dex */
public class CSJRewardVideoAdWrapper extends BasePlatformLoader<RewardVideoLoader, InterfaceC15932a> {
    private RewardAdMediaListener apiRewardAdMediaListener;
    private TTAdNative mTTAdNative;
    private MeishuAdInfo meishuAdInfo;

    public CSJRewardVideoAdWrapper(RewardVideoLoader rewardVideoLoader, SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        super(rewardVideoLoader, sdkAdInfo);
        this.mTTAdNative = CSJAdConfig.getTtAdManager().createAdNative(rewardVideoLoader.getContext());
        this.meishuAdInfo = meishuAdInfo;
    }

    public RewardAdMediaListener getApiRewardAdMediaListener() {
        return this.apiRewardAdMediaListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    @Override // com.meishu.sdk.core.loader.IAdLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void loadAd() {
        int width;
        int height;
        DisplayMetrics displayMetrics;
        int i;
        try {
            ((WindowManager) ((RewardVideoLoader) this.adLoader).getContext().getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay().getRotation();
            if (this.meishuAdInfo.getWidth() == 0 || this.meishuAdInfo.getHeight() == 0 || this.meishuAdInfo.getWidth() <= 0 || this.meishuAdInfo.getHeight() <= 0) {
                try {
                    displayMetrics = ((RewardVideoLoader) this.adLoader).getContext().getResources().getDisplayMetrics();
                    i = displayMetrics.widthPixels;
                } catch (Exception unused) {
                }
                if (i > 0) {
                    int i2 = displayMetrics.heightPixels;
                    if (i2 > 0) {
                        height = i2;
                        width = i;
                    } else {
                        width = 1080;
                        height = 1920;
                    }
                }
            } else {
                width = this.meishuAdInfo.getWidth();
                height = this.meishuAdInfo.getHeight();
            }
            AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(this.sdkAdInfo.getPid()).setSupportDeepLink(true).setImageAcceptedSize(width, height).setExpressViewAcceptedSize(width, height).setUserID(AdSdk.adConfig().userId()).build();
            C16063a0.m71815a(((RewardVideoLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
            if (!CSJAdConfig.isInitSuccess()) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            this.mTTAdNative.loadRewardVideoAd(adSlotBuild, new RewardVideoListenerAdapter(this, (InterfaceC15932a) this.loadListener));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setApiRewardAdMediaListener(RewardAdMediaListener rewardAdMediaListener) {
        this.apiRewardAdMediaListener = rewardAdMediaListener;
    }
}
