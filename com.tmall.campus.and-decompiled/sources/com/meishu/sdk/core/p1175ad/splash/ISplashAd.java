package com.meishu.sdk.core.p1175ad.splash;

import android.view.ViewGroup;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.IAd;

/* JADX INFO: loaded from: classes5.dex */
public interface ISplashAd<T extends InteractionListener> extends IAd<T> {
    void setDownloadDialogListener(InterfaceC15935a interfaceC15935a);

    void setSplashFinishingTouchListener(InterfaceC15936b interfaceC15936b);

    void showAd(ViewGroup viewGroup);

    void splashAnimationFinish();
}
