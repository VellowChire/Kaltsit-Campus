package com.tmall.campus.scancode.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.tmall.campus.scancode.R$drawable;

/* JADX INFO: loaded from: classes7.dex */
public class ScaleFinderView extends View implements View.OnTouchListener {
    public final int ZOOM_PACE;
    public Bitmap angle_leftBottom;
    public Bitmap angle_leftTop;
    public Bitmap angle_rightBottom;
    public Bitmap angle_rightTop;
    public long lastActionUp;
    public float lastDistance;
    public OnZoomOperatedListener onZoomOperatedListener;
    public Paint paint;
    public final int shadowColor;
    public int targetBottom;
    public int targetLeft;
    public int targetRight;
    public int targetTop;

    public interface OnZoomOperatedListener {
        void onZoomReverted();

        void setZoom(float f);
    }

    public ScaleFinderView(Context context) {
        this(context, null);
    }

    public ScaleFinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.shadowColor = -1778384896;
        this.ZOOM_PACE = 30;
        setOnTouchListener(this);
        initAngleBitmap(context);
        initPaint();
    }

    public final void initAngleBitmap(Context context) {
        Resources resources = context.getResources();
        this.angle_leftTop = BitmapFactory.decodeResource(resources, R$drawable.scan_lu);
        this.angle_rightTop = BitmapFactory.decodeResource(resources, R$drawable.scan_ru);
        this.angle_leftBottom = BitmapFactory.decodeResource(resources, R$drawable.scan_ld);
        this.angle_rightBottom = BitmapFactory.decodeResource(resources, R$drawable.scan_rd);
    }

    public final void initPaint() {
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
    }

    public void setTargetLocation(int i, int i2, int i3, int i4) {
        this.targetLeft = i;
        this.targetRight = i3;
        this.targetTop = i2;
        this.targetBottom = i4;
        invalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Log.d("ScaleFinderView", "targetLeft : " + this.targetLeft + ", targetRight : " + this.targetRight + ", targetTop : " + this.targetTop + ", targetBottom : " + this.targetBottom);
        super.draw(canvas);
        if (this.targetLeft == 0 || this.targetRight == 0 || this.targetBottom == 0 || this.targetTop == 0) {
            return;
        }
        drawAngle(canvas);
        drawShadow(canvas);
    }

    public final void drawAngle(Canvas canvas) {
        this.paint.setAlpha(255);
        canvas.drawBitmap(this.angle_leftTop, this.targetLeft, this.targetTop, this.paint);
        canvas.drawBitmap(this.angle_rightTop, this.targetRight - r0.getWidth(), this.targetTop, this.paint);
        canvas.drawBitmap(this.angle_leftBottom, this.targetLeft, this.targetBottom - r0.getHeight(), this.paint);
        canvas.drawBitmap(this.angle_rightBottom, this.targetRight - r0.getWidth(), this.targetBottom - this.angle_rightBottom.getHeight(), this.paint);
    }

    public final void drawShadow(Canvas canvas) {
        this.paint.setColor(-1778384896);
        canvas.drawRect(0.0f, 0.0f, getWidth(), this.targetTop, this.paint);
        canvas.drawRect(0.0f, this.targetTop, this.targetLeft, this.targetBottom, this.paint);
        canvas.drawRect(this.targetRight, this.targetTop, getWidth(), this.targetBottom, this.paint);
        canvas.drawRect(0.0f, this.targetBottom, getWidth(), getHeight(), this.paint);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        OnZoomOperatedListener onZoomOperatedListener;
        Log.d("ScaleFinderView", motionEvent.toString());
        if (view != this) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            this.lastDistance = 0.0f;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastActionUp < 500) {
                OnZoomOperatedListener onZoomOperatedListener2 = this.onZoomOperatedListener;
                if (onZoomOperatedListener2 != null) {
                    onZoomOperatedListener2.onZoomReverted();
                }
                this.lastActionUp = 0L;
            } else {
                this.lastActionUp = jCurrentTimeMillis;
            }
            return true;
        }
        if (motionEvent.getAction() == 2) {
            if (motionEvent.getPointerCount() != 2) {
                return false;
            }
            if (this.lastDistance < 0.1f) {
                this.lastDistance = (float) Math.sqrt(Math.pow(motionEvent.getX(0) - motionEvent.getX(1), 2.0d) + Math.pow(motionEvent.getY(0) - motionEvent.getY(1), 2.0d));
            } else {
                float fSqrt = (float) Math.sqrt(Math.pow(motionEvent.getX(0) - motionEvent.getX(1), 2.0d) + Math.pow(motionEvent.getY(0) - motionEvent.getY(1), 2.0d));
                Log.d("ScaleFinderView", "lastDistance is " + this.lastDistance + ", distance is " + fSqrt);
                int i = ((int) (fSqrt - this.lastDistance)) / 30;
                if (Math.abs(i) > 1 && (onZoomOperatedListener = this.onZoomOperatedListener) != null) {
                    onZoomOperatedListener.setZoom(i);
                }
            }
            return true;
        }
        this.lastDistance = 0.0f;
        return true;
    }

    public void setOnZoomOperatedListener(OnZoomOperatedListener onZoomOperatedListener) {
        this.onZoomOperatedListener = onZoomOperatedListener;
    }
}
