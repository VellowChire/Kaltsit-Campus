package com.amap.api.col.p0933l;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.amap.api.col.3l.ar */
/* JADX INFO: compiled from: ScaleGestureDetector.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3823ar {

    /* JADX INFO: renamed from: a */
    public final Context f5886a;

    /* JADX INFO: renamed from: b */
    public final a f5887b;

    /* JADX INFO: renamed from: c */
    public boolean f5888c;

    /* JADX INFO: renamed from: d */
    public MotionEvent f5889d;

    /* JADX INFO: renamed from: e */
    public MotionEvent f5890e;

    /* JADX INFO: renamed from: f */
    public float f5891f;

    /* JADX INFO: renamed from: g */
    public float f5892g;

    /* JADX INFO: renamed from: h */
    public float f5893h;

    /* JADX INFO: renamed from: i */
    public float f5894i;

    /* JADX INFO: renamed from: j */
    public float f5895j;

    /* JADX INFO: renamed from: k */
    public float f5896k;

    /* JADX INFO: renamed from: l */
    public float f5897l;

    /* JADX INFO: renamed from: m */
    public float f5898m;

    /* JADX INFO: renamed from: n */
    public float f5899n;

    /* JADX INFO: renamed from: o */
    public float f5900o;

    /* JADX INFO: renamed from: p */
    public float f5901p;

    /* JADX INFO: renamed from: q */
    public long f5902q;

    /* JADX INFO: renamed from: r */
    public final float f5903r;

    /* JADX INFO: renamed from: s */
    public float f5904s;

    /* JADX INFO: renamed from: t */
    public float f5905t;

    /* JADX INFO: renamed from: u */
    public boolean f5906u;

    /* JADX INFO: renamed from: v */
    public boolean f5907v;

    /* JADX INFO: renamed from: w */
    public int f5908w;

    /* JADX INFO: renamed from: x */
    public int f5909x;

    /* JADX INFO: renamed from: y */
    public boolean f5910y;

    /* JADX INFO: renamed from: z */
    public int f5911z = 0;

    /* JADX INFO: renamed from: A */
    public int f5885A = 0;

    /* JADX INFO: renamed from: com.amap.api.col.3l.ar$a */
    /* JADX INFO: compiled from: ScaleGestureDetector.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo3322a(C3823ar c3823ar);

        /* JADX INFO: renamed from: b */
        boolean mo3323b(C3823ar c3823ar);

        /* JADX INFO: renamed from: c */
        void mo3324c(C3823ar c3823ar);
    }

    /* JADX INFO: renamed from: a */
    public final MotionEvent m3307a() {
        return this.f5890e;
    }

    public C3823ar(Context context, a aVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f5886a = context;
        this.f5887b = aVar;
        this.f5903r = viewConfiguration.getScaledEdgeSlop();
    }

    /* JADX INFO: renamed from: a */
    public final void m3308a(int i, int i2) {
        this.f5911z = i;
        this.f5885A = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02b2  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m3309a(MotionEvent motionEvent) {
        int iM3306a;
        int iM3306a2;
        int i;
        int iM3306a3;
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            m3319j();
        }
        boolean z = false;
        if (this.f5907v) {
            return false;
        }
        if (this.f5888c) {
            if (action == 1) {
                m3319j();
            } else if (action == 2) {
                m3311b(motionEvent);
                if (this.f5900o / this.f5901p > 0.67f && this.f5887b.mo3322a(this)) {
                    this.f5889d.recycle();
                    this.f5889d = MotionEvent.obtain(motionEvent);
                }
            } else if (action == 3) {
                this.f5887b.mo3324c(this);
                m3319j();
            } else if (action == 5) {
                this.f5887b.mo3324c(this);
                int i2 = this.f5908w;
                int i3 = this.f5909x;
                m3319j();
                this.f5889d = MotionEvent.obtain(motionEvent);
                if (!this.f5910y) {
                    i2 = i3;
                }
                this.f5908w = i2;
                this.f5909x = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.f5910y = false;
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f5908w);
                if (iFindPointerIndex < 0 || this.f5908w == this.f5909x) {
                    int i4 = this.f5908w;
                    int i5 = this.f5909x;
                    this.f5908w = motionEvent.getPointerId(m3306a(motionEvent, i4 != i5 ? i5 : -1, iFindPointerIndex));
                }
                m3311b(motionEvent);
                this.f5888c = this.f5887b.mo3323b(this);
            } else if (action == 6) {
                int pointerCount = motionEvent.getPointerCount();
                int actionIndex = motionEvent.getActionIndex();
                int pointerId = motionEvent.getPointerId(actionIndex);
                if (pointerCount > 2) {
                    int i6 = this.f5908w;
                    if (pointerId == i6) {
                        int iM3306a4 = m3306a(motionEvent, this.f5909x, actionIndex);
                        if (iM3306a4 >= 0) {
                            this.f5887b.mo3324c(this);
                            this.f5908w = motionEvent.getPointerId(iM3306a4);
                            this.f5910y = true;
                            this.f5889d = MotionEvent.obtain(motionEvent);
                            m3311b(motionEvent);
                            this.f5888c = this.f5887b.mo3323b(this);
                        } else {
                            z = true;
                        }
                        this.f5889d.recycle();
                        this.f5889d = MotionEvent.obtain(motionEvent);
                        m3311b(motionEvent);
                        if (z) {
                        }
                    } else {
                        if (pointerId == this.f5909x) {
                            int iM3306a5 = m3306a(motionEvent, i6, actionIndex);
                            if (iM3306a5 >= 0) {
                                this.f5887b.mo3324c(this);
                                this.f5909x = motionEvent.getPointerId(iM3306a5);
                                this.f5910y = false;
                                this.f5889d = MotionEvent.obtain(motionEvent);
                                m3311b(motionEvent);
                                this.f5888c = this.f5887b.mo3323b(this);
                            }
                        }
                        this.f5889d.recycle();
                        this.f5889d = MotionEvent.obtain(motionEvent);
                        m3311b(motionEvent);
                        if (z) {
                        }
                    }
                } else {
                    m3311b(motionEvent);
                    int i7 = this.f5908w;
                    if (pointerId == i7) {
                        i7 = this.f5909x;
                    }
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(i7);
                    this.f5891f = motionEvent.getX(iFindPointerIndex2);
                    this.f5892g = motionEvent.getY(iFindPointerIndex2);
                    this.f5887b.mo3324c(this);
                    m3319j();
                    this.f5908w = i7;
                    this.f5910y = true;
                }
            }
        } else if (action == 0) {
            this.f5908w = motionEvent.getPointerId(0);
            this.f5910y = true;
        } else if (action == 1) {
            m3319j();
        } else if (action != 2) {
            if (action == 5) {
                int i8 = this.f5911z;
                if (i8 == 0 || (i = this.f5885A) == 0) {
                    float f = this.f5886a.getResources().getDisplayMetrics().widthPixels;
                    float f2 = this.f5903r;
                    this.f5904s = f - f2;
                    this.f5905t = r0.heightPixels - f2;
                } else {
                    float f3 = this.f5903r;
                    this.f5904s = i8 - f3;
                    this.f5905t = i - f3;
                }
                MotionEvent motionEvent2 = this.f5889d;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.f5889d = MotionEvent.obtain(motionEvent);
                this.f5902q = 0L;
                int actionIndex2 = motionEvent.getActionIndex();
                int iFindPointerIndex3 = motionEvent.findPointerIndex(this.f5908w);
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                this.f5909x = pointerId2;
                if (iFindPointerIndex3 < 0 || iFindPointerIndex3 == actionIndex2) {
                    iFindPointerIndex3 = m3306a(motionEvent, iFindPointerIndex3 != actionIndex2 ? pointerId2 : -1, iFindPointerIndex3);
                    this.f5908w = motionEvent.getPointerId(iFindPointerIndex3);
                }
                this.f5910y = false;
                m3311b(motionEvent);
                float f4 = this.f5903r;
                float f5 = this.f5904s;
                float f6 = this.f5905t;
                float fM3304a = m3304a(motionEvent, iFindPointerIndex3);
                float fM3305b = m3305b(motionEvent, iFindPointerIndex3);
                float fM3304a2 = m3304a(motionEvent, actionIndex2);
                float fM3305b2 = m3305b(motionEvent, actionIndex2);
                boolean z2 = fM3304a < f4 || fM3305b < f4 || fM3304a > f5 || fM3305b > f6;
                boolean z3 = fM3304a2 < f4 || fM3305b2 < f4 || fM3304a2 > f5 || fM3305b2 > f6;
                if (z2 && z3) {
                    this.f5891f = -1.0f;
                    this.f5892g = -1.0f;
                    this.f5906u = true;
                } else if (z2) {
                    this.f5891f = motionEvent.getX(actionIndex2);
                    this.f5892g = motionEvent.getY(actionIndex2);
                    this.f5906u = true;
                } else if (z3) {
                    this.f5891f = motionEvent.getX(iFindPointerIndex3);
                    this.f5892g = motionEvent.getY(iFindPointerIndex3);
                    this.f5906u = true;
                } else {
                    this.f5906u = false;
                    this.f5888c = this.f5887b.mo3323b(this);
                }
            } else if (action == 6 && this.f5906u) {
                int pointerCount2 = motionEvent.getPointerCount();
                int actionIndex3 = motionEvent.getActionIndex();
                int pointerId3 = motionEvent.getPointerId(actionIndex3);
                if (pointerCount2 > 2) {
                    int i9 = this.f5908w;
                    if (pointerId3 == i9) {
                        int iM3306a6 = m3306a(motionEvent, this.f5909x, actionIndex3);
                        if (iM3306a6 >= 0) {
                            this.f5908w = motionEvent.getPointerId(iM3306a6);
                        }
                    } else if (pointerId3 == this.f5909x && (iM3306a3 = m3306a(motionEvent, i9, actionIndex3)) >= 0) {
                        this.f5909x = motionEvent.getPointerId(iM3306a3);
                    }
                } else {
                    int i10 = this.f5908w;
                    if (pointerId3 == i10) {
                        i10 = this.f5909x;
                    }
                    int iFindPointerIndex4 = motionEvent.findPointerIndex(i10);
                    if (iFindPointerIndex4 < 0) {
                        this.f5907v = true;
                        if (this.f5888c) {
                            this.f5887b.mo3324c(this);
                        }
                        return false;
                    }
                    this.f5908w = motionEvent.getPointerId(iFindPointerIndex4);
                    this.f5910y = true;
                    this.f5909x = -1;
                    this.f5891f = motionEvent.getX(iFindPointerIndex4);
                    this.f5892g = motionEvent.getY(iFindPointerIndex4);
                }
            }
        } else if (this.f5906u) {
            float f7 = this.f5903r;
            float f8 = this.f5904s;
            float f9 = this.f5905t;
            int iFindPointerIndex5 = motionEvent.findPointerIndex(this.f5908w);
            int iFindPointerIndex6 = motionEvent.findPointerIndex(this.f5909x);
            float fM3304a3 = m3304a(motionEvent, iFindPointerIndex5);
            float fM3305b3 = m3305b(motionEvent, iFindPointerIndex5);
            float fM3304a4 = m3304a(motionEvent, iFindPointerIndex6);
            float fM3305b4 = m3305b(motionEvent, iFindPointerIndex6);
            boolean z4 = fM3304a3 < f7 || fM3305b3 < f7 || fM3304a3 > f8 || fM3305b3 > f9;
            boolean z5 = fM3304a4 < f7 || fM3305b4 < f7 || fM3304a4 > f8 || fM3305b4 > f9;
            if (z4 && (iM3306a2 = m3306a(motionEvent, this.f5909x, iFindPointerIndex5)) >= 0) {
                this.f5908w = motionEvent.getPointerId(iM3306a2);
                m3304a(motionEvent, iM3306a2);
                m3305b(motionEvent, iM3306a2);
                z4 = false;
                iFindPointerIndex5 = iM3306a2;
            }
            if (z5 && (iM3306a = m3306a(motionEvent, this.f5908w, iFindPointerIndex6)) >= 0) {
                this.f5909x = motionEvent.getPointerId(iM3306a);
                m3304a(motionEvent, iM3306a);
                m3305b(motionEvent, iM3306a);
                z5 = false;
                iFindPointerIndex6 = iM3306a;
            }
            if (z4 && z5) {
                this.f5891f = -1.0f;
                this.f5892g = -1.0f;
            } else if (z4) {
                this.f5891f = motionEvent.getX(iFindPointerIndex6);
                this.f5892g = motionEvent.getY(iFindPointerIndex6);
            } else if (z5) {
                this.f5891f = motionEvent.getX(iFindPointerIndex5);
                this.f5892g = motionEvent.getY(iFindPointerIndex5);
            } else {
                this.f5906u = false;
                this.f5888c = this.f5887b.mo3323b(this);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final int m3306a(MotionEvent motionEvent, int i, int i2) {
        int pointerCount = motionEvent.getPointerCount();
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        for (int i3 = 0; i3 < pointerCount; i3++) {
            if (i3 != i2 && i3 != iFindPointerIndex) {
                float f = this.f5903r;
                float f2 = this.f5904s;
                float f3 = this.f5905t;
                float fM3304a = m3304a(motionEvent, i3);
                float fM3305b = m3305b(motionEvent, i3);
                if (fM3304a >= f && fM3305b >= f && fM3304a <= f2 && fM3305b <= f3) {
                    return i3;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static float m3304a(MotionEvent motionEvent, int i) {
        if (i < 0) {
            return Float.MIN_VALUE;
        }
        if (i == 0) {
            return motionEvent.getRawX();
        }
        return motionEvent.getX(i) + (motionEvent.getRawX() - motionEvent.getX());
    }

    /* JADX INFO: renamed from: b */
    public static float m3305b(MotionEvent motionEvent, int i) {
        if (i < 0) {
            return Float.MIN_VALUE;
        }
        if (i == 0) {
            return motionEvent.getRawY();
        }
        return motionEvent.getY(i) + (motionEvent.getRawY() - motionEvent.getY());
    }

    /* JADX INFO: renamed from: b */
    public final void m3311b(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = this.f5890e;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        this.f5890e = MotionEvent.obtain(motionEvent);
        this.f5897l = -1.0f;
        this.f5898m = -1.0f;
        this.f5899n = -1.0f;
        MotionEvent motionEvent3 = this.f5889d;
        int iFindPointerIndex = motionEvent3.findPointerIndex(this.f5908w);
        int iFindPointerIndex2 = motionEvent3.findPointerIndex(this.f5909x);
        int iFindPointerIndex3 = motionEvent.findPointerIndex(this.f5908w);
        int iFindPointerIndex4 = motionEvent.findPointerIndex(this.f5909x);
        if (iFindPointerIndex < 0 || iFindPointerIndex2 < 0 || iFindPointerIndex3 < 0 || iFindPointerIndex4 < 0) {
            this.f5907v = true;
            if (this.f5888c) {
                this.f5887b.mo3324c(this);
                return;
            }
            return;
        }
        float x = motionEvent3.getX(iFindPointerIndex);
        float y = motionEvent3.getY(iFindPointerIndex);
        float x2 = motionEvent3.getX(iFindPointerIndex2);
        float y2 = motionEvent3.getY(iFindPointerIndex2);
        float x3 = motionEvent.getX(iFindPointerIndex3);
        float y3 = motionEvent.getY(iFindPointerIndex3);
        float x4 = motionEvent.getX(iFindPointerIndex4) - x3;
        float y4 = motionEvent.getY(iFindPointerIndex4) - y3;
        this.f5893h = x2 - x;
        this.f5894i = y2 - y;
        this.f5895j = x4;
        this.f5896k = y4;
        this.f5891f = x3 + (x4 * 0.5f);
        this.f5892g = y3 + (y4 * 0.5f);
        this.f5902q = motionEvent.getEventTime() - motionEvent3.getEventTime();
        this.f5900o = motionEvent.getPressure(iFindPointerIndex3) + motionEvent.getPressure(iFindPointerIndex4);
        this.f5901p = motionEvent3.getPressure(iFindPointerIndex) + motionEvent3.getPressure(iFindPointerIndex2);
    }

    /* JADX INFO: renamed from: j */
    public final void m3319j() {
        MotionEvent motionEvent = this.f5889d;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.f5889d = null;
        }
        MotionEvent motionEvent2 = this.f5890e;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
            this.f5890e = null;
        }
        this.f5906u = false;
        this.f5888c = false;
        this.f5908w = -1;
        this.f5909x = -1;
        this.f5907v = false;
    }

    /* JADX INFO: renamed from: b */
    public final float m3310b() {
        return this.f5891f;
    }

    /* JADX INFO: renamed from: c */
    public final float m3312c() {
        return this.f5892g;
    }

    /* JADX INFO: renamed from: k */
    public final float m3320k() {
        if (this.f5897l == -1.0f) {
            float f = this.f5895j;
            float f2 = this.f5896k;
            this.f5897l = (float) Math.sqrt((f * f) + (f2 * f2));
        }
        return this.f5897l;
    }

    /* JADX INFO: renamed from: d */
    public final float m3313d() {
        return this.f5895j;
    }

    /* JADX INFO: renamed from: e */
    public final float m3314e() {
        return this.f5896k;
    }

    /* JADX INFO: renamed from: l */
    public final float m3321l() {
        if (this.f5898m == -1.0f) {
            float f = this.f5893h;
            float f2 = this.f5894i;
            this.f5898m = (float) Math.sqrt((f * f) + (f2 * f2));
        }
        return this.f5898m;
    }

    /* JADX INFO: renamed from: f */
    public final float m3315f() {
        return this.f5893h;
    }

    /* JADX INFO: renamed from: g */
    public final float m3316g() {
        return this.f5894i;
    }

    /* JADX INFO: renamed from: h */
    public final float m3317h() {
        if (this.f5899n == -1.0f) {
            this.f5899n = m3320k() / m3321l();
        }
        return this.f5899n;
    }

    /* JADX INFO: renamed from: i */
    public final long m3318i() {
        return this.f5902q;
    }
}
