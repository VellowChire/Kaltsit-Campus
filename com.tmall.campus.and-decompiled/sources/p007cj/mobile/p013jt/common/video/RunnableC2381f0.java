package p007cj.mobile.p013jt.common.video;

import android.text.TextUtils;
import com.p1574uc.webview.export.media.MessageID;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2381f0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2385h0 f3393a;

    public RunnableC2381f0(C2385h0 c2385h0) {
        this.f3393a = c2385h0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2399p interfaceC2399p = this.f3393a.f3350e;
        if (interfaceC2399p != null) {
            C2390k c2390k = (C2390k) interfaceC2399p;
            C2168a.m1336a("JuTuiVideoPlayer", MessageID.onPrepared);
            c2390k.f3416j = true;
            C2385h0 c2385h0 = c2390k.f3407a;
            if (c2385h0 != null) {
                c2390k.f3420n = c2385h0.m1583c();
            }
            c2390k.setMuted(c2390k.f3415i);
            if (c2390k.f3412f.f3436b && c2390k.f3424r) {
                c2390k.m1598g();
                return;
            }
            if (TextUtils.isEmpty(c2390k.f3413g) && c2390k.f3424r) {
                C2168a.m1336a("JuTuiVideoPlayer", "No auto-play and no cover, rendering first frame");
                C2168a.m1336a("JuTuiVideoPlayer", "renderFirstFrame");
                C2385h0 c2385h02 = c2390k.f3407a;
                if (c2385h02 == null || !c2390k.f3416j) {
                    C2168a.m1341c("JuTuiVideoPlayer", "Cannot render first frame: player not ready");
                    return;
                }
                c2385h02.m1565b(new RunnableC2407x(c2385h02, 0L));
                C2385h0 c2385h03 = c2390k.f3407a;
                c2385h03.getClass();
                c2385h03.m1565b(new RunnableC2365b0(c2385h03));
                c2390k.postDelayed(new RunnableC2380f(c2390k), 100L);
            }
        }
    }
}
