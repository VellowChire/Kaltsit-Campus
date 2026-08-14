package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;

/* JADX INFO: renamed from: com.amap.api.col.3l.ao */
/* JADX INFO: compiled from: BaseGestureDetector.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3820ao {

    /* JADX INFO: renamed from: e */
    public final Context f5863e;

    /* JADX INFO: renamed from: f */
    public boolean f5864f;

    /* JADX INFO: renamed from: g */
    public MotionEvent f5865g;

    /* JADX INFO: renamed from: h */
    public MotionEvent f5866h;

    /* JADX INFO: renamed from: i */
    public float f5867i;

    /* JADX INFO: renamed from: j */
    public float f5868j;

    /* JADX INFO: renamed from: k */
    public long f5869k;

    /* JADX INFO: renamed from: l */
    public int f5870l = 0;

    /* JADX INFO: renamed from: m */
    public int f5871m = 0;

    /* JADX INFO: renamed from: a */
    public abstract void mo3291a(int i, MotionEvent motionEvent);

    /* JADX INFO: renamed from: a */
    public abstract void mo3292a(int i, MotionEvent motionEvent, int i2, int i3);

    /* JADX INFO: renamed from: a */
    public final void m3290a(int i, int i2) {
        this.f5870l = i;
        this.f5871m = i2;
    }

    public AbstractC3820ao(Context context) {
        this.f5863e = context;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3294b(MotionEvent motionEvent, int i, int i2) {
        int action = motionEvent.getAction() & 255;
        if (!this.f5864f) {
            mo3292a(action, motionEvent, i, i2);
            return true;
        }
        mo3291a(action, motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void mo3286a(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = this.f5865g;
        MotionEvent motionEvent3 = this.f5866h;
        if (motionEvent3 != null) {
            motionEvent3.recycle();
            this.f5866h = null;
        }
        this.f5866h = MotionEvent.obtain(motionEvent);
        this.f5869k = motionEvent.getEventTime() - motionEvent2.getEventTime();
        this.f5867i = motionEvent.getPressure(motionEvent.getActionIndex());
        this.f5868j = motionEvent2.getPressure(motionEvent2.getActionIndex());
    }

    /* JADX INFO: renamed from: a */
    public void mo3289a() {
        MotionEvent motionEvent = this.f5865g;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.f5865g = null;
        }
        MotionEvent motionEvent2 = this.f5866h;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
            this.f5866h = null;
        }
        this.f5864f = false;
    }

    /* JADX INFO: renamed from: b */
    public final long m3293b() {
        return this.f5869k;
    }

    /* JADX INFO: renamed from: b */
    public static PointF m3288b(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        float x = 0.0f;
        float y = 0.0f;
        for (int i = 0; i < pointerCount; i++) {
            x += motionEvent.getX(i);
            y += motionEvent.getY(i);
        }
        float f = pointerCount;
        return new PointF(x / f, y / f);
    }

    /* JADX INFO: renamed from: c */
    public final MotionEvent m3295c() {
        return this.f5866h;
    }
}
