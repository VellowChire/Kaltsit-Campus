package com.alibaba.android.bindingx.core.internal;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public class RotationGestureDetector {
    public float mAnchorX;
    public float mAnchorY;
    public double mAngleDiff;
    public long mCurrTime;
    public boolean mInProgress;
    public OnRotationGestureListener mListener;
    public int[] mPointerIds = new int[2];
    public double mPrevAngle;
    public long mPrevTime;

    public interface OnRotationGestureListener {
        void onRotation(RotationGestureDetector rotationGestureDetector);

        void onRotationBegin(RotationGestureDetector rotationGestureDetector);

        void onRotationEnd(RotationGestureDetector rotationGestureDetector);
    }

    public RotationGestureDetector(OnRotationGestureListener onRotationGestureListener) {
        this.mListener = onRotationGestureListener;
    }

    public final void updateCurrent(MotionEvent motionEvent) {
        this.mPrevTime = this.mCurrTime;
        this.mCurrTime = motionEvent.getEventTime();
        int iFindPointerIndex = motionEvent.findPointerIndex(this.mPointerIds[0]);
        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.mPointerIds[1]);
        if (iFindPointerIndex == -1 || iFindPointerIndex2 == -1) {
            return;
        }
        float x = motionEvent.getX(iFindPointerIndex);
        float y = motionEvent.getY(iFindPointerIndex);
        float x2 = motionEvent.getX(iFindPointerIndex2);
        float y2 = motionEvent.getY(iFindPointerIndex2);
        this.mAnchorX = (x + x2) * 0.5f;
        this.mAnchorY = (y + y2) * 0.5f;
        double d = -Math.atan2(y2 - y, x2 - x);
        if (Double.isNaN(this.mPrevAngle)) {
            this.mAngleDiff = 0.0d;
        } else {
            this.mAngleDiff = this.mPrevAngle - d;
        }
        this.mPrevAngle = d;
        double d2 = this.mAngleDiff;
        if (d2 > 3.141592653589793d) {
            this.mAngleDiff = d2 - 3.141592653589793d;
        } else if (d2 < -3.141592653589793d) {
            this.mAngleDiff = d2 + 3.141592653589793d;
        }
        double d3 = this.mAngleDiff;
        if (d3 > 1.5707963267948966d) {
            this.mAngleDiff = d3 - 3.141592653589793d;
        } else if (d3 < -1.5707963267948966d) {
            this.mAngleDiff = d3 + 3.141592653589793d;
        }
    }

    public final void finish() {
        if (this.mInProgress) {
            this.mInProgress = false;
            int[] iArr = this.mPointerIds;
            iArr[0] = -1;
            iArr[1] = -1;
            OnRotationGestureListener onRotationGestureListener = this.mListener;
            if (onRotationGestureListener != null) {
                onRotationGestureListener.onRotationEnd(this);
            }
            this.mAngleDiff = 0.0d;
            this.mPrevAngle = 0.0d;
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mInProgress = false;
            this.mPointerIds[0] = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.mPointerIds[1] = -1;
        } else if (actionMasked == 1) {
            finish();
        } else if (actionMasked != 2) {
            if (actionMasked == 5) {
                if (!this.mInProgress) {
                    this.mPointerIds[1] = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.mInProgress = true;
                    this.mPrevTime = motionEvent.getEventTime();
                    this.mPrevAngle = Double.NaN;
                    updateCurrent(motionEvent);
                    OnRotationGestureListener onRotationGestureListener = this.mListener;
                    if (onRotationGestureListener != null) {
                        onRotationGestureListener.onRotationBegin(this);
                    }
                }
            } else if (actionMasked == 6 && this.mInProgress) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                int[] iArr = this.mPointerIds;
                if (pointerId == iArr[0] || pointerId == iArr[1]) {
                    finish();
                }
            }
        } else if (this.mInProgress) {
            int[] iArr2 = this.mPointerIds;
            if (iArr2[0] != -1 && iArr2[1] != -1) {
                updateCurrent(motionEvent);
                if (this.mListener != null && getRotationInDegrees() != 0.0d) {
                    this.mListener.onRotation(this);
                }
            }
        }
        return true;
    }

    public double getRotation() {
        return this.mAngleDiff;
    }

    public double getRotationInDegrees() {
        return Math.toDegrees(getRotation());
    }
}
