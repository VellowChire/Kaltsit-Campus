package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.kwad.sdk.utils.C15571az;
import com.kwad.sdk.utils.HandlerC15610cc;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.d */
/* JADX INFO: loaded from: classes5.dex */
public class C13739d extends GestureDetector implements HandlerC15610cc.a {

    /* JADX INFO: renamed from: Ym */
    private static final int f59229Ym = ViewConfiguration.getLongPressTimeout();

    /* JADX INFO: renamed from: Yn */
    private static final int f59230Yn = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: Yo */
    public static final int f59231Yo = ViewConfiguration.getDoubleTapTimeout();

    /* JADX INFO: renamed from: YA */
    private boolean f59232YA;

    /* JADX INFO: renamed from: YB */
    private float f59233YB;

    /* JADX INFO: renamed from: YC */
    private float f59234YC;

    /* JADX INFO: renamed from: YD */
    private float f59235YD;

    /* JADX INFO: renamed from: YE */
    private float f59236YE;

    /* JADX INFO: renamed from: YF */
    private boolean f59237YF;

    /* JADX INFO: renamed from: YG */
    private long f59238YG;

    /* JADX INFO: renamed from: Yh */
    private int f59239Yh;

    /* JADX INFO: renamed from: Yi */
    private int f59240Yi;

    /* JADX INFO: renamed from: Yj */
    private int f59241Yj;

    /* JADX INFO: renamed from: Yk */
    private int f59242Yk;

    /* JADX INFO: renamed from: Yl */
    private int f59243Yl;

    /* JADX INFO: renamed from: Yp */
    private final GestureDetector.OnGestureListener f59244Yp;

    /* JADX INFO: renamed from: Yq */
    private GestureDetector.OnDoubleTapListener f59245Yq;

    /* JADX INFO: renamed from: Yr */
    private boolean f59246Yr;

    /* JADX INFO: renamed from: Ys */
    private boolean f59247Ys;

    /* JADX INFO: renamed from: Yt */
    private boolean f59248Yt;

    /* JADX INFO: renamed from: Yu */
    private boolean f59249Yu;

    /* JADX INFO: renamed from: Yv */
    private boolean f59250Yv;

    /* JADX INFO: renamed from: Yw */
    private boolean f59251Yw;

    /* JADX INFO: renamed from: Yx */
    private boolean f59252Yx;

    /* JADX INFO: renamed from: Yy */
    private MotionEvent f59253Yy;

    /* JADX INFO: renamed from: Yz */
    private MotionEvent f59254Yz;

    /* JADX INFO: renamed from: jk */
    private final Handler f59255jk;
    private VelocityTracker mVelocityTracker;

    public C13739d(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    private C13739d(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        super(context, onGestureListener, null);
        this.f59238YG = f59231Yo;
        this.f59255jk = new HandlerC15610cc(this);
        this.f59244Yp = onGestureListener;
        if (onGestureListener instanceof GestureDetector.OnDoubleTapListener) {
            setOnDoubleTapListener((GestureDetector.OnDoubleTapListener) onGestureListener);
        }
        init(context);
    }

    private void init(Context context) {
        int scaledDoubleTapSlop;
        int touchSlop;
        C15571az.checkNotNull(this.f59244Yp);
        this.f59237YF = true;
        int i = 300;
        if (context == null) {
            touchSlop = ViewConfiguration.getTouchSlop();
            this.f59242Yk = ViewConfiguration.getMinimumFlingVelocity();
            this.f59243Yl = ViewConfiguration.getMaximumFlingVelocity();
            scaledDoubleTapSlop = 300;
            i = touchSlop;
        } else {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
            scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
            this.f59242Yk = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f59243Yl = viewConfiguration.getScaledMaximumFlingVelocity();
            touchSlop = scaledTouchSlop;
        }
        this.f59239Yh = touchSlop * touchSlop;
        this.f59240Yi = i * i;
        this.f59241Yj = scaledDoubleTapSlop * scaledDoubleTapSlop;
    }

    @Override // android.view.GestureDetector
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f59245Yq = onDoubleTapListener;
    }

    @Override // android.view.GestureDetector
    public void setIsLongpressEnabled(boolean z) {
        this.f59237YF = z;
    }

