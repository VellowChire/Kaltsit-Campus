package p007cj.mobile.p013jt.common.video.cache;

import java.io.File;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.cache.d */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2371d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2375h f3373a;

    public RunnableC2371d(C2375h c2375h) {
        this.f3373a = c2375h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            File file = this.f3373a.f3383a;
            if (file != null && !file.exists()) {
                this.f3373a.f3383a.mkdirs();
            }
            C2375h c2375h = this.f3373a;
            c2375h.f3384b = C2375h.m1573a(c2375h, c2375h.f3383a, c2375h.f3384b);
            C2168a.m1336a("VideoDiskCache", "Cache size set to: " + ((this.f3373a.f3384b / 1024) / 1024) + "MB");
            C2375h.m1575a(this.f3373a);
            this.f3373a.m1578a();
            C2168a.m1336a("VideoDiskCache", "VideoDiskCache background initialization completed");
        } catch (Exception e) {
            C2168a.m1337a("VideoDiskCache", "Error during background cache initialization", e);
        }
    }
}
