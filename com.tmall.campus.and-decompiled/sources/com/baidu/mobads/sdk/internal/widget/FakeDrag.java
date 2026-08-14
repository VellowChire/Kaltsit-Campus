package com.baidu.mobads.sdk.internal.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
final class FakeDrag {

    /* JADX INFO: renamed from: a */
    private final ViewPager2 f21705a;

    /* JADX INFO: renamed from: b */
    private final ScrollEventAdapter f21706b;

    /* JADX INFO: renamed from: c */
    private final RecyclerView f21707c;

    /* JADX INFO: renamed from: d */
    private VelocityTracker f21708d;

    /* JADX INFO: renamed from: e */
    private int f21709e;

    /* JADX INFO: renamed from: f */
    private float f21710f;

    /* JADX INFO: renamed from: g */
    private int f21711g;

    /* JADX INFO: renamed from: h */
    private long f21712h;

    public FakeDrag(ViewPager2 viewPager2, ScrollEventAdapter scrollEventAdapter, RecyclerView recyclerView) {
        this.f21705a = viewPager2;
        this.f21706b = scrollEventAdapter;
        this.f21707c = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public boolean m18634a() {
        return this.f21706b.m18668g();
    }

    @UiThread
    /* JADX INFO: renamed from: b */
    public boolean m18636b() {
        if (this.f21706b.m18667f()) {
            return false;
        }
        this.f21711g = 0;
        this.f21710f = 0;
        this.f21712h = SystemClock.uptimeMillis();
        m18633d();
        this.f21706b.m18663b();
        if (!this.f21706b.m18666e()) {
            this.f21707c.stopScroll();
        }
        m18632a(this.f21712h, 0, 0.0f, 0.0f);
        return true;
    }

    @UiThread
    /* JADX INFO: renamed from: a */
    public boolean m18635a(float f) {
        if (!this.f21706b.m18668g()) {
            return false;
        }
        float f2 = this.f21710f - f;
        this.f21710f = f2;
        int iRound = Math.round(f2 - this.f21711g);
        this.f21711g += iRound;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z = this.f21705a.getOrientation() == 0;
        int i = z ? iRound : 0;
        int i2 = z ? 0 : iRound;
        float f3 = z ? this.f21710f : 0.0f;
        float f4 = z ? 0.0f : this.f21710f;
        this.f21707c.scrollBy(i, i2);
        m18632a(jUptimeMillis, 2, f3, f4);
        return true;
    }

    @UiThread
    /* JADX INFO: renamed from: c */
    public boolean m18637c() {
        if (!this.f21706b.m18668g()) {
            return false;
        }
        this.f21706b.m18664c();
        VelocityTracker velocityTracker = this.f21708d;
        velocityTracker.computeCurrentVelocity(1000, this.f21709e);
        if (this.f21707c.fling((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
            return true;
        }
        this.f21705a.m18681d();
        return true;
    }

    /* JADX INFO: renamed from: d */
    private void m18633d() {
        VelocityTracker velocityTracker = this.f21708d;
        if (velocityTracker == null) {
            this.f21708d = VelocityTracker.obtain();
            this.f21709e = ViewConfiguration.get(this.f21705a.getContext()).getScaledMaximumFlingVelocity();
        } else {
            velocityTracker.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m18632a(long j, int i, float f, float f2) {
        MotionEvent motionEventObtain = MotionEvent.obtain(this.f21712h, j, i, f, f2, 0);
        this.f21708d.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }
}
