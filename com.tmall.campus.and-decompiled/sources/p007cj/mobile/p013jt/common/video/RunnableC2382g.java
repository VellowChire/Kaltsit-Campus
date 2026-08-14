package p007cj.mobile.p013jt.common.video;

import p007cj.mobile.p013jt.core.nativead.NativeVideoListener;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.g */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2382g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2388j f3394a;

    public RunnableC2382g(C2388j c2388j) {
        this.f3394a = c2388j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeVideoListener nativeVideoListener = this.f3394a.f3404b.f3425s;
        if (nativeVideoListener != null) {
            nativeVideoListener.onVideoLoaded();
        }
    }
}
