package com.taobao.android.megadesign.ZoomableGesture;

import android.view.ScaleGestureDetector;

/* JADX INFO: loaded from: classes6.dex */
public class MegaImageZoomableScaleGestureListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public static final int FIRST_SCALE_BEGIN = 1;
    public static final int NOT_FIRST_SCALE = 2;
    public static final int NO_STATUS = 0;
    private int status = 0;

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        if (this.status == 0) {
            this.status = 1;
        }
        return true;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }
}
