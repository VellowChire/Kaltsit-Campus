package p007cj.mobile.p013jt.common.video;

import com.p1574uc.webview.export.media.MessageID;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.nativead.NativeVideoListener;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2383g0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2385h0 f3395a;

    public RunnableC2383g0(C2385h0 c2385h0) {
        this.f3395a = c2385h0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2399p interfaceC2399p = this.f3395a.f3350e;
        if (interfaceC2399p != null) {
            C2390k c2390k = (C2390k) interfaceC2399p;
            C2168a.m1336a("JuTuiVideoPlayer", MessageID.onCompletion);
            c2390k.f3426t.removeCallbacks(c2390k.f3427u);
            if (!c2390k.f3414h) {
                c2390k.f3418l = true;
                NativeVideoListener nativeVideoListener = c2390k.f3425s;
                if (nativeVideoListener != null) {
                    nativeVideoListener.onVideoComplete();
                }
                c2390k.m1599h();
                return;
            }
            if (c2390k.f3416j) {
                C2168a.m1336a("JuTuiVideoPlayer", "replay");
                C2385h0 c2385h0 = c2390k.f3407a;
                if (c2385h0 != null) {
                    c2385h0.m1565b(new RunnableC2407x(c2385h0, 0L));
                    if (c2390k.f3407a.f3353h) {
                        return;
                    }
                    c2390k.m1598g();
                }
            }
        }
    }
}
