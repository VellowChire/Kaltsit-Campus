package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.amap.api.col.3l.an */
/* JADX INFO: compiled from: AbstractTwoFingerGestureDetector.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3819an extends AbstractC3820ao {

    /* JADX INFO: renamed from: a */
    public float f5850a;

    /* JADX INFO: renamed from: b */
    public float f5851b;

    /* JADX INFO: renamed from: c */
    public float f5852c;

    /* JADX INFO: renamed from: d */
    public float f5853d;

    /* JADX INFO: renamed from: n */
    public final float f5854n;

    /* JADX INFO: renamed from: o */
    public float f5855o;

    /* JADX INFO: renamed from: p */
    public float f5856p;

    /* JADX INFO: renamed from: q */
    public float f5857q;

    /* JADX INFO: renamed from: r */
    public float f5858r;

    /* JADX INFO: renamed from: s */
    public float f5859s;

    /* JADX INFO: renamed from: t */
    public float f5860t;

    /* JADX INFO: renamed from: u */
    public float f5861u;

    /* JADX INFO: renamed from: v */
    public float f5862v;

    public AbstractC3819an(Context context) {
        super(context);
        this.f5859s = 0.0f;
        this.f5860t = 0.0f;
        this.f5861u = 0.0f;
        this.f5862v = 0.0f;
        this.f5854n = ViewConfiguration.get(context).getScaledEdgeSlop();
    }

    @Override // com.amap.api.col.p0933l.AbstractC3820ao
    /* JADX INFO: renamed from: a */
    public void mo3286a(MotionEvent motionEvent) {
        super.mo3286a(motionEvent);
        MotionEvent motionEvent2 = this.f5865g;
        int pointerCount = motionEvent2.getPointerCount();
        int pointerCount2 = motionEvent.getPointerCount();
        if (pointerCount2 == 2 && pointerCount2 == pointerCount) {
            this.f5857q = -1.0f;
            this.f5858r = -1.0f;
            float x = motionEvent2.getX(0);
            float y = motionEvent2.getY(0);
            float x2 = motionEvent2.getX(1);
            float y2 = motionEvent2.getY(1);
            this.f5850a = x2 - x;
            this.f5851b = y2 - y;
            float x3 = motionEvent.getX(0);
            float y3 = motionEvent.getY(0);
            float x4 = motionEvent.getX(1);
            float y4 = motionEvent.getY(1);
            this.f5852c = x4 - x3;
            this.f5853d = y4 - y3;
            this.f5859s = x3 - x;
            this.f5860t = y3 - y;
            this.f5861u = x4 - x2;
            this.f5862v = y4 - y2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final PointF m3285a(int i) {
        if (i == 0) {
            return new PointF(this.f5859s, this.f5860t);
        }
        return new PointF(this.f5861u, this.f5862v);
    }

    /* JADX INFO: renamed from: a */
    public static float m3283a(MotionEvent motionEvent, int i) {
        float x = (i + motionEvent.getX()) - motionEvent.getRawX();
        if (1 < motionEvent.getPointerCount()) {
            return motionEvent.getX(1) + x;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: b */
    public static float m3284b(MotionEvent motionEvent, int i) {
        float y = (i + motionEvent.getY()) - motionEvent.getRawY();
        if (1 < motionEvent.getPointerCount()) {
            return motionEvent.getY(1) + y;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3287a(MotionEvent motionEvent, int i, int i2) {
        int i3;
        int i4 = this.f5870l;
        if (i4 == 0 || (i3 = this.f5871m) == 0) {
            float f = this.f5863e.getResources().getDisplayMetrics().widthPixels;
            float f2 = this.f5854n;
            this.f5855o = f - f2;
            this.f5856p = r0.heightPixels - f2;
        } else {
            float f3 = this.f5854n;
            this.f5855o = i4 - f3;
            this.f5856p = i3 - f3;
        }
        float f4 = this.f5854n;
        float f5 = this.f5855o;
        float f6 = this.f5856p;
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float fM3283a = m3283a(motionEvent, i);
        float fM3284b = m3284b(motionEvent, i2);
        boolean z = rawX < f4 || rawY < f4 || rawX > f5 || rawY > f6;
        boolean z2 = fM3283a < f4 || fM3284b < f4 || fM3283a > f5 || fM3284b > f6;
        return (z && z2) || z || z2;
    }
}
