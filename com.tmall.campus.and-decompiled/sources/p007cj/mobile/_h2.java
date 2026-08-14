package p007cj.mobile;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class _h2 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Surface f1295_a;

    public _h2(Surface surface) {
        this.f1295_a = surface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f1295_a.release();
        } catch (Throwable unused) {
        }
    }
}
