package p007cj.mobile.p013jt.common.video;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractTextureViewSurfaceTextureListenerC2362a implements TextureView.SurfaceTextureListener, SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a */
    public SurfaceHolder f3346a;

    /* JADX INFO: renamed from: b */
    public HandlerThread f3347b;

    /* JADX INFO: renamed from: c */
    public Handler f3348c;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2399p f3350e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f3351f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f3352g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h */
    public volatile boolean f3353h = false;

    /* JADX INFO: renamed from: i */
    public volatile boolean f3354i = false;

    /* JADX INFO: renamed from: j */
    public volatile boolean f3355j = false;

    /* JADX INFO: renamed from: k */
    public volatile boolean f3356k = false;

    /* JADX INFO: renamed from: d */
    public final Handler f3349d = new Handler(Looper.getMainLooper());

    public AbstractTextureViewSurfaceTextureListenerC2362a(InterfaceC2399p interfaceC2399p) {
        this.f3350e = interfaceC2399p;
    }

    /* JADX INFO: renamed from: a */
    public final void m1562a() {
        HandlerThread handlerThread = this.f3347b;
        if (handlerThread == null || !handlerThread.isAlive()) {
            HandlerThread handlerThread2 = new HandlerThread("JTPlayerThread-" + hashCode());
            this.f3347b = handlerThread2;
            handlerThread2.start();
            this.f3348c = new Handler(this.f3347b.getLooper());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1564b() {
        Handler handler = this.f3348c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.f3347b;
        if (handlerThread == null || !handlerThread.isAlive()) {
            return;
        }
        this.f3347b.quitSafely();
        this.f3347b = null;
        this.f3348c = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m1563a(Runnable runnable) {
        Handler handler = this.f3349d;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1565b(Runnable runnable) {
        if (this.f3351f.get()) {
            C2168a.m1341c("BasePlayerController", "Player is released, operation ignored");
            return;
        }
        Handler handler = this.f3348c;
        if (handler != null) {
            handler.post(runnable);
        } else {
            C2168a.m1339b("BasePlayerController", "PlayerHandler is null");
        }
    }
}
