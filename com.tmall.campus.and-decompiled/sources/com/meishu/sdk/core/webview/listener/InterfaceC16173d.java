package com.meishu.sdk.core.webview.listener;

import com.meishu.sdk.core.webview.jsbridge.bean.ClickTempParam;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.listener.d */
/* JADX INFO: compiled from: OnJsEventListener.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16173d extends InterfaceC16170a {
    boolean clickAppDownloadInfo(String str);

    void dismissAd();

    String getActivityState();

    String getDeviceInfo();

    boolean isAppBackground();

    boolean isSoundsOpen();

    void notifyRewarded();

    void onClosePage();

    void onWebClicked(ClickTempParam clickTempParam);

    void onWebReady(boolean z);

    boolean setShakeOrTurnState(boolean z);

    void setSoundsOpen(boolean z);

    void setVideoPlayState(boolean z);
}