    @Override // android.view.GestureDetector
    public boolean isLongpressEnabled() {
        return this.f59237YF;
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnDoubleTap;
        MotionEvent motionEvent2;
        boolean zOnFling;
        GestureDetector.OnDoubleTapListener onDoubleTapListener;
        int action = motionEvent.getAction();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int i = action & 255;
        boolean z = i == 6;
        int actionIndex = z ? motionEvent.getActionIndex() : -1;
        boolean z2 = (motionEvent.getFlags() & 8) != 0;
        int pointerCount = motionEvent.getPointerCount();
        float x = 0.0f;
        float y = 0.0f;
        for (int i2 = 0; i2 < pointerCount; i2++) {
            if (actionIndex != i2) {
                x += motionEvent.getX(i2);
                y += motionEvent.getY(i2);
            }
        }
        float f = z ? pointerCount - 1 : pointerCount;
        float f2 = x / f;
        float f3 = y / f;
        if (i == 0) {
            if (this.f59245Yq == null) {
                zOnDoubleTap = false;
            } else {
                boolean zHasMessages = this.f59255jk.hasMessages(3);
                if (zHasMessages) {
                    this.f59255jk.removeMessages(3);
                }
                MotionEvent motionEvent3 = this.f59253Yy;
                if (motionEvent3 != null && (motionEvent2 = this.f59254Yz) != null && zHasMessages && m63819a(motionEvent3, motionEvent2, motionEvent)) {
                    this.f59232YA = true;
                    zOnDoubleTap = this.f59245Yq.onDoubleTap(this.f59253Yy) | this.f59245Yq.onDoubleTapEvent(motionEvent);
                } else {
                    this.f59255jk.sendEmptyMessageDelayed(3, this.f59238YG);
                    zOnDoubleTap = false;
                }
            }
            this.f59233YB = f2;
            this.f59235YD = f2;
            this.f59234YC = f3;
            this.f59236YE = f3;
            MotionEvent motionEvent4 = this.f59253Yy;
            if (motionEvent4 != null) {
                motionEvent4.recycle();
            }
            this.f59253Yy = MotionEvent.obtain(motionEvent);
            this.f59250Yv = true;
            this.f59251Yw = true;
            this.f59246Yr = true;
            this.f59248Yt = false;
            this.f59247Ys = false;
            if (this.f59237YF) {
                this.f59255jk.removeMessages(2);
                this.f59255jk.sendEmptyMessageAtTime(2, this.f59253Yy.getDownTime() + ((long) f59229Ym));
            }
            this.f59255jk.sendEmptyMessageAtTime(1, this.f59253Yy.getDownTime() + ((long) f59230Yn));
            return zOnDoubleTap | this.f59244Yp.onDown(motionEvent);
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    cancel();
                    return false;
                }
                if (i == 5) {
                    this.f59233YB = f2;
                    this.f59235YD = f2;
                    this.f59234YC = f3;
                    this.f59236YE = f3;
                    m63820sP();
                    return false;
                }
                if (i != 6) {
                    return false;
                }
                this.f59233YB = f2;
                this.f59235YD = f2;
                this.f59234YC = f3;
                this.f59236YE = f3;
                this.mVelocityTracker.computeCurrentVelocity(1000, this.f59243Yl);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId = motionEvent.getPointerId(actionIndex2);
                float xVelocity = this.mVelocityTracker.getXVelocity(pointerId);
                float yVelocity = this.mVelocityTracker.getYVelocity(pointerId);
                for (int i3 = 0; i3 < pointerCount; i3++) {
                    if (i3 != actionIndex2) {
                        int pointerId2 = motionEvent.getPointerId(i3);
                        if ((this.mVelocityTracker.getXVelocity(pointerId2) * xVelocity) + (this.mVelocityTracker.getYVelocity(pointerId2) * yVelocity) < 0.0f) {
                            this.mVelocityTracker.clear();
                            return false;
                        }
                    }
                }
                return false;
            }
            if (this.f59248Yt || this.f59249Yu) {
                return false;
            }
            float f4 = this.f59233YB - f2;
            float f5 = this.f59234YC - f3;
            if (this.f59232YA) {
                return this.f59245Yq.onDoubleTapEvent(motionEvent);
            }
            if (!this.f59250Yv) {
                if (Math.abs(f4) < 1.0f && Math.abs(f5) < 1.0f) {
                    return false;
                }
                boolean zOnScroll = this.f59244Yp.onScroll(this.f59253Yy, motionEvent, f4, f5);
                this.f59233YB = f2;
                this.f59234YC = f3;
                return zOnScroll;
            }
            int i4 = (int) (f2 - this.f59235YD);
            int i5 = (int) (f3 - this.f59236YE);
            int i6 = (i4 * i4) + (i5 * i5);
            if (i6 > (z2 ? 0 : this.f59239Yh)) {
                zOnFling = this.f59244Yp.onScroll(this.f59253Yy, motionEvent, f4, f5);
                this.f59233YB = f2;
                this.f59234YC = f3;
                this.f59250Yv = false;
                this.f59255jk.removeMessages(3);
                this.f59255jk.removeMessages(1);
                this.f59255jk.removeMessages(2);
            } else {
                zOnFling = false;
            }
            if (i6 > (z2 ? 0 : this.f59240Yi)) {
                this.f59251Yw = false;
            }
        } else {
            this.f59246Yr = false;
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            if (this.f59232YA) {
                zOnFling = this.f59245Yq.onDoubleTapEvent(motionEvent);
            } else {
                if (this.f59248Yt) {
                    this.f59255jk.removeMessages(3);
                    this.f59248Yt = false;
                } else if (this.f59250Yv && !this.f59252Yx) {
                    boolean zOnSingleTapUp = this.f59244Yp.onSingleTapUp(motionEvent);
                    if (this.f59247Ys && (onDoubleTapListener = this.f59245Yq) != null) {
                        onDoubleTapListener.onSingleTapConfirmed(motionEvent);
                    }
                    zOnFling = zOnSingleTapUp;
                } else if (!this.f59252Yx) {
                    VelocityTracker velocityTracker = this.mVelocityTracker;
                    int pointerId3 = motionEvent.getPointerId(0);
                    velocityTracker.computeCurrentVelocity(1000, this.f59243Yl);
                    float yVelocity2 = velocityTracker.getYVelocity(pointerId3);
                    float xVelocity2 = velocityTracker.getXVelocity(pointerId3);
                    if (Math.abs(yVelocity2) > this.f59242Yk || Math.abs(xVelocity2) > this.f59242Yk) {
                        zOnFling = this.f59244Yp.onFling(this.f59253Yy, motionEvent, xVelocity2, yVelocity2);
                    }
                }
                zOnFling = false;
            }
            MotionEvent motionEvent5 = this.f59254Yz;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            this.f59254Yz = motionEventObtain;
            VelocityTracker velocityTracker2 = this.mVelocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.mVelocityTracker = null;
            }
            this.f59232YA = false;
            this.f59247Ys = false;
            this.f59252Yx = false;
            this.f59255jk.removeMessages(1);
            this.f59255jk.removeMessages(2);
        }
        return zOnFling;
    }

    private void cancel() {
        this.f59255jk.removeMessages(1);
        this.f59255jk.removeMessages(2);
        this.f59255jk.removeMessages(3);
        this.mVelocityTracker.recycle();
        this.mVelocityTracker = null;
        this.f59232YA = false;
        this.f59246Yr = false;
        this.f59250Yv = false;
        this.f59251Yw = false;
        this.f59247Ys = false;
        this.f59248Yt = false;
        this.f59249Yu = false;
        this.f59252Yx = false;
    }

    /* JADX INFO: renamed from: sP */
    private void m63820sP() {
        this.f59255jk.removeMessages(1);
        this.f59255jk.removeMessages(2);
        this.f59255jk.removeMessages(3);
        this.f59232YA = false;
        this.f59250Yv = false;
        this.f59251Yw = false;
        this.f59247Ys = false;
        this.f59248Yt = false;
        this.f59249Yu = false;
        this.f59252Yx = false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m63819a(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
        if (!this.f59251Yw) {
            return false;
        }
        long eventTime = motionEvent3.getEventTime() - motionEvent2.getEventTime();
        if (eventTime <= this.f59238YG && eventTime >= 10) {
            int x = ((int) motionEvent.getX()) - ((int) motionEvent3.getX());
            int y = ((int) motionEvent.getY()) - ((int) motionEvent3.getY());
            if ((x * x) + (y * y) < ((motionEvent.getFlags() & 8) != 0 ? 0 : this.f59241Yj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: sQ */
    private void m63821sQ() {
        this.f59255jk.removeMessages(3);
        this.f59247Ys = false;
        this.f59248Yt = true;
        this.f59244Yp.onLongPress(this.f59253Yy);
    }

    /* JADX INFO: renamed from: J */
    public final void m63822J(long j) {
        this.f59238YG = j;
    }

    @Override // com.kwad.sdk.utils.HandlerC15610cc.a
    /* JADX INFO: renamed from: a */
    public final void mo59165a(Message message) {
        GestureDetector.OnDoubleTapListener onDoubleTapListener;
        int i = message.what;
        if (i == 1) {
            this.f59244Yp.onShowPress(this.f59253Yy);
            return;
        }
        if (i == 2) {
            m63821sQ();
            return;
        }
        if (i == 3 && (onDoubleTapListener = this.f59245Yq) != null) {
            if (!this.f59246Yr) {
                onDoubleTapListener.onSingleTapConfirmed(this.f59253Yy);
            } else {
                this.f59247Ys = true;
            }
        }
    }
}
