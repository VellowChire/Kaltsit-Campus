package com.meishu.sdk.platform.custom.fullscreen;

import com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenMediaListener;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MsCustomFullScreenAd extends AbstractC15912b {
    private IFullScreenMediaListener fullscreenAdMediaListener;

    public MsCustomFullScreenAd(MsCustomFullScreenAdapter msCustomFullScreenAdapter) {
        this(msCustomFullScreenAdapter, "CUSTOM");
    }

    public IFullScreenMediaListener getMediaListener() {
        return this.fullscreenAdMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void setMediaListener(IFullScreenMediaListener iFullScreenMediaListener) {
        this.fullscreenAdMediaListener = iFullScreenMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.AbstractC15912b, com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void showAd() {
        super.showAd();
    }

    public MsCustomFullScreenAd(MsCustomFullScreenAdapter msCustomFullScreenAdapter, String str) {
        super(msCustomFullScreenAdapter, str);
    }
}
