package p007cj.mobile.help.gromore;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.mediation.bridge.custom.reward.MediationCustomRewardVideoLoader;
import com.bytedance.sdk.openadsdk.mediation.custom.MediationCustomServiceConfig;
import com.bytedance.sdk.openadsdk.mediation.custom.MediationRewardItem;
import java.util.Map;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.CJRewardVideo;
import p007cj.mobile.listener.CJInitListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.SPUtils;

/* JADX INFO: loaded from: classes.dex */
public class LYRewardLoader extends MediationCustomRewardVideoLoader {
    public CJRewardVideo cjRewardVideo = new CJRewardVideo();

    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.custom.MediationCustomAdBaseLoader
    public void load(Context context, final AdSlot adSlot, MediationCustomServiceConfig mediationCustomServiceConfig) {
        if (Common.initState == 0 && !SPUtils.getString(context, "gm-appId").equals("")) {
            CJMobileAd.init(context, SPUtils.getString(context, "gm-appId"), new CJInitListener() { // from class: cj.mobile.help.gromore.LYRewardLoader.1
                @Override // p007cj.mobile.listener.CJInitListener
                public void initFailed(String str) {
                }

                @Override // p007cj.mobile.listener.CJInitListener
                public void initSuccess() {
                }
            });
        }
        this.cjRewardVideo.setIsPreLoad(false);
        this.cjRewardVideo.setMainActivity(context).setListener(new CJRewardListener() { // from class: cj.mobile.help.gromore.LYRewardLoader.2
            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClick() {
                LYRewardLoader.this.callRewardVideoAdClick();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onClose() {
                LYRewardLoader.this.callRewardVideoAdClosed();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onError(String str, String str2) {
                LYRewardLoader.this.callLoadFail(0, str2);
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onLoad() {
                if (LYRewardLoader.this.getBiddingType() != 1) {
                    LYRewardLoader.this.callLoadSuccess();
                } else {
                    LYRewardLoader.this.callLoadSuccess(r0.cjRewardVideo.getEcpm());
                }
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onReward(String str) {
                AdSlot adSlot2 = adSlot;
                int rewardAmount = (adSlot2 == null || adSlot2.getMediationAdSlot() == null) ? 0 : adSlot.getMediationAdSlot().getRewardAmount();
                AdSlot adSlot3 = adSlot;
                final String rewardName = (adSlot3 == null || adSlot3.getMediationAdSlot() == null) ? "" : adSlot.getMediationAdSlot().getRewardName();
                final float f = rewardAmount;
                LYRewardLoader.this.callRewardVideoRewardVerify(new MediationRewardItem() { // from class: cj.mobile.help.gromore.LYRewardLoader.2.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.custom.MediationRewardItem
                    public float getAmount() {
                        return f;
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.custom.MediationRewardItem
                    public Map<String, Object> getCustomData() {
                        return null;
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.custom.MediationRewardItem
                    public String getRewardName() {
                        return rewardName;
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.custom.MediationRewardItem
                    public boolean rewardVerify() {
                        return true;
                    }
                });
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onShow() {
                LYRewardLoader.this.callRewardVideoAdShow();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoEnd() {
                LYRewardLoader.this.callRewardVideoComplete();
            }

            @Override // p007cj.mobile.listener.CJRewardListener
            public void onVideoStart() {
            }
        });
        this.cjRewardVideo.loadAd(mediationCustomServiceConfig.getADNNetworkSlotId());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.custom.MediationCustomAdBaseLoader
    public void onDestroy() {
        super.onDestroy();
        this.cjRewardVideo.destroy();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.custom.reward.MediationCustomRewardVideoLoader
    public void showAd(Activity activity) {
        this.cjRewardVideo.showAd(activity);
    }
}
