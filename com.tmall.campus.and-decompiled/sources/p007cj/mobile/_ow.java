package p007cj.mobile;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class _ow implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ View f2303_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ long f2304_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ long f2305_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ int f2306_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ int f2307_e;

    public _ow(View view, long j, long j2, int i, int i2) {
        this.f2303_a = view;
        this.f2304_b = j;
        this.f2305_c = j2;
        this.f2306_d = i;
        this.f2307_e = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f2303_a != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(this.f2304_b, this.f2305_c, 1, this.f2306_d, this.f2307_e, 0);
            this.f2303_a.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
    }
}
