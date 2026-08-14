package com.meishu.sdk.platform.oppo.banner;

import android.app.Activity;
import android.text.TextUtils;
import com.heytap.msp.mobad.api.ad.BannerAd;
import com.heytap.msp.mobad.api.listener.IBannerAdListener;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.p1175ad.banner.BannerAdLoader;
import com.meishu.sdk.core.p1175ad.banner.InterfaceC15905b;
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
public class OPPOBannerAdLoader extends BasePlatformLoader<BannerAdLoader, InterfaceC15905b> {
    private static final String TAG = "OPPOBannerAdLoader";
    private ArrayList<BannerAd> bannerAdList;

    public OPPOBannerAdLoader(BannerAdLoader bannerAdLoader, SdkAdInfo sdkAdInfo) {
        super(bannerAdLoader, sdkAdInfo);
        this.bannerAdList = new ArrayList<>();
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        super.destroy();
        Iterator<BannerAd> it = this.bannerAdList.iterator();
        while (it.hasNext()) {
            it.next().destroyAd();
        }
        this.bannerAdList.clear();
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        C16063a0.m71815a(((BannerAdLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        final OPPOBannerAd oPPOBannerAd = new OPPOBannerAd(this);
        final BannerAd bannerAd = new BannerAd((Activity) getContext(), getSdkAdInfo().getPid());
        bannerAd.setAdListener(new IBannerAdListener() { // from class: com.meishu.sdk.platform.oppo.banner.OPPOBannerAdLoader.1
            public void onAdClick() {
                if (OPPOBannerAdLoader.this.getSdkAdInfo() != null && !TextUtils.isEmpty(OPPOBannerAdLoader.this.getSdkAdInfo().getClk())) {
                    LogUtil.m71801d(OPPOBannerAdLoader.TAG, "send onAdClick");
                    C15973a.m71710a(OPPOBannerAdLoader.this.getContext(), C16078f.m71854a(OPPOBannerAdLoader.this.getSdkAdInfo().getClk(), oPPOBannerAd));
                }
                if (oPPOBannerAd.getInteractionListener() != null) {
                    oPPOBannerAd.getInteractionListener().onAdClicked();
                }
            }

            public void onAdClose() {
                if (OPPOBannerAdLoader.this.getLoaderListener() != null) {
                    OPPOBannerAdLoader.this.getLoaderListener().onAdClosed();
                }
            }

            public void onAdFailed(int i, String str) {
                LogUtil.m71802e(OPPOBannerAdLoader.TAG, str + TextNode.PADDING_TEXT + i);
                C16063a0.m71819a(OPPOBannerAdLoader.this.getSdkAdInfo().getErr(), Integer.valueOf(i), str);
                if (OPPOBannerAdLoader.this.getLoaderListener() != null) {
                    OPPOBannerAdLoader.this.getLoaderListener().onAdError();
                }
            }

            @Deprecated
            public void onAdFailed(String str) {
            }

            public void onAdReady() {
                oPPOBannerAd.setAdView(bannerAd.getAdView());
                if (OPPOBannerAdLoader.this.getLoaderListener() != null) {
                    OPPOBannerAdLoader.this.getLoaderListener().onAdLoaded(oPPOBannerAd);
                }
            }

            public void onAdShow() {
                if (OPPOBannerAdLoader.this.getLoaderListener() != null) {
                    OPPOBannerAdLoader.this.getLoaderListener().onAdExposure();
                }
            }
        });
        bannerAd.loadAd();
        this.bannerAdList.add(bannerAd);
    }
}
