package com.meishu.sdk.core.webview.listener;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.listener.e */
/* JADX INFO: compiled from: OnJsEventProxyListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16174e implements InterfaceC16173d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16173d f60429a;

    public C16174e(InterfaceC16173d interfaceC16173d) {
        this.f60429a = interfaceC16173d;
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public boolean clickAppDownloadInfo(String str) {
        InterfaceC16173d interfaceC16173d = this.f60429a;
        if (interfaceC16173d != null) {
            return interfaceC16173d.clickAppDownloadInfo(str);
        }
        return false;
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public void dismissAd() {
        InterfaceC16173d interfaceC16173d = this.f60429a;
        if (interfaceC16173d != null) {
            interfaceC16173d.dismissAd();
        }
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public String getActivityState() {
        InterfaceC16173d interfaceC16173d = this.f60429a;
        return interfaceC16173d != null ? interfaceC16173d.getActivityState() : "";
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public String getDeviceInfo() {
        InterfaceC16173d interfaceC16173d = this.f60429a;
        return interfaceC16173d != null ? interfaceC16173d.getDeviceInfo() : "";
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public boolean isAppBackground() {
        InterfaceC16173d interfaceC16173d = this.f60429a;
        if (interfaceC16173d != null) {
            return interfaceC16173d.isAppBackground();
        }
        return false;
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public boolean isSoundsOpen() {
        InterfaceC16173d interfaceC16173d = this.f60429a;
        if (interfaceC16173d != null) {
            return interfaceC16173d.isSoundsOpen();
        }
        return false;
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public void notifyRewarded() {
        InterfaceC16173d interfaceC16173d = this.f60429a;
        if (interfaceC16173d != null) {
            interfaceC16173d.notifyRewarded();
        }
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public boolean setShakeOrTurnState(boolean z) {
        InterfaceC16173d interfaceC16173d = this.f60429a;
        return interfaceC16173d != null ? interfaceC16173d.setShakeOrTurnState(z) : z;
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public void setSoundsOpen(boolean z) {
        InterfaceC16173d interfaceC16173d = this.f60429a;
        if (interfaceC16173d != null) {
            interfaceC16173d.setSoundsOpen(z);
        }
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public void setVideoPlayState(boolean z) {
        InterfaceC16173d interfaceC16173d = this.f60429a;
        if (interfaceC16173d != null) {
            interfaceC16173d.setVideoPlayState(z);
        }
    }
}
