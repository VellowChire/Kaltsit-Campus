package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;

/* JADX INFO: renamed from: com.amap.api.col.3l.at */
/* JADX INFO: compiled from: ZoomOutGestureDetectorAbstract.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3825at extends AbstractC3819an {

    /* JADX INFO: renamed from: p */
    public static final PointF f5912p = new PointF();

    /* JADX INFO: renamed from: n */
    public final a f5913n;

    /* JADX INFO: renamed from: o */
    public boolean f5914o;

    /* JADX INFO: renamed from: q */
    public PointF f5915q;

    /* JADX INFO: renamed from: r */
    public PointF f5916r;

    /* JADX INFO: renamed from: s */
    public PointF f5917s;

    /* JADX INFO: renamed from: t */
    public PointF f5918t;

    /* JADX INFO: renamed from: com.amap.api.col.3l.at$a */
    /* JADX INFO: compiled from: ZoomOutGestureDetectorAbstract.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo3331a(C3825at c3825at);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.at$b */
    /* JADX INFO: compiled from: ZoomOutGestureDetectorAbstract.java */
    public static class b implements a {
    }

    public C3825at(Context context, a aVar) {
        super(context);
        this.f5917s = new PointF();
        this.f5918t = new PointF();
        this.f5913n = aVar;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3820ao
    /* JADX INFO: renamed from: a */
    public final void mo3292a(int i, MotionEvent motionEvent, int i2, int i3) {
        if (i != 5) {
            return;
        }
        mo3289a();
        this.f5865g = MotionEvent.obtain(motionEvent);
        this.f5869k = 0L;
        mo3286a(motionEvent);
        boolean zM3287a = m3287a(motionEvent, i2, i3);
        this.f5914o = zM3287a;
        if (zM3287a) {
            return;
        }
        this.f5864f = true;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3820ao
    /* JADX INFO: renamed from: a */
    public final void mo3291a(int i, MotionEvent motionEvent) {
        if (i == 3) {
            mo3289a();
        } else {
            if (i != 6) {
                return;
            }
            mo3286a(motionEvent);
            if (!this.f5914o) {
                this.f5913n.mo3331a(this);
            }
            mo3289a();
        }
    }

    @Override // com.amap.api.col.p0933l.AbstractC3820ao
    /* JADX INFO: renamed from: a */
    public final void mo3289a() {
        super.mo3289a();
        this.f5914o = false;
        PointF pointF = this.f5917s;
        pointF.x = 0.0f;
        PointF pointF2 = this.f5918t;
        pointF2.x = 0.0f;
        pointF.y = 0.0f;
        pointF2.y = 0.0f;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3819an, com.amap.api.col.p0933l.AbstractC3820ao
    /* JADX INFO: renamed from: a */
    public final void mo3286a(MotionEvent motionEvent) {
        PointF pointF;
        super.mo3286a(motionEvent);
        MotionEvent motionEvent2 = this.f5865g;
        this.f5915q = AbstractC3820ao.m3288b(motionEvent);
        this.f5916r = AbstractC3820ao.m3288b(motionEvent2);
        if (this.f5865g.getPointerCount() != motionEvent.getPointerCount()) {
            pointF = f5912p;
        } else {
            PointF pointF2 = this.f5915q;
            float f = pointF2.x;
            PointF pointF3 = this.f5916r;
            pointF = new PointF(f - pointF3.x, pointF2.y - pointF3.y);
        }
        this.f5918t = pointF;
        PointF pointF4 = this.f5917s;
        pointF4.x += pointF.x;
        pointF4.y += pointF.y;
    }

    /* JADX INFO: renamed from: d */
    public final float m3329d() {
        return this.f5917s.x;
    }

    /* JADX INFO: renamed from: e */
    public final float m3330e() {
        return this.f5917s.y;
    }
}
