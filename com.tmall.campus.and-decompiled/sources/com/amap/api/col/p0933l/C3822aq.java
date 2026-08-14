package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;

/* JADX INFO: renamed from: com.amap.api.col.3l.aq */
/* JADX INFO: compiled from: MoveGestureDetector.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3822aq extends AbstractC3820ao {

    /* JADX INFO: renamed from: a */
    public static final PointF f5879a = new PointF();

    /* JADX INFO: renamed from: b */
    public final a f5880b;

    /* JADX INFO: renamed from: c */
    public PointF f5881c;

    /* JADX INFO: renamed from: d */
    public PointF f5882d;

    /* JADX INFO: renamed from: n */
    public PointF f5883n;

    /* JADX INFO: renamed from: o */
    public PointF f5884o;

    /* JADX INFO: renamed from: com.amap.api.col.3l.aq$a */
    /* JADX INFO: compiled from: MoveGestureDetector.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo3301a(C3822aq c3822aq);

        /* JADX INFO: renamed from: b */
        boolean mo3302b(C3822aq c3822aq);

        /* JADX INFO: renamed from: c */
        void mo3303c(C3822aq c3822aq);
    }

    public C3822aq(Context context, a aVar) {
        super(context);
        this.f5883n = new PointF();
        this.f5884o = new PointF();
        this.f5880b = aVar;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3820ao
    /* JADX INFO: renamed from: a */
    public final void mo3292a(int i, MotionEvent motionEvent, int i2, int i3) {
        if (i == 0) {
            mo3289a();
            this.f5865g = MotionEvent.obtain(motionEvent);
            this.f5869k = 0L;
            mo3286a(motionEvent);
            return;
        }
        if (i == 2) {
            this.f5864f = this.f5880b.mo3302b(this);
            return;
        }
        if (i != 5) {
            return;
        }
        MotionEvent motionEvent2 = this.f5865g;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        this.f5865g = MotionEvent.obtain(motionEvent);
        mo3286a(motionEvent);
    }

    @Override // com.amap.api.col.p0933l.AbstractC3820ao
    /* JADX INFO: renamed from: a */
    public final void mo3291a(int i, MotionEvent motionEvent) {
        if (i != 1) {
            if (i == 2) {
                mo3286a(motionEvent);
                if (this.f5867i / this.f5868j <= 0.67f || motionEvent.getPointerCount() > 1 || !this.f5880b.mo3301a(this)) {
                    return;
                }
                this.f5865g.recycle();
                this.f5865g = MotionEvent.obtain(motionEvent);
                return;
            }
            if (i != 3) {
                return;
            }
        }
        this.f5880b.mo3303c(this);
        mo3289a();
    }

    @Override // com.amap.api.col.p0933l.AbstractC3820ao
    /* JADX INFO: renamed from: a */
    public final void mo3286a(MotionEvent motionEvent) {
        PointF pointF;
        super.mo3286a(motionEvent);
        MotionEvent motionEvent2 = this.f5865g;
        this.f5881c = AbstractC3820ao.m3288b(motionEvent);
        this.f5882d = AbstractC3820ao.m3288b(motionEvent2);
        boolean z = this.f5865g.getPointerCount() != motionEvent.getPointerCount();
        if (z) {
            pointF = f5879a;
        } else {
            PointF pointF2 = this.f5881c;
            float f = pointF2.x;
            PointF pointF3 = this.f5882d;
            pointF = new PointF(f - pointF3.x, pointF2.y - pointF3.y);
        }
        this.f5884o = pointF;
        if (z) {
            this.f5865g.recycle();
            this.f5865g = MotionEvent.obtain(motionEvent);
        }
        PointF pointF4 = this.f5883n;
        float f2 = pointF4.x;
        PointF pointF5 = this.f5884o;
        pointF4.x = f2 + pointF5.x;
        pointF4.y += pointF5.y;
    }

    /* JADX INFO: renamed from: d */
    public final PointF m3300d() {
        return this.f5884o;
    }
}
