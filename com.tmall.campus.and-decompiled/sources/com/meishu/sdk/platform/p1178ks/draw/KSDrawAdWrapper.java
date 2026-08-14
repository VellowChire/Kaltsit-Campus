package com.meishu.sdk.platform.p1178ks.draw;

import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.draw.DrawAdLoader;
import com.meishu.sdk.core.p1175ad.draw.InterfaceC15908a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16124u0;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.p1178ks.KSPlatformError;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class KSDrawAdWrapper extends BasePlatformLoader<DrawAdLoader, InterfaceC15908a> {
    private KsDrawAd drawAd;

    public KSDrawAdWrapper(DrawAdLoader drawAdLoader, SdkAdInfo sdkAdInfo) {
        super(drawAdLoader, sdkAdInfo);
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        try {
            C16063a0.m71815a(((DrawAdLoader) this.adLoader).getContext().getApplicationContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
            KsScene ksSceneBuild = new KsScene.Builder(Long.parseLong(this.sdkAdInfo.getPid())).build();
            final KSDrawAd kSDrawAd = new KSDrawAd(this);
            KsAdSDK.getLoadManager().loadDrawAd(ksSceneBuild, new KsLoadManager.DrawAdListener() { // from class: com.meishu.sdk.platform.ks.draw.KSDrawAdWrapper.1
                @Override // com.kwad.sdk.api.KsLoadManager.DrawAdListener
                public void onDrawAdLoad(List<KsDrawAd> list) {
                    if (list != null) {
                        try {
                            if (list.isEmpty()) {
                                return;
                            }
                            KSDrawAdWrapper.this.drawAd = list.get(0);
                            kSDrawAd.setAdView(KSDrawAdWrapper.this.drawAd.getDrawView(KSDrawAdWrapper.this.getContext()));
                            KSDrawAdWrapper.this.drawAd.setAdInteractionListener(new KSDrawListenerImpl(KSDrawAdWrapper.this, kSDrawAd));
                            if (KSDrawAdWrapper.this.getLoaderListener() != null) {
                                KSDrawAdWrapper.this.getLoaderListener().onAdLoaded(kSDrawAd);
                                KSDrawAdWrapper.this.getLoaderListener().onAdReady(kSDrawAd);
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }

                @Override // com.kwad.sdk.api.KsLoadManager.DrawAdListener
                public void onError(int i, String str) {
                    try {
                        new KSPlatformError(str, Integer.valueOf(i), KSDrawAdWrapper.this.getSdkAdInfo()).post(KSDrawAdWrapper.this.getLoaderListener());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.platform.BasePlatformLoader
    public void sendGdtWinResult(boolean z, int i) {
        try {
            KsDrawAd ksDrawAd = this.drawAd;
            if (ksDrawAd != null) {
                if (z) {
                    ksDrawAd.setBidEcpm(ksDrawAd.getECPM(), C16124u0.m71987a(this.drawAd.getECPM(), i, this.sdkAdInfo.getAt_rate(), this.sdkAdInfo.getPrice()));
                } else {
                    AdExposureFailedReason adExposureFailedReason = new AdExposureFailedReason();
                    adExposureFailedReason.setAdnType(3);
                    adExposureFailedReason.setWinEcpm(i);
                    this.drawAd.reportAdExposureFailed(2, adExposureFailedReason);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
