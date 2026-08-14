package com.kwad.components.core.p984h;

import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.kwad.components.core.h.a */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC13625a implements Runnable {

    /* JADX INFO: renamed from: Sy */
    private a f58792Sy;

    /* JADX INFO: renamed from: jk */
    @Nullable
    private volatile Handler f58793jk;

    /* JADX INFO: renamed from: Sv */
    private long f58789Sv = 1000;

    /* JADX INFO: renamed from: Sw */
    private boolean f58790Sw = true;

    /* JADX INFO: renamed from: Sx */
    private long f58791Sx = 0;
    private float mSpeed = 1.0f;

    /* JADX INFO: renamed from: com.kwad.components.core.h.a$a */
    public interface a {
        /* JADX INFO: renamed from: G */
        void mo63396G(long j);
    }

    public RunnableC13625a(Handler handler) {
        this.f58793jk = handler;
    }

    /* JADX INFO: renamed from: a */
    public final void m63395a(a aVar) {
        this.f58792Sy = aVar;
    }

    public final void start() {
        this.f58790Sw = false;
        if (this.f58793jk != null) {
            this.f58793jk.post(this);
        }
    }

    public final void pause() {
        this.f58790Sw = true;
    }

    public final void resume() {
        this.f58790Sw = false;
    }

    public final void stop() {
        if (this.f58793jk != null) {
            this.f58793jk.removeCallbacks(this);
        }
    }

    public final void destroy() {
        stop();
        this.f58793jk = null;
    }

    public final void setSpeed(float f) {
        if (f > 0.0f) {
            this.mSpeed = f;
        }
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        a aVar;
        try {
            if (this.f58793jk != null) {
                if (!this.f58790Sw && (aVar = this.f58792Sy) != null) {
                    aVar.mo63396G(this.f58791Sx);
                    this.f58791Sx += this.f58789Sv;
                }
                if (this.f58793jk != null) {
                    this.f58793jk.postDelayed(this, (long) (this.f58789Sv / this.mSpeed));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
