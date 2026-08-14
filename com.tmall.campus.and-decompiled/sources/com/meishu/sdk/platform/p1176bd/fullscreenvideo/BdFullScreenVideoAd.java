package com.meishu.sdk.platform.p1176bd.fullscreenvideo;

import android.app.Activity;
import com.baidu.mobads.sdk.api.FullScreenVideoAd;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenMediaListener;

/* JADX INFO: loaded from: classes5.dex */
public class BdFullScreenVideoAd extends AbstractC15912b {
    private IFullScreenMediaListener mFullScreenMediaListener;
    private FullScreenVideoAd mFullScreenVideoAd;

    public BdFullScreenVideoAd(InterfaceC15986d interfaceC15986d, FullScreenVideoAd fullScreenVideoAd) {
        super(interfaceC15986d, "BAIDU");
        this.mFullScreenVideoAd = fullScreenVideoAd;
    }

    public IFullScreenMediaListener getMediaListener() {
        return this.mFullScreenMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void setMediaListener(IFullScreenMediaListener iFullScreenMediaListener) {
        this.mFullScreenMediaListener = iFullScreenMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b, com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void showAd() {
        FullScreenVideoAd fullScreenVideoAd = this.mFullScreenVideoAd;
        if (fullScreenVideoAd != null) {
            fullScreenVideoAd.show();
        }
        super.showAd();
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b, com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void showAd(Activity activity) {
        FullScreenVideoAd fullScreenVideoAd = this.mFullScreenVideoAd;
        if (fullScreenVideoAd != null) {
            fullScreenVideoAd.show();
        }
        super.showAd(activity);
    }
}
