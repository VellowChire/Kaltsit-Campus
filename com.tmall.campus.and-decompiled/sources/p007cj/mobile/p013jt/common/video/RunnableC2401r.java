package p007cj.mobile.p013jt.common.video;

import com.p1574uc.webview.export.media.MessageID;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.r */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2401r implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2385h0 f3461a;

    public RunnableC2401r(C2385h0 c2385h0) {
        this.f3461a = c2385h0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2399p interfaceC2399p = this.f3461a.f3350e;
        if (interfaceC2399p != null) {
            C2168a.m1336a("JuTuiVideoPlayer", MessageID.onSeekComplete);
        }
    }
}
