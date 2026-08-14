package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;

/* JADX INFO: renamed from: com.amap.api.col.3l.ap */
/* JADX INFO: compiled from: HoverGestureDetectorAbstract.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3821ap extends AbstractC3819an {

    /* JADX INFO: renamed from: n */
    public static final PointF f5872n = new PointF();

    /* JADX INFO: renamed from: o */
    public final a f5873o;

    /* JADX INFO: renamed from: p */
    public boolean f5874p;

    /* JADX INFO: renamed from: q */
    public PointF f5875q;

    /* JADX INFO: renamed from: r */
    public PointF f5876r;

    /* JADX INFO: renamed from: s */
    public PointF f5877s;

    /* JADX INFO: renamed from: t */
    public PointF f5878t;

    /* JADX INFO: renamed from: com.amap.api.col.3l.ap$a */
    /* JADX INFO: compiled from: HoverGestureDetectorAbstract.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo3297a(C3821ap c3821ap);

        /* JADX INFO: renamed from: b */
        boolean mo3298b(C3821ap c3821ap);

        /* JADX INFO: renamed from: c */
        void mo3299c(C3821ap c3821ap);
    }

    public C3821ap(Context context, a aVar) {
        super(context);
        this.f5877s = new PointF();
        this.f5878t = new PointF();
        this.f5873o = aVar;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3820ao
    /* JADX INFO: renamed from: a */
    public final void mo3292a(int i, MotionEvent motionEvent, int i2, int i3) {
        if (i == 2) {
            if (this.f5874p) {
                boolean zM3287a = m3287a(motionEvent, i2, i3);
                this.f5874p = zM3287a;
                if (zM3287a) {
                    return;
                }
                this.f5864f = this.f5873o.mo3298b(this);
                return;
            }
            return;
        }
        if (i != 5) {
            return;
        }
        mo3289a();
        this.f5865g = MotionEvent.obtain(motionEvent);
        this.f5869k = 0L;
        mo3286a(motionEvent);
        boolean zM3287a2 = m3287a(motionEvent, i2, i3);
        this.f5874p = zM3287a2;
        if (zM3287a2) {
            return;
        }
        this.f5864f = this.f5873o.mo3298b(this);
    }

    @Override // com.amap.api.col.p0933l.AbstractC3820ao
    /* JADX INFO: renamed from: a */
    public final void mo3291a(int i, MotionEvent motionEvent) {
        if (i == 2) {
            mo3286a(motionEvent);
            if (this.f5867i / this.f5868j <= 0.67f || !this.f5873o.mo3297a(this)) {
                return;
            }
            this.f5865g.recycle();
            this.f5865g = MotionEvent.obtain(motionEvent);
            return;
        }
        if (i == 3) {
            if (!this.f5874p) {
                this.f5873o.mo3299c(this);
            }
            mo3289a();
        } else {
            if (i != 6) {
                return;
            }
            mo3286a(motionEvent);
            if (!this.f5874p) {
                this.f5873o.mo3299c(this);
            }
            mo3289a();
        }
    }

    @Override // com.amap.api.col.p0933l.AbstractC3820ao
    /* JADX INFO: renamed from: a */
    public final void mo3289a() {
        super.mo3289a();
        this.f5874p = false;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3819an, com.amap.api.col.p0933l.AbstractC3820ao
    /* JADX INFO: renamed from: a */
    public final void mo3286a(MotionEvent motionEvent) {
        PointF pointF;
        super.mo3286a(motionEvent);
        MotionEvent motionEvent2 = this.f5865g;
        this.f5875q = AbstractC3820ao.m3288b(motionEvent);
        this.f5876r = AbstractC3820ao.m3288b(motionEvent2);
        if (this.f5865g.getPointerCount() != motionEvent.getPointerCount()) {
            pointF = f5872n;
        } else {
            PointF pointF2 = this.f5875q;
            float f = pointF2.x;
            PointF pointF3 = this.f5876r;
            pointF = new PointF(f - pointF3.x, pointF2.y - pointF3.y);
        }
        this.f5878t = pointF;
        PointF pointF4 = this.f5877s;
        pointF4.x += pointF.x;
        pointF4.y += pointF.y;
    }

    /* JADX INFO: renamed from: d */
    public final PointF m3296d() {
        return this.f5878t;
    }
}
