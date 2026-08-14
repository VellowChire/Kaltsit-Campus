package com.meishu.sdk.core.p1175ad.paster;

import com.meishu.sdk.core.p1175ad.IAd;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;

/* JADX INFO: loaded from: classes5.dex */
public interface PasterAd extends IAd {
    void destroy();

    long getCurrentPosition();

    long getDuration();

    void mute();

    void onPause();

    void onResume();

    void pause();

    void replay();

    void resume();

    void setOnPreparedListener(NormalMediaView.InterfaceC16227d interfaceC16227d);

    void start();

    void unmute();
}
