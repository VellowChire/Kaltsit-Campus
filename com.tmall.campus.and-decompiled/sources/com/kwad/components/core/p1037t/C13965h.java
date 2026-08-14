package com.kwad.components.core.p1037t;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.kwad.components.core.t.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13965h {

    /* JADX INFO: renamed from: FG */
    private long f59390FG;
    private a alu;
    private long als = 100;
    private long alt = 0;

    /* JADX INFO: renamed from: Sw */
    private boolean f59391Sw = false;

    @Nullable
    private Handler alv = new Handler(Looper.getMainLooper());
    private Runnable alw = new Runnable() { // from class: com.kwad.components.core.t.h.1
        @Override // java.lang.Runnable
        public final void run() {
            if (C13965h.this.alv == null) {
                return;
            }
            if (C13965h.this.f59391Sw) {
                C13965h.this.alv.postDelayed(this, C13965h.this.als / 2);
                return;
            }
            C13965h.this.m64701wK();
            if (C13965h.this.alv != null) {
                C13965h.this.alv.postDelayed(this, C13965h.this.als);
            }
        }
    };

    /* JADX INFO: renamed from: com.kwad.components.core.t.h$a */
    public interface a {
        void onProgress(long j, long j2);
    }

    public C13965h(long j) {
        this.f59390FG = j;
    }

    public final void start() {
        Handler handler = this.alv;
        if (handler == null) {
            return;
        }
        handler.post(this.alw);
    }

    public final void stop() {
        Handler handler = this.alv;
        if (handler != null) {
            handler.removeCallbacks(this.alw);
            this.alv = null;
        }
    }

    public final void pause() {
        this.f59391Sw = true;
    }

    public final void resume() {
        this.f59391Sw = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m64700a(a aVar) {
        this.alu = aVar;
    }

    /* JADX INFO: renamed from: wK */
    public final void m64701wK() {
        a aVar = this.alu;
        if (aVar != null) {
            long j = this.f59390FG;
            long j2 = j - this.alt;
            aVar.onProgress(j2, j);
            if (j2 <= 0) {
                stop();
            }
        }
        this.alt += this.als;
    }
}
