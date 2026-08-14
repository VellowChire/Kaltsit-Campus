package com.meishu.sdk.platform.csj.fullscreenvideo;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenMediaListener;

/* JADX INFO: loaded from: classes5.dex */
public class CSJFullScreenVideoAd extends AbstractC15912b {
    private CSJFullScreenVideoAdWrapper adWrapper;
    private IFullScreenMediaListener mFullScreenMediaListener;
    private TTFullScreenVideoAd ttFullScreenVideoAd;

    public CSJFullScreenVideoAd(CSJFullScreenVideoAdWrapper cSJFullScreenVideoAdWrapper) {
        super(cSJFullScreenVideoAdWrapper, "CSJ");
        this.adWrapper = cSJFullScreenVideoAdWrapper;
    }

    public IFullScreenMediaListener getMediaListener() {
        return this.mFullScreenMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void setMediaListener(IFullScreenMediaListener iFullScreenMediaListener) {
        this.mFullScreenMediaListener = iFullScreenMediaListener;
    }

    public void setTTFullScreenVideoAd(TTFullScreenVideoAd tTFullScreenVideoAd) {
        this.ttFullScreenVideoAd = tTFullScreenVideoAd;
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b, com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void showAd() {
        CSJFullScreenVideoAdWrapper cSJFullScreenVideoAdWrapper;
        try {
            if (this.ttFullScreenVideoAd != null && (cSJFullScreenVideoAdWrapper = this.adWrapper) != null && (cSJFullScreenVideoAdWrapper.getContext() instanceof Activity)) {
                this.ttFullScreenVideoAd.showFullScreenVideoAd((Activity) this.adWrapper.getContext());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.showAd();
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b, com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void showAd(Activity activity) {
        try {
            TTFullScreenVideoAd tTFullScreenVideoAd = this.ttFullScreenVideoAd;
            if (tTFullScreenVideoAd != null) {
                tTFullScreenVideoAd.showFullScreenVideoAd(activity);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.showAd(activity);
    }
}
