package com.kwad.components.p890ad.splashscreen.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: loaded from: classes5.dex */
public class KsSplashSlidePathView extends ImageView {

    /* JADX INFO: renamed from: ML */
    private Path f58347ML;

    /* JADX INFO: renamed from: MM */
    private Paint f58348MM;

    /* JADX INFO: renamed from: MN */
    private float f58349MN;

    /* JADX INFO: renamed from: MO */
    private float f58350MO;

    /* JADX INFO: renamed from: MP */
    private float f58351MP;

    /* JADX INFO: renamed from: MQ */
    private float f58352MQ;

    /* JADX INFO: renamed from: MR */
    private int f58353MR;

    /* JADX INFO: renamed from: MS */
    private InterfaceC13553a f58354MS;

    /* JADX INFO: renamed from: MT */
    private GestureDetector f58355MT;

    /* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView$a */
    public interface InterfaceC13553a {
        /* JADX INFO: renamed from: a */
        void mo62582a(float f, float f2, float f3, float f4);

        /* JADX INFO: renamed from: c */
        void mo62583c(MotionEvent motionEvent);
    }

    public KsSplashSlidePathView(Context context) {
        super(context);
        this.f58353MR = Color.parseColor("#66ffffff");
        init();
    }

    public KsSplashSlidePathView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f58353MR = Color.parseColor("#66ffffff");
        init();
    }

    private void init() {
        this.f58347ML = new Path();
        Paint paint = new Paint();
        this.f58348MM = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f58348MM.setStrokeWidth(C14445a.m66635a(getContext(), 15.0f));
        this.f58348MM.setStyle(Paint.Style.STROKE);
        this.f58348MM.setColor(this.f58353MR);
        this.f58348MM.setDither(true);
        this.f58355MT = new GestureDetector(new GestureDetector.OnGestureListener() { // from class: com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.1
            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                if (KsSplashSlidePathView.this.f58354MS == null) {
                    return false;
                }
                KsSplashSlidePathView.this.f58354MS.mo62583c(motionEvent);
                return true;
            }
        });
    }

    public void setOnSlideTouchListener(InterfaceC13553a interfaceC13553a) {
        this.f58354MS = interfaceC13553a;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        m62883f(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: f */
    private void m62883f(MotionEvent motionEvent) {
        if (this.f58355MT.onTouchEvent(motionEvent)) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f58347ML.reset();
            this.f58349MN = motionEvent.getX();
            float y = motionEvent.getY();
            this.f58350MO = y;
            float f = this.f58349MN;
            this.f58351MP = f;
            this.f58352MQ = y;
            this.f58347ML.moveTo(f, y);
            invalidate();
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                return;
            }
            m62882b(motionEvent.getX(), motionEvent.getY());
            invalidate();
            return;
        }
        this.f58347ML.reset();
        invalidate();
        InterfaceC13553a interfaceC13553a = this.f58354MS;
        if (interfaceC13553a != null) {
            interfaceC13553a.mo62582a(this.f58349MN, this.f58350MO, motionEvent.getX(), motionEvent.getY());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m62882b(float f, float f2) {
        float fAbs = Math.abs(f - this.f58351MP);
        float fAbs2 = Math.abs(f2 - this.f58352MQ);
        if (fAbs >= 3.0f || fAbs2 >= 3.0f) {
            Path path = this.f58347ML;
            float f3 = this.f58351MP;
            float f4 = this.f58352MQ;
            path.quadTo(f3, f4, (f + f3) / 2.0f, (f2 + f4) / 2.0f);
            this.f58351MP = f;
            this.f58352MQ = f2;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f58347ML, this.f58348MM);
    }
}
