package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.amap.api.col.p0933l.C3821ap;
import com.amap.api.col.p0933l.C3822aq;
import com.amap.api.col.p0933l.C3824as;
import com.amap.api.col.p0933l.C3825at;
import com.amap.api.maps.model.AMapGestureListener;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.message.HoverGestureMapMessage;
import com.autonavi.base.amap.mapcore.message.MoveGestureMapMessage;
import com.autonavi.base.amap.mapcore.message.RotateGestureMapMessage;
import com.autonavi.base.amap.mapcore.message.ScaleGestureMapMessage;
import com.autonavi.base.p230ae.gmap.gesture.EAMapPlatformGestureInfo;

/* JADX INFO: renamed from: com.amap.api.col.3l.z */
/* JADX INFO: compiled from: GlMapGestureDetector.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4115z {

    /* JADX INFO: renamed from: a */
    public IAMapDelegate f8040a;

    /* JADX INFO: renamed from: b */
    public Context f8041b;

    /* JADX INFO: renamed from: c */
    public GestureDetector f8042c;

    /* JADX INFO: renamed from: d */
    public AMapGestureListener f8043d;

    /* JADX INFO: renamed from: e */
    public C3824as f8044e;

    /* JADX INFO: renamed from: f */
    public C3822aq f8045f;

    /* JADX INFO: renamed from: g */
    public C3821ap f8046g;

    /* JADX INFO: renamed from: h */
    public C3825at f8047h;

    /* JADX INFO: renamed from: r */
    public int f8057r;

    /* JADX INFO: renamed from: s */
    public int f8058s;

    /* JADX INFO: renamed from: i */
    public boolean f8048i = false;

    /* JADX INFO: renamed from: j */
    public int f8049j = 0;

    /* JADX INFO: renamed from: k */
    public int f8050k = 0;

    /* JADX INFO: renamed from: l */
    public int f8051l = 0;

    /* JADX INFO: renamed from: m */
    public int f8052m = 0;

    /* JADX INFO: renamed from: n */
    public int f8053n = 0;

    /* JADX INFO: renamed from: o */
    public boolean f8054o = false;

    /* JADX INFO: renamed from: p */
    public boolean f8055p = false;

    /* JADX INFO: renamed from: q */
    public boolean f8056q = true;

    /* JADX INFO: renamed from: t */
    public Handler f8059t = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m5681g(C4115z c4115z) {
        int i = c4115z.f8050k;
        c4115z.f8050k = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m5682h(C4115z c4115z) {
        int i = c4115z.f8051l;
        c4115z.f8051l = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ int m5686l(C4115z c4115z) {
        int i = c4115z.f8049j;
        c4115z.f8049j = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ int m5687m(C4115z c4115z) {
        int i = c4115z.f8052m;
        c4115z.f8052m = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ boolean m5688n(C4115z c4115z) {
        c4115z.f8056q = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m5691a(AMapGestureListener aMapGestureListener) {
        this.f8043d = aMapGestureListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m5689a() {
        this.f8049j = 0;
        this.f8051l = 0;
        this.f8050k = 0;
        this.f8052m = 0;
        this.f8053n = 0;
    }

    public C4115z(IAMapDelegate iAMapDelegate) {
        byte b2 = 0;
        this.f8041b = iAMapDelegate.getContext();
        this.f8040a = iAMapDelegate;
        a aVar = new a(this, b2);
        GestureDetector gestureDetector = new GestureDetector(this.f8041b, aVar, this.f8059t);
        this.f8042c = gestureDetector;
        gestureDetector.setOnDoubleTapListener(aVar);
        this.f8044e = new C3824as(this.f8041b, new d(this, b2));
        this.f8045f = new C3822aq(this.f8041b, new c(this, b2));
        this.f8046g = new C3821ap(this.f8041b, new b(this, b2));
        this.f8047h = new C3825at(this.f8041b, new e(this, b2));
    }

    /* JADX INFO: renamed from: a */
    public final void m5690a(int i, int i2) {
        this.f8057r = i;
        this.f8058s = i2;
        C3824as c3824as = this.f8044e;
        if (c3824as != null) {
            c3824as.m3308a(i, i2);
        }
        C3822aq c3822aq = this.f8045f;
        if (c3822aq != null) {
            c3822aq.m3290a(i, i2);
        }
        C3821ap c3821ap = this.f8046g;
        if (c3821ap != null) {
            c3821ap.m3290a(i, i2);
        }
        C3825at c3825at = this.f8047h;
        if (c3825at != null) {
            c3825at.m3290a(i, i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m5693b() {
        return this.f8057r;
    }

    /* JADX INFO: renamed from: c */
    public final int m5694c() {
        return this.f8058s;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5692a(MotionEvent motionEvent) {
        if (this.f8053n < motionEvent.getPointerCount()) {
            this.f8053n = motionEvent.getPointerCount();
        }
        if ((motionEvent.getAction() & 255) == 0) {
            this.f8055p = false;
            this.f8056q = false;
        }
        if (motionEvent.getAction() == 6 && motionEvent.getPointerCount() > 0) {
            this.f8055p = true;
        }
        if (this.f8054o && this.f8053n >= 2) {
            this.f8054o = false;
        }
        try {
            int[] iArr = {0, 0};
            IAMapDelegate iAMapDelegate = this.f8040a;
            if (iAMapDelegate != null && iAMapDelegate.getGLMapView() != null) {
                this.f8040a.getGLMapView().getLocationOnScreen(iArr);
            }
            if (this.f8043d != null) {
                if (motionEvent.getAction() == 0) {
                    this.f8043d.onDown(motionEvent.getX(), motionEvent.getY());
                } else if (motionEvent.getAction() == 1) {
                    this.f8043d.onUp(motionEvent.getX(), motionEvent.getY());
                }
            }
            this.f8042c.onTouchEvent(motionEvent);
            this.f8046g.m3294b(motionEvent, iArr[0], iArr[1]);
            if (!this.f8048i || this.f8052m <= 0) {
                this.f8047h.m3294b(motionEvent, iArr[0], iArr[1]);
                if (!this.f8054o) {
                    this.f8044e.m3309a(motionEvent);
                    this.f8045f.m3294b(motionEvent, iArr[0], iArr[1]);
                }
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.z$a */
    /* JADX INFO: compiled from: GlMapGestureDetector.java */
    public class a implements GestureDetector.OnDoubleTapListener, GestureDetector.OnGestureListener {

        /* JADX INFO: renamed from: a */
        public float f8060a;

        /* JADX INFO: renamed from: b */
        public long f8061b;

        /* JADX INFO: renamed from: d */
        public int f8063d;

        /* JADX INFO: renamed from: e */
        public EAMapPlatformGestureInfo f8064e;

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }

        public a() {
            this.f8063d = 0;
            this.f8060a = 0.0f;
            this.f8064e = new EAMapPlatformGestureInfo();
            this.f8061b = 0L;
        }

        public /* synthetic */ a(C4115z c4115z, byte b) {
            this();
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            C4115z.this.f8054o = false;
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            AMapGestureListener aMapGestureListener = C4115z.this.f8043d;
            if (aMapGestureListener != null) {
                aMapGestureListener.onFling(f, f2);
            }
            try {
                if (C4115z.this.f8040a.getUiSettings().isScrollGesturesEnabled() && C4115z.this.f8052m <= 0 && C4115z.this.f8050k <= 0 && C4115z.this.f8051l == 0 && !C4115z.this.f8056q) {
                    EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8064e;
                    eAMapPlatformGestureInfo.mGestureState = 3;
                    eAMapPlatformGestureInfo.mGestureType = 3;
                    eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent2.getX(), motionEvent2.getY()};
                    int engineIDWithGestureInfo = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8064e);
                    C4115z.this.f8040a.onFling();
                    C4115z.this.f8040a.getGLMapEngine().startMapSlidAnim(engineIDWithGestureInfo, new Point((int) motionEvent2.getX(), (int) motionEvent2.getY()), f, f2);
                }
                return true;
            } catch (Throwable th) {
                C3987gv.m4789b(th, "GLMapGestrureDetector", "onFling");
                th.printStackTrace();
                return true;
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            if (C4115z.this.f8053n == 1) {
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8064e;
                eAMapPlatformGestureInfo.mGestureState = 3;
                eAMapPlatformGestureInfo.mGestureType = 7;
                eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                C4115z.this.f8040a.onLongPress(C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8064e), motionEvent);
                AMapGestureListener aMapGestureListener = C4115z.this.f8043d;
                if (aMapGestureListener != null) {
                    aMapGestureListener.onLongPress(motionEvent.getX(), motionEvent.getY());
                }
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            AMapGestureListener aMapGestureListener = C4115z.this.f8043d;
            if (aMapGestureListener == null) {
                return false;
            }
            aMapGestureListener.onScroll(f, f2);
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            try {
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8064e;
                eAMapPlatformGestureInfo.mGestureState = 3;
                eAMapPlatformGestureInfo.mGestureType = 7;
                eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                C4115z.this.f8040a.getGLMapEngine().clearAnimations(C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8064e), false);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            C4115z.this.f8042c.setIsLongpressEnabled(false);
            this.f8063d = motionEvent.getPointerCount();
            AMapGestureListener aMapGestureListener = C4115z.this.f8043d;
            if (aMapGestureListener != null) {
                aMapGestureListener.onDoubleTap(motionEvent.getX(), motionEvent.getY());
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (this.f8063d < motionEvent.getPointerCount()) {
                this.f8063d = motionEvent.getPointerCount();
            }
            int action = motionEvent.getAction() & 255;
            if (this.f8063d != 1) {
                return false;
            }
            try {
                if (!C4115z.this.f8040a.getUiSettings().isZoomGesturesEnabled()) {
                    return false;
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "GLMapGestrureDetector", "onDoubleTapEvent");
                th.printStackTrace();
            }
            if (action == 0) {
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8064e;
                eAMapPlatformGestureInfo.mGestureState = 1;
                eAMapPlatformGestureInfo.mGestureType = 9;
                eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                int engineIDWithGestureInfo = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8064e);
                this.f8060a = motionEvent.getY();
                C4115z.this.f8040a.addGestureMapMessage(engineIDWithGestureInfo, ScaleGestureMapMessage.obtain(100, 1.0f, 0, 0));
                this.f8061b = SystemClock.uptimeMillis();
            } else if (action == 2) {
                C4115z.this.f8054o = true;
                float y = this.f8060a - motionEvent.getY();
                if (Math.abs(y) >= 20.0f) {
                    EAMapPlatformGestureInfo eAMapPlatformGestureInfo2 = this.f8064e;
                    eAMapPlatformGestureInfo2.mGestureState = 2;
                    eAMapPlatformGestureInfo2.mGestureType = 9;
                    eAMapPlatformGestureInfo2.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                    C4115z.this.f8040a.addGestureMapMessage(C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8064e), ScaleGestureMapMessage.obtain(101, (y * 4.0f) / C4115z.this.f8040a.getMapHeight(), 0, 0));
                    this.f8060a = motionEvent.getY();
                }
            } else {
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo3 = this.f8064e;
                eAMapPlatformGestureInfo3.mGestureState = 3;
                eAMapPlatformGestureInfo3.mGestureType = 9;
                eAMapPlatformGestureInfo3.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                int engineIDWithGestureInfo2 = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8064e);
                C4115z.this.f8042c.setIsLongpressEnabled(true);
                C4115z.this.f8040a.addGestureMapMessage(engineIDWithGestureInfo2, ScaleGestureMapMessage.obtain(102, 1.0f, 0, 0));
                if (action != 1) {
                    C4115z.this.f8054o = false;
                } else {
                    C4115z.this.f8040a.setGestureStatus(engineIDWithGestureInfo2, 3);
                    long jUptimeMillis = SystemClock.uptimeMillis() - this.f8061b;
                    if (C4115z.this.f8054o && jUptimeMillis >= 200) {
                        C4115z.this.f8054o = false;
                    } else {
                        return C4115z.this.f8040a.onDoubleTap(engineIDWithGestureInfo2, motionEvent);
                    }
                }
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (C4115z.this.f8053n != 1) {
                return false;
            }
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8064e;
            eAMapPlatformGestureInfo.mGestureState = 3;
            eAMapPlatformGestureInfo.mGestureType = 8;
            eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
            int engineIDWithGestureInfo = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8064e);
            AMapGestureListener aMapGestureListener = C4115z.this.f8043d;
            if (aMapGestureListener != null) {
                try {
                    aMapGestureListener.onSingleTap(motionEvent.getX(), motionEvent.getY());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            return C4115z.this.f8040a.onSingleTapConfirmed(engineIDWithGestureInfo, motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.z$d */
    /* JADX INFO: compiled from: GlMapGestureDetector.java */
    public class d extends C3824as.a {

        /* JADX INFO: renamed from: b */
        public boolean f8070b;

        /* JADX INFO: renamed from: c */
        public boolean f8071c;

        /* JADX INFO: renamed from: d */
        public boolean f8072d;

        /* JADX INFO: renamed from: e */
        public Point f8073e;

        /* JADX INFO: renamed from: f */
        public float[] f8074f;

        /* JADX INFO: renamed from: g */
        public float f8075g;

        /* JADX INFO: renamed from: h */
        public float[] f8076h;

        /* JADX INFO: renamed from: i */
        public float f8077i;

        /* JADX INFO: renamed from: j */
        public EAMapPlatformGestureInfo f8078j;

        public d() {
            this.f8070b = false;
            this.f8071c = false;
            this.f8072d = false;
            this.f8073e = new Point();
            this.f8074f = new float[10];
            this.f8075g = 0.0f;
            this.f8076h = new float[10];
            this.f8077i = 0.0f;
            this.f8078j = new EAMapPlatformGestureInfo();
        }

        public /* synthetic */ d(C4115z c4115z, byte b) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
        @Override // com.amap.api.col.p0933l.C3824as.a
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean mo3326a(C3824as c3824as) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8078j;
            eAMapPlatformGestureInfo.mGestureState = 2;
            eAMapPlatformGestureInfo.mGestureType = 4;
            boolean z = false;
            boolean z2 = true;
            eAMapPlatformGestureInfo.mLocation = new float[]{c3824as.m3307a().getX(), c3824as.m3307a().getY()};
            int engineIDWithGestureInfo = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8078j);
            float fM3317h = c3824as.m3317h();
            float fM3318i = c3824as.m3318i();
            int iM3310b = (int) c3824as.m3310b();
            int iM3312c = (int) c3824as.m3312c();
            float fAbs = Math.abs(iM3310b - this.f8073e.x);
            float fAbs2 = Math.abs(iM3312c - this.f8073e.y);
            Point point = this.f8073e;
            point.x = iM3310b;
            point.y = iM3312c;
            float fLog = (float) Math.log(fM3317h);
            if (C4115z.this.f8050k <= 0 && Math.abs(fLog) > 0.2f) {
                this.f8072d = true;
            }
            try {
                if (C4115z.this.f8040a.getUiSettings().isZoomGesturesEnabled()) {
                    if (!this.f8070b && 0.06f < Math.abs(fLog)) {
                        this.f8070b = true;
                    }
                    if (this.f8070b) {
                        if (0.01f < Math.abs(fLog)) {
                            if (fAbs > 2.0f || fAbs2 > 2.0f) {
                                try {
                                    if (Math.abs(fLog) >= 0.02f) {
                                        if (fM3318i > 0.0f) {
                                            float f = fLog / fM3318i;
                                            this.f8075g = f;
                                            this.f8074f[C4115z.this.f8050k % 10] = Math.abs(f);
                                            C4115z.m5681g(C4115z.this);
                                            C4115z.this.f8040a.addGestureMapMessage(engineIDWithGestureInfo, ScaleGestureMapMessage.obtain(101, fLog, iM3310b, iM3312c));
                                            if (fLog > 0.0f) {
                                                C4115z.this.f8040a.setGestureStatus(engineIDWithGestureInfo, 1);
                                            } else {
                                                C4115z.this.f8040a.setGestureStatus(engineIDWithGestureInfo, 2);
                                            }
                                        }
                                    }
                                    z = true;
                                } catch (Throwable th) {
                                    th = th;
                                    z = true;
                                    C3987gv.m4789b(th, "GLMapGestrureDetector", "onScaleRotate");
                                    th.printStackTrace();
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (C4115z.this.f8040a.getUiSettings().isRotateGesturesEnabled() && !C4115z.this.f8040a.isLockMapAngle(engineIDWithGestureInfo) && !this.f8072d) {
                    float fM3325j = c3824as.m3325j();
                    if (!this.f8071c && Math.abs(fM3325j) >= 4.0f) {
                        this.f8071c = true;
                    }
                    if (this.f8071c && 1.0f < Math.abs(fM3325j) && ((fAbs <= 4.0f && fAbs2 <= 4.0f) || Math.abs(fM3325j) >= 2.0f)) {
                        float f2 = fM3325j / fM3318i;
                        this.f8077i = f2;
                        this.f8076h[C4115z.this.f8051l % 10] = Math.abs(f2);
                        C4115z.m5682h(C4115z.this);
                        C4115z.this.f8040a.addGestureMapMessage(engineIDWithGestureInfo, RotateGestureMapMessage.obtain(101, fM3325j, iM3310b, iM3312c));
                        try {
                            C4115z.this.f8040a.setGestureStatus(engineIDWithGestureInfo, 6);
                            return true;
                        } catch (Throwable th3) {
                            th = th3;
                            C3987gv.m4789b(th, "GLMapGestrureDetector", "onScaleRotate");
                            th.printStackTrace();
                            return z2;
                        }
                    }
                }
                return z;
            } catch (Throwable th4) {
                th = th4;
                z2 = z;
            }
        }

        @Override // com.amap.api.col.p0933l.C3824as.a
        /* JADX INFO: renamed from: b */
        public final boolean mo3327b(C3824as c3824as) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8078j;
            eAMapPlatformGestureInfo.mGestureState = 1;
            eAMapPlatformGestureInfo.mGestureType = 4;
            eAMapPlatformGestureInfo.mLocation = new float[]{c3824as.m3307a().getX(), c3824as.m3307a().getY()};
            int engineIDWithGestureInfo = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8078j);
            int iM3310b = (int) c3824as.m3310b();
            int iM3312c = (int) c3824as.m3312c();
            this.f8072d = false;
            Point point = this.f8073e;
            point.x = iM3310b;
            point.y = iM3312c;
            this.f8070b = false;
            this.f8071c = false;
            C4115z.this.f8040a.addGestureMapMessage(engineIDWithGestureInfo, ScaleGestureMapMessage.obtain(100, 1.0f, iM3310b, iM3312c));
            try {
                if (C4115z.this.f8040a.getUiSettings().isRotateGesturesEnabled() && !C4115z.this.f8040a.isLockMapAngle(engineIDWithGestureInfo)) {
                    IAMapDelegate iAMapDelegate = C4115z.this.f8040a;
                    iAMapDelegate.addGestureMapMessage(engineIDWithGestureInfo, RotateGestureMapMessage.obtain(100, iAMapDelegate.getMapAngle(engineIDWithGestureInfo), iM3310b, iM3312c));
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "GLMapGestrureDetector", "onScaleRotateBegin");
                th.printStackTrace();
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:49:0x011e  */
        @Override // com.amap.api.col.p0933l.C3824as.a
        /* JADX INFO: renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void mo3328c(C3824as c3824as) {
            float f;
            float f2;
            float preciseLevel;
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8078j;
            eAMapPlatformGestureInfo.mGestureState = 3;
            eAMapPlatformGestureInfo.mGestureType = 4;
            eAMapPlatformGestureInfo.mLocation = new float[]{c3824as.m3307a().getX(), c3824as.m3307a().getY()};
            int engineIDWithGestureInfo = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8078j);
            this.f8072d = false;
            C4115z.this.f8040a.addGestureMapMessage(engineIDWithGestureInfo, ScaleGestureMapMessage.obtain(102, 1.0f, 0, 0));
            if (C4115z.this.f8050k > 0) {
                int i = C4115z.this.f8050k > 10 ? 10 : C4115z.this.f8050k;
                float f3 = 0.0f;
                for (int i2 = 0; i2 < 10; i2++) {
                    float[] fArr = this.f8074f;
                    f3 += fArr[i2];
                    fArr[i2] = 0.0f;
                }
                float f4 = f3 / i;
                if (0.004f <= f4) {
                    float f5 = f4 * 300.0f;
                    if (f5 >= 1.5f) {
                        f5 = 1.5f;
                    }
                    if (this.f8075g < 0.0f) {
                        f5 = -f5;
                    }
                    preciseLevel = C4115z.this.f8040a.getPreciseLevel(engineIDWithGestureInfo) + f5;
                } else {
                    preciseLevel = -9999.0f;
                }
                this.f8075g = 0.0f;
                f = preciseLevel;
            } else {
                f = -9999.0f;
            }
            if (C4115z.this.f8040a.isLockMapAngle(engineIDWithGestureInfo)) {
                f2 = -9999.0f;
            } else {
                try {
                    if (C4115z.this.f8040a.getUiSettings().isRotateGesturesEnabled()) {
                        IAMapDelegate iAMapDelegate = C4115z.this.f8040a;
                        iAMapDelegate.addGestureMapMessage(engineIDWithGestureInfo, RotateGestureMapMessage.obtain(102, iAMapDelegate.getMapAngle(engineIDWithGestureInfo), 0, 0));
                    }
                } catch (Throwable th) {
                    C3987gv.m4789b(th, "GLMapGestrureDetector", "onScaleRotateEnd");
                    th.printStackTrace();
                }
                if (C4115z.this.f8051l > 0) {
                    C4115z.this.f8040a.setGestureStatus(engineIDWithGestureInfo, 6);
                    int i3 = C4115z.this.f8051l > 10 ? 10 : C4115z.this.f8051l;
                    float f6 = 0.0f;
                    for (int i4 = 0; i4 < 10; i4++) {
                        float[] fArr2 = this.f8076h;
                        f6 += fArr2[i4];
                        fArr2[i4] = 0.0f;
                    }
                    float f7 = f6 / i3;
                    if (0.1f <= f7) {
                        float f8 = f7 * 200.0f;
                        int mapAngle = ((int) C4115z.this.f8040a.getMapAngle(engineIDWithGestureInfo)) % 360;
                        if (f8 >= 60.0f) {
                            f8 = 60.0f;
                        }
                        if (this.f8077i < 0.0f) {
                            f8 = -f8;
                        }
                        f2 = ((int) (mapAngle + f8)) % 360;
                    } else {
                        f2 = -9999.0f;
                    }
                    this.f8075g = 0.0f;
                }
            }
            if (f == -9999.0f && f2 == -9999.0f) {
                return;
            }
            C4115z.this.f8040a.getGLMapEngine().startPivotZoomRotateAnim(engineIDWithGestureInfo, this.f8073e, f, (int) f2, 500);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.z$c */
    /* JADX INFO: compiled from: GlMapGestureDetector.java */
    public class c implements C3822aq.a {

        /* JADX INFO: renamed from: b */
        public EAMapPlatformGestureInfo f8068b;

        public c() {
            this.f8068b = new EAMapPlatformGestureInfo();
        }

        public /* synthetic */ c(C4115z c4115z, byte b) {
            this();
        }

        @Override // com.amap.api.col.p0933l.C3822aq.a
        /* JADX INFO: renamed from: a */
        public final boolean mo3301a(C3822aq c3822aq) {
            if (C4115z.this.f8048i) {
                return true;
            }
            try {
                if (C4115z.this.f8040a.getUiSettings().isScrollGesturesEnabled()) {
                    if (!C4115z.this.f8055p) {
                        EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8068b;
                        eAMapPlatformGestureInfo.mGestureState = 2;
                        eAMapPlatformGestureInfo.mGestureType = 3;
                        eAMapPlatformGestureInfo.mLocation = new float[]{c3822aq.m3295c().getX(), c3822aq.m3295c().getY()};
                        int engineIDWithGestureInfo = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8068b);
                        PointF pointFM3300d = c3822aq.m3300d();
                        float f = C4115z.this.f8049j == 0 ? 4.0f : 1.0f;
                        if (Math.abs(pointFM3300d.x) <= f && Math.abs(pointFM3300d.y) <= f) {
                            return false;
                        }
                        if (C4115z.this.f8049j == 0) {
                            C4115z.this.f8040a.getGLMapEngine().clearAnimations(engineIDWithGestureInfo, false);
                        }
                        C4115z.this.f8040a.addGestureMapMessage(engineIDWithGestureInfo, MoveGestureMapMessage.obtain(101, pointFM3300d.x, pointFM3300d.y, c3822aq.m3295c().getX(), c3822aq.m3295c().getY()));
                        C4115z.m5686l(C4115z.this);
                        return true;
                    }
                }
                return true;
            } catch (Throwable th) {
                C3987gv.m4789b(th, "GLMapGestrureDetector", "onMove");
                th.printStackTrace();
                return true;
            }
        }

        @Override // com.amap.api.col.p0933l.C3822aq.a
        /* JADX INFO: renamed from: b */
        public final boolean mo3302b(C3822aq c3822aq) {
            try {
                if (!C4115z.this.f8040a.getUiSettings().isScrollGesturesEnabled()) {
                    return true;
                }
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8068b;
                eAMapPlatformGestureInfo.mGestureState = 1;
                eAMapPlatformGestureInfo.mGestureType = 3;
                eAMapPlatformGestureInfo.mLocation = new float[]{c3822aq.m3295c().getX(), c3822aq.m3295c().getY()};
                C4115z.this.f8040a.addGestureMapMessage(C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8068b), MoveGestureMapMessage.obtain(100, 0.0f, 0.0f, c3822aq.m3295c().getX(), c3822aq.m3295c().getY()));
                return true;
            } catch (Throwable th) {
                C3987gv.m4789b(th, "GLMapGestrureDetector", "onMoveBegin");
                th.printStackTrace();
                return true;
            }
        }

        @Override // com.amap.api.col.p0933l.C3822aq.a
        /* JADX INFO: renamed from: c */
        public final void mo3303c(C3822aq c3822aq) {
            try {
                if (C4115z.this.f8040a.getUiSettings().isScrollGesturesEnabled()) {
                    EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8068b;
                    eAMapPlatformGestureInfo.mGestureState = 3;
                    eAMapPlatformGestureInfo.mGestureType = 3;
                    eAMapPlatformGestureInfo.mLocation = new float[]{c3822aq.m3295c().getX(), c3822aq.m3295c().getY()};
                    int engineIDWithGestureInfo = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8068b);
                    if (C4115z.this.f8049j > 0) {
                        C4115z.this.f8040a.setGestureStatus(engineIDWithGestureInfo, 5);
                    }
                    C4115z.this.f8040a.addGestureMapMessage(engineIDWithGestureInfo, MoveGestureMapMessage.obtain(102, 0.0f, 0.0f, c3822aq.m3295c().getX(), c3822aq.m3295c().getY()));
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "GLMapGestrureDetector", "onMoveEnd");
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.z$b */
    /* JADX INFO: compiled from: GlMapGestureDetector.java */
    public class b implements C3821ap.a {

        /* JADX INFO: renamed from: b */
        public EAMapPlatformGestureInfo f8066b;

        public b() {
            this.f8066b = new EAMapPlatformGestureInfo();
        }

        public /* synthetic */ b(C4115z c4115z, byte b) {
            this();
        }

        @Override // com.amap.api.col.p0933l.C3821ap.a
        /* JADX INFO: renamed from: a */
        public final boolean mo3297a(C3821ap c3821ap) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8066b;
            eAMapPlatformGestureInfo.mGestureState = 2;
            eAMapPlatformGestureInfo.mGestureType = 6;
            eAMapPlatformGestureInfo.mLocation = new float[]{c3821ap.m3295c().getX(), c3821ap.m3295c().getY()};
            try {
                if (!C4115z.this.f8040a.getUiSettings().isTiltGesturesEnabled()) {
                    return true;
                }
                int engineIDWithGestureInfo = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8066b);
                if (C4115z.this.f8040a.isLockMapCameraDegree(engineIDWithGestureInfo) || C4115z.this.f8051l > 3) {
                    return false;
                }
                float f = c3821ap.m3296d().x;
                float f2 = c3821ap.m3296d().y;
                if (!C4115z.this.f8048i) {
                    PointF pointFM3285a = c3821ap.m3285a(0);
                    PointF pointFM3285a2 = c3821ap.m3285a(1);
                    float f3 = pointFM3285a.y;
                    if (((f3 > 10.0f && pointFM3285a2.y > 10.0f) || (f3 < -10.0f && pointFM3285a2.y < -10.0f)) && Math.abs(f2) > 10.0f && Math.abs(f) < 10.0f) {
                        C4115z.this.f8048i = true;
                    }
                }
                if (C4115z.this.f8048i) {
                    C4115z.this.f8048i = true;
                    float f4 = f2 / 6.0f;
                    if (Math.abs(f4) > 1.0f) {
                        C4115z.this.f8040a.addGestureMapMessage(engineIDWithGestureInfo, HoverGestureMapMessage.obtain(101, f4));
                        C4115z.m5687m(C4115z.this);
                    }
                }
                return true;
            } catch (Throwable th) {
                C3987gv.m4789b(th, "GLMapGestrureDetector", "onHove");
                th.printStackTrace();
                return true;
            }
        }

        @Override // com.amap.api.col.p0933l.C3821ap.a
        /* JADX INFO: renamed from: b */
        public final boolean mo3298b(C3821ap c3821ap) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8066b;
            eAMapPlatformGestureInfo.mGestureState = 1;
            eAMapPlatformGestureInfo.mGestureType = 6;
            eAMapPlatformGestureInfo.mLocation = new float[]{c3821ap.m3295c().getX(), c3821ap.m3295c().getY()};
            try {
                if (!C4115z.this.f8040a.getUiSettings().isTiltGesturesEnabled()) {
                    return true;
                }
                int engineIDWithGestureInfo = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8066b);
                if (C4115z.this.f8040a.isLockMapCameraDegree(engineIDWithGestureInfo)) {
                    return false;
                }
                IAMapDelegate iAMapDelegate = C4115z.this.f8040a;
                iAMapDelegate.addGestureMapMessage(engineIDWithGestureInfo, HoverGestureMapMessage.obtain(100, iAMapDelegate.getCameraDegree(engineIDWithGestureInfo)));
                return true;
            } catch (Throwable th) {
                C3987gv.m4789b(th, "GLMapGestrureDetector", "onHoveBegin");
                th.printStackTrace();
                return true;
            }
        }

        @Override // com.amap.api.col.p0933l.C3821ap.a
        /* JADX INFO: renamed from: c */
        public final void mo3299c(C3821ap c3821ap) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8066b;
            eAMapPlatformGestureInfo.mGestureState = 3;
            eAMapPlatformGestureInfo.mGestureType = 6;
            eAMapPlatformGestureInfo.mLocation = new float[]{c3821ap.m3295c().getX(), c3821ap.m3295c().getY()};
            try {
                if (C4115z.this.f8040a.getUiSettings().isTiltGesturesEnabled()) {
                    int engineIDWithGestureInfo = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8066b);
                    if (C4115z.this.f8040a.isLockMapCameraDegree(engineIDWithGestureInfo)) {
                        return;
                    }
                    if (C4115z.this.f8040a.getCameraDegree(engineIDWithGestureInfo) >= 0.0f && C4115z.this.f8052m > 0) {
                        C4115z.this.f8040a.setGestureStatus(engineIDWithGestureInfo, 7);
                    }
                    C4115z.this.f8048i = false;
                    IAMapDelegate iAMapDelegate = C4115z.this.f8040a;
                    iAMapDelegate.addGestureMapMessage(engineIDWithGestureInfo, HoverGestureMapMessage.obtain(102, iAMapDelegate.getCameraDegree(engineIDWithGestureInfo)));
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "GLMapGestrureDetector", "onHoveEnd");
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.z$e */
    /* JADX INFO: compiled from: GlMapGestureDetector.java */
    public class e extends C3825at.b {

        /* JADX INFO: renamed from: a */
        public EAMapPlatformGestureInfo f8079a;

        public e() {
            this.f8079a = new EAMapPlatformGestureInfo();
        }

        public /* synthetic */ e(C4115z c4115z, byte b) {
            this();
        }

        @Override // com.amap.api.col.p0933l.C3825at.a
        /* JADX INFO: renamed from: a */
        public final void mo3331a(C3825at c3825at) {
            try {
                if (C4115z.this.f8040a.getUiSettings().isZoomGesturesEnabled() && Math.abs(c3825at.m3329d()) <= 10.0f && Math.abs(c3825at.m3330e()) <= 10.0f && c3825at.m3293b() < 200) {
                    C4115z.m5688n(C4115z.this);
                    EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f8079a;
                    eAMapPlatformGestureInfo.mGestureState = 2;
                    eAMapPlatformGestureInfo.mGestureType = 2;
                    eAMapPlatformGestureInfo.mLocation = new float[]{c3825at.m3295c().getX(), c3825at.m3295c().getY()};
                    int engineIDWithGestureInfo = C4115z.this.f8040a.getEngineIDWithGestureInfo(this.f8079a);
                    C4115z.this.f8040a.setGestureStatus(engineIDWithGestureInfo, 4);
                    C4115z.this.f8040a.zoomOut(engineIDWithGestureInfo);
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "GLMapGestrureDetector", "onZoomOut");
                th.printStackTrace();
            }
        }
    }
}
