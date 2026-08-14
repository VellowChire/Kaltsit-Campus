package com.meishu.sdk.core.p1175ad.fullscreenvideo;

import android.app.Activity;
import com.meishu.sdk.core.p1175ad.IAd;

/* JADX INFO: loaded from: classes5.dex */
public interface IFullScreenVideoAd extends IAd {
    void setMediaListener(IFullScreenMediaListener iFullScreenMediaListener);

    void showAd();

    void showAd(Activity activity);
}
