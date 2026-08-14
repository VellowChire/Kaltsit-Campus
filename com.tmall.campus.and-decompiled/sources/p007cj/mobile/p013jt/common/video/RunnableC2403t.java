package p007cj.mobile.p013jt.common.video;

import android.view.View;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.t */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2403t implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3463a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f3464b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2385h0 f3465c;

    public RunnableC2403t(C2385h0 c2385h0, int i, int i2) {
        this.f3465c = c2385h0;
        this.f3463a = i;
        this.f3464b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2399p interfaceC2399p = this.f3465c.f3350e;
        if (interfaceC2399p != null) {
            int i = this.f3463a;
            int i2 = this.f3464b;
            C2390k c2390k = (C2390k) interfaceC2399p;
            C2168a.m1336a("JuTuiVideoPlayer", "onVideoSizeChanged: " + i + "x" + i2);
            c2390k.f3421o = i;
            c2390k.f3422p = i2;
            View view = c2390k.f3410d;
            if (view == null || i <= 0 || i2 <= 0 || c2390k.f3412f == null) {
                return;
            }
            if (!(view instanceof C2364b)) {
                if (view instanceof C2366c) {
                    ((C2366c) view).setRotation(0.0f);
                    ((C2366c) c2390k.f3410d).m1568a(c2390k.f3421o, c2390k.f3422p, c2390k.f3412f.f3446l);
                    return;
                }
                return;
            }
            ((C2364b) view).setRotation(0.0f);
            C2364b c2364b = (C2364b) c2390k.f3410d;
            int i3 = c2390k.f3421o;
            int i4 = c2390k.f3422p;
            int i5 = c2390k.f3412f.f3446l;
            if (i3 == c2364b.f3358a && i4 == c2364b.f3359b) {
                return;
            }
            c2364b.f3359b = i4;
            c2364b.f3358a = i3;
            c2364b.f3360c = i5;
            try {
                c2364b.getHolder().setFixedSize(i3, i4);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
