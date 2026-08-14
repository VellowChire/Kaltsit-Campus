package com.taobao.android.dinamicx.view;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;

/* JADX INFO: loaded from: classes6.dex */
public class DXNativeProgressView extends View {
    private Paint backgroundPaint;
    private RectF backgroundRect;
    private int cornerRadius;
    private DinamicXEngine engine;
    private OnProgressChangeListener listener;
    private float maxProgress;
    private float progress;
    private Paint progressPaint;
    private final RectF progressRect;
    private int sectionDuration;
    ValueAnimator valueAnimator;

    public interface OnProgressChangeListener {
        void onProgressChange(float f, int i);
    }

    public DXNativeProgressView(DinamicXEngine dinamicXEngine, Context context) {
        super(context);
        this.progressRect = new RectF();
        this.progress = 0.0f;
        this.maxProgress = 100.0f;
        this.sectionDuration = 0;
        this.cornerRadius = 0;
        init();
        this.engine = dinamicXEngine;
    }

    public void init() {
        Paint paint = new Paint();
        this.backgroundPaint = paint;
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        this.backgroundPaint.setColor(-16777216);
        this.backgroundRect = new RectF();
        Paint paint2 = new Paint();
        this.progressPaint = paint2;
        paint2.setStyle(style);
        this.progressPaint.setColor(-1);
    }

    public void setSectionDuration(int i) {
        this.sectionDuration = i;
    }

    public float getProgress() {
        return this.progress;
    }

    public void setProgress(float f) {
        invalidate();
        this.progress = f;
        onProgressChange();
    }

    public void setProgressWithoutAnim(float f) {
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.valueAnimator.cancel();
        }
        if (this.progress == f) {
            return;
        }
        invalidate();
        this.progress = f;
        onProgressChange();
    }

    private void onProgressChange() {
        OnProgressChangeListener onProgressChangeListener = this.listener;
        if (onProgressChangeListener != null) {
            onProgressChangeListener.onProgressChange(getProgress(), 0);
        }
    }

    public OnProgressChangeListener getProgressChangeListener() {
        return this.listener;
    }

    public void setProgressChangeListener(OnProgressChangeListener onProgressChangeListener) {
        this.listener = onProgressChangeListener;
    }

    public void setProgressColor(int i) {
        this.progressPaint.setColor(i);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.backgroundPaint.setColor(i);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.backgroundRect == null) {
            return;
        }
        this.maxProgress = Math.min(100.0f, this.maxProgress);
        int i = getLayoutParams().height;
        float f = getLayoutParams().width;
        int i2 = (int) ((this.progress / 100.0f) * f);
        RectF rectF = this.backgroundRect;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f, f2);
        int i3 = this.cornerRadius;
        canvas.drawRoundRect(rectF, i3, i3, this.backgroundPaint);
        this.progressRect.set(0.0f, 0.0f, i2, f2);
        RectF rectF2 = this.progressRect;
        int i4 = this.cornerRadius;
        canvas.drawRoundRect(rectF2, i4, i4, this.progressPaint);
    }

    public void startProgress(int i) {
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.valueAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "progress", i, 100.0f);
        this.valueAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(this.sectionDuration);
        this.valueAnimator.setInterpolator(new LinearInterpolator());
        this.valueAnimator.start();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.valueAnimator.end();
        }
        super.onDetachedFromWindow();
    }

    public void setCornerRadius(int i) {
        this.cornerRadius = DXScreenTool.ap2px(this.engine, getContext(), i);
    }
}
