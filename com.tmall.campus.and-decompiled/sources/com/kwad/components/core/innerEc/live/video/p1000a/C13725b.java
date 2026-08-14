package com.kwad.components.core.innerEc.live.video.p1000a;

import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IHostLivePlayer;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.video.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13725b {

    /* JADX INFO: renamed from: XQ */
    private final IHostLivePlayer f59182XQ;

    public C13725b(IHostLivePlayer iHostLivePlayer) {
        this.f59182XQ = iHostLivePlayer;
        C14994c.m68247d("LivePlayerController", "LivePlayerController create instance:" + iHostLivePlayer);
    }

    /* JADX INFO: renamed from: a */
    public final void m63781a(InterfaceC13724a interfaceC13724a) {
        this.f59182XQ.addOnCompletionListener(interfaceC13724a);
    }

    /* JADX INFO: renamed from: b */
    public final void m63783b(InterfaceC13724a interfaceC13724a) {
        this.f59182XQ.removeOnCompletionListener(interfaceC13724a);
    }

    /* JADX INFO: renamed from: a */
    public final void m63782a(InterfaceC13726c interfaceC13726c) {
        this.f59182XQ.addStateChangeListener(interfaceC13726c);
    }

    public final boolean isBuffering() {
        C14994c.m68247d("LivePlayerController", "isBuffering:" + this.f59182XQ);
        IHostLivePlayer iHostLivePlayer = this.f59182XQ;
        if (iHostLivePlayer == null) {
            return false;
        }
        try {
            return iHostLivePlayer.isBuffering();
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return false;
        }
    }

    public final boolean isPlaying() {
        C14994c.m68247d("LivePlayerController", "isPlaying:" + this.f59182XQ);
        IHostLivePlayer iHostLivePlayer = this.f59182XQ;
        if (iHostLivePlayer == null) {
            return false;
        }
        try {
            return iHostLivePlayer.isPlaying();
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return false;
        }
    }

    public final void setPlayerReleaseReason(int i) {
        try {
            this.f59182XQ.setPlayerReleaseReason(i);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m63784b(InterfaceC13726c interfaceC13726c) {
        try {
            this.f59182XQ.removeStateChangeListener(interfaceC13726c);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    public final void destroy() {
        try {
            this.f59182XQ.stopPlay();
            this.f59182XQ.destroy();
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }
}
