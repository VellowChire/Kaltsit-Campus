package com.taobao.android.megadesign.ZoomableGesture;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.MotionEventCompat;

/* JADX INFO: loaded from: classes6.dex */
public class MegaImageZoomableGestureHandler implements View.OnTouchListener {
    public static final int DOUBLE_DRAG = 2;
    private static final float MAX_ANGLE_DIFFERENCE = 20.0f;
    private static final float MAX_DISTANCE_DIFFERENCE = 100.0f;
    public static final int NONE = 0;
    public static final int SINGLE_DRAG = 1;
    private DoubleDragMoveListener doubleDragMoveListener;
    private MotionEvent onDownMotionEvent;
    private SingleDragMoveListener singleDragMoveListener;
    private int mode = 2;
    private PointF lastSinglePoint = new PointF();
    private int mActivePointerId = -1;
    private PointF lastFinger1 = new PointF();
    private PointF lastFinger2 = new PointF();

    public interface DoubleDragMoveListener {
        void doubleDragMoveEvent(float f, float f2);
    }

    public interface SingleDragMoveListener {
        void singleDragMoveEvent(float f, float f2);
    }

    public static float getMaxAngleDifference() {
        return 20.0f;
    }

    public static float getMaxDistanceDifference() {
        return 100.0f;
    }

    public MegaImageZoomableGestureHandler() {
    }

    public MegaImageZoomableGestureHandler(Context context, AttributeSet attributeSet) {
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        int pointerCount = motionEvent.getPointerCount();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mode = 1;
            return true;
        }
        if (actionMasked == 2) {
            int i2 = this.mode;
            if (i2 == 1 && pointerCount == 1) {
                int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.mActivePointerId);
                if (iFindPointerIndex < 0) {
                    return true;
                }
                float x = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
                float y = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
                PointF pointF = this.lastSinglePoint;
                this.singleDragMoveListener.singleDragMoveEvent(x - pointF.x, y - pointF.y);
                this.lastSinglePoint.set(x, y);
            } else if (i2 == 2 && pointerCount == 2) {
                float x2 = motionEvent.getX(0);
                float y2 = motionEvent.getY(0);
                float x3 = motionEvent.getX(1);
                float y3 = motionEvent.getY(1);
                PointF pointF2 = this.lastFinger1;
                float f = x2 - pointF2.x;
                float f2 = y2 - pointF2.y;
                PointF pointF3 = this.lastFinger2;
                float f3 = x3 - pointF3.x;
                float f4 = y3 - pointF3.y;
                double d = f2;
                double d2 = f;
                double d3 = f4;
                double d4 = f3;
                double dAbs = Math.abs(Math.toDegrees(Math.atan2(d, d2)) - Math.toDegrees(Math.atan2(d3, d4)));
                double dMin = Math.min(dAbs, 360.0d - dAbs);
                double dAbs2 = Math.abs(Math.hypot(d2, d) - Math.hypot(d4, d3));
                if (dMin <= 20.0d && dAbs2 <= 100.0d) {
                    this.doubleDragMoveListener.doubleDragMoveEvent((f + f3) / 2.0f, (f2 + f4) / 2.0f);
                }
                this.lastFinger1.set(x2, y2);
                this.lastFinger2.set(x3, y3);
                return true;
            }
        } else if (actionMasked != 5) {
            if (actionMasked == 6 && pointerCount == 2) {
                this.mode = 1;
                int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.mActivePointerId) {
                    i = actionIndex == 0 ? 1 : 0;
                    float x4 = MotionEventCompat.getX(motionEvent, i);
                    float y4 = MotionEventCompat.getY(motionEvent, i);
                    this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, i);
                    this.lastSinglePoint.set(x4, y4);
                } else {
                    i = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.lastSinglePoint.set(motionEvent.getX(i), motionEvent.getY(i));
                }
            }
        } else if (pointerCount == 2) {
            this.mode = 2;
            this.lastFinger1.set(motionEvent.getX(0), motionEvent.getY(0));
            this.lastFinger2.set(motionEvent.getX(1), motionEvent.getY(1));
        }
        return true;
    }

    public void setDoubleDragMoveListener(DoubleDragMoveListener doubleDragMoveListener) {
        this.doubleDragMoveListener = doubleDragMoveListener;
    }

    public void setSingleDragMoveListener(SingleDragMoveListener singleDragMoveListener) {
        this.singleDragMoveListener = singleDragMoveListener;
    }

    public void refreshData() {
        this.mode = 2;
        this.lastSinglePoint = new PointF();
        this.lastFinger1 = new PointF();
        this.lastFinger2 = new PointF();
        this.onDownMotionEvent = null;
    }

    public void setOnDownMotionEvent(MotionEvent motionEvent) {
        this.onDownMotionEvent = motionEvent;
        this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, 0);
    }
}
