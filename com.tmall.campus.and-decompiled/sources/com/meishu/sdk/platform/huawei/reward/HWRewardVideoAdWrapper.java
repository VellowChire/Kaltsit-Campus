package com.meishu.sdk.platform.huawei.reward;

import com.anythink.core.common.p117d.C4559i;
import com.huawei.hms.ads.AdParam;
import com.huawei.hms.ads.BiddingInfo;
import com.huawei.hms.ads.BiddingParam;
import com.huawei.hms.ads.ReportUrlListener;
import com.huawei.hms.ads.reward.RewardAd;
import com.huawei.hms.ads.reward.RewardAdLoadListener;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16124u0;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.huawei.HWPlatformError;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class HWRewardVideoAdWrapper extends BasePlatformLoader<RewardVideoLoader, InterfaceC15932a> {
    private static final String TAG = "HWRewardVideoAdWrapper";
    private boolean isBidding;
    private RewardAd rewardAd;

    public HWRewardVideoAdWrapper(RewardVideoLoader rewardVideoLoader, SdkAdInfo sdkAdInfo) {
        super(rewardVideoLoader, sdkAdInfo);
        this.isBidding = true;
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C16063a0.m71815a(((RewardVideoLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        this.rewardAd = new RewardAd(((RewardVideoLoader) this.adLoader).getContext(), this.sdkAdInfo.getPid());
        AdParam.Builder builder = new AdParam.Builder();
        if (this.isBidding) {
            try {
                builder.addBiddingParamMap(getSdkAdInfo().getPid(), new BiddingParam.Builder().setBidFloor(Float.valueOf(getSdkAdInfo().getPrice() / 100.0f)).setBidFloorCur(C4559i.k.f11438b).build());
            } catch (Exception e) {
                e.printStackTrace();
            }
            builder.setTMax(3000);
        }
        this.rewardAd.loadAd(builder.build(), new RewardAdLoadListener() { // from class: com.meishu.sdk.platform.huawei.reward.HWRewardVideoAdWrapper.1
            public void onRewardAdFailedToLoad(int i) {
                new HWPlatformError("加载出错", i, HWRewardVideoAdWrapper.this.getSdkAdInfo()).post(HWRewardVideoAdWrapper.this.loadListener);
            }

            public void onRewardedLoaded() {
                try {
                    if (HWRewardVideoAdWrapper.this.getSdkAdInfo() != null) {
                        HWRewardVideoAdWrapper.this.getSdkAdInfo().setEcpm(String.valueOf((int) (HWRewardVideoAdWrapper.this.rewardAd.getBiddingInfo().getPrice().floatValue() * 100.0f)));
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                HWRewardVideoAdWrapper hWRewardVideoAdWrapper = HWRewardVideoAdWrapper.this;
                HWRewardVideoAd hWRewardVideoAd = new HWRewardVideoAd(hWRewardVideoAdWrapper, hWRewardVideoAdWrapper.rewardAd);
                if (HWRewardVideoAdWrapper.this.getLoaderListener() != null) {
                    HWRewardVideoAdWrapper.this.getLoaderListener().onAdLoaded(hWRewardVideoAd);
                    HWRewardVideoAdWrapper.this.getLoaderListener().onAdReady(hWRewardVideoAd);
                }
            }
        });
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader
    public void sendGdtWinResult(boolean z, int i) {
        BiddingInfo biddingInfo;
        try {
            RewardAd rewardAd = this.rewardAd;
            if (rewardAd != null && (biddingInfo = rewardAd.getBiddingInfo()) != null) {
                if (z) {
                    HashMap map = new HashMap();
                    map.put("SECOND_PRICE", Float.valueOf((C16124u0.m71987a((int) (biddingInfo.getPrice().floatValue() * 100.0f), i, this.sdkAdInfo.getAt_rate(), this.sdkAdInfo.getPrice()) * 1.0f) / 100.0f));
                    map.put("AUCTION_CURRENCY", C4559i.k.f11438b);
                    this.rewardAd.sendBiddingSuccess(map, new ReportUrlListener() { // from class: com.meishu.sdk.platform.huawei.reward.HWRewardVideoAdWrapper.2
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
                    this.rewardAd.sendBiddingFailed(map2, new ReportUrlListener() { // from class: com.meishu.sdk.platform.huawei.reward.HWRewardVideoAdWrapper.3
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
