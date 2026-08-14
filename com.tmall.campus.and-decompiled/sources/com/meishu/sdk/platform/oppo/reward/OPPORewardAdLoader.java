package com.meishu.sdk.platform.oppo.reward;

import android.text.TextUtils;
import com.heytap.msp.mobad.api.ad.RewardVideoAd;
import com.heytap.msp.mobad.api.listener.IRewardVideoAdListener;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class OPPORewardAdLoader extends BasePlatformLoader<RewardVideoLoader, InterfaceC15932a> {
    private static final String TAG = "OPPORewardAdLoader";
    private ArrayList<RewardVideoAd> rewardVideoAdList;

    public OPPORewardAdLoader(RewardVideoLoader rewardVideoLoader, SdkAdInfo sdkAdInfo) {
        super(rewardVideoLoader, sdkAdInfo);
        this.rewardVideoAdList = new ArrayList<>();
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        super.destroy();
        Iterator<RewardVideoAd> it = this.rewardVideoAdList.iterator();
        while (it.hasNext()) {
            it.next().destroyAd();
        }
        this.rewardVideoAdList.clear();
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C16063a0.m71815a(((RewardVideoLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        final OPPORewardAd oPPORewardAd = new OPPORewardAd(this);
        RewardVideoAd rewardVideoAd = new RewardVideoAd(getContext(), getSdkAdInfo().getPid(), new IRewardVideoAdListener() { // from class: com.meishu.sdk.platform.oppo.reward.OPPORewardAdLoader.1
            public void onAdClick(long j) {
                if (OPPORewardAdLoader.this.getSdkAdInfo() != null && !TextUtils.isEmpty(OPPORewardAdLoader.this.getSdkAdInfo().getClk())) {
                    LogUtil.m71801d(OPPORewardAdLoader.TAG, "send onAdClick");
                    C15973a.m71710a(OPPORewardAdLoader.this.getContext(), C16078f.m71854a(OPPORewardAdLoader.this.getSdkAdInfo().getClk(), oPPORewardAd));
                }
                if (oPPORewardAd.getInteractionListener() != null) {
                    oPPORewardAd.getInteractionListener().onAdClicked();
                }
            }

            public void onAdFailed(int i, String str) {
                LogUtil.m71802e(OPPORewardAdLoader.TAG, "onAdFailed " + str + TextNode.PADDING_TEXT + i);
                C16063a0.m71819a(OPPORewardAdLoader.this.getSdkAdInfo().getErr(), Integer.valueOf(i), str);
                if (OPPORewardAdLoader.this.getLoaderListener() != null) {
                    OPPORewardAdLoader.this.getLoaderListener().onAdError();
                }
            }

            @Deprecated
            public void onAdFailed(String str) {
            }

            public void onAdSuccess() {
                if (OPPORewardAdLoader.this.getLoaderListener() != null) {
                    OPPORewardAdLoader.this.getLoaderListener().onAdLoaded(oPPORewardAd);
                }
            }

            public void onLandingPageClose() {
            }

            public void onLandingPageOpen() {
            }

            public void onReward(Object... objArr) {
                if (OPPORewardAdLoader.this.getLoaderListener() != null) {
                    OPPORewardAdLoader.this.getLoaderListener().onReward(null);
                }
            }

            public void onVideoPlayClose(long j) {
                if (OPPORewardAdLoader.this.getLoaderListener() != null) {
                    OPPORewardAdLoader.this.getLoaderListener().onAdClosed();
                }
            }

            public void onVideoPlayComplete() {
                if (oPPORewardAd.getRewardAdMediaListener() != null) {
                    oPPORewardAd.getRewardAdMediaListener().onVideoCompleted();
                }
            }

            public void onVideoPlayError(String str) {
                LogUtil.m71802e(OPPORewardAdLoader.TAG, "onVideoPlayError " + str);
                if (OPPORewardAdLoader.this.getLoaderListener() != null) {
                    OPPORewardAdLoader.this.getLoaderListener().onAdError();
                }
            }

            public void onVideoPlayStart() {
                if (OPPORewardAdLoader.this.getLoaderListener() != null) {
                    OPPORewardAdLoader.this.getLoaderListener().onAdExposure();
                }
            }
        });
        oPPORewardAd.setRewardAd(rewardVideoAd);
        rewardVideoAd.loadAd();
    }
}
