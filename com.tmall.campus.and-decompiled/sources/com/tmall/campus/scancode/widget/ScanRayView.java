package com.tmall.campus.scancode.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import androidx.appcompat.widget.AppCompatImageView;
import com.alipay.sdk.p048m.p087u.C3774b;

/* JADX INFO: loaded from: classes7.dex */
public class ScanRayView extends AppCompatImageView {
    public ScaleAnimation animation;
    public ScaleFinderView mFinderView;

    public ScanRayView(Context context) {
        super(context);
        this.mFinderView = null;
    }

    public ScanRayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mFinderView = null;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Log.d("ScanRayView", "draw()");
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        ScaleFinderView scaleFinderView = this.mFinderView;
        if (scaleFinderView != null) {
            int i = iArr[0];
            scaleFinderView.setTargetLocation(i, iArr[1], getWidth() + i, iArr[1] + getHeight());
        }
        super.draw(canvas);
    }

    public void startScaleAnimation() {
        setVisibility(0);
        if (this.animation == null) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.0f, 0.0f, 1.0f);
            this.animation = scaleAnimation;
            scaleAnimation.setDuration(C3774b.f5560a);
            this.animation.setFillAfter(true);
            this.animation.setRepeatCount(-1);
            this.animation.setInterpolator(new AccelerateDecelerateInterpolator());
            startAnimation(this.animation);
        }
    }

    public void setFinderView(ScaleFinderView scaleFinderView) {
        this.mFinderView = scaleFinderView;
    }
}
