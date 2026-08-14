package com.taobao.uikit.extend.feature.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes7.dex */
public class TZoomImageView extends TUrlImageView {
    public float mBottom;
    public Matrix mCurMatrix;
    public boolean mFirst;
    public boolean mIgnoreUpEvent;
    public float mLeft;
    public Matrix mMatrix;
    public int mMaxHeight;
    public int mMaxWidth;
    public PointF mMidPoint;
    public Matrix mOriginalMatrix;
    public float[] mOriginalValues;
    public boolean mOverMaxScale;
    public Matrix mPreMatrix;
    public Rect mRect;
    public float mRight;
    public boolean mScaleLarge;
    public boolean mScaleSmall;
    public TZoomScroller mScroller;
    public float mStartDist;
    public PointF mStartPoint;
    public float mTop;
    public int mType;

    public TZoomImageView(Context context) {
        super(context);
        this.mType = 0;
        this.mStartPoint = new PointF();
        this.mMidPoint = new PointF();
        this.mOriginalMatrix = new Matrix();
        this.mMatrix = new Matrix();
        this.mCurMatrix = new Matrix();
        this.mPreMatrix = new Matrix();
        this.mFirst = true;
        this.mScaleSmall = false;
        this.mScaleLarge = false;
        this.mOverMaxScale = false;
        this.mIgnoreUpEvent = false;
        this.mOriginalValues = new float[9];
        init();
    }

    public TZoomImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mType = 0;
        this.mStartPoint = new PointF();
        this.mMidPoint = new PointF();
        this.mOriginalMatrix = new Matrix();
        this.mMatrix = new Matrix();
        this.mCurMatrix = new Matrix();
        this.mPreMatrix = new Matrix();
        this.mFirst = true;
        this.mScaleSmall = false;
        this.mScaleLarge = false;
        this.mOverMaxScale = false;
        this.mIgnoreUpEvent = false;
        this.mOriginalValues = new float[9];
        init();
    }

    public TZoomImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mType = 0;
        this.mStartPoint = new PointF();
        this.mMidPoint = new PointF();
        this.mOriginalMatrix = new Matrix();
        this.mMatrix = new Matrix();
        this.mCurMatrix = new Matrix();
        this.mPreMatrix = new Matrix();
        this.mFirst = true;
        this.mScaleSmall = false;
        this.mScaleLarge = false;
        this.mOverMaxScale = false;
        this.mIgnoreUpEvent = false;
        this.mOriginalValues = new float[9];
        init();
    }

    private void init() {
        setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.mScroller = new TZoomScroller(new AccelerateDecelerateInterpolator());
    }

    @Override // com.taobao.uikit.feature.view.TImageView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mMaxWidth = i3 - i;
        this.mMaxHeight = i4 - i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e2  */
    @Override // com.taobao.uikit.feature.view.TImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getDrawable() == null) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.mStartPoint.set(motionEvent.getX(), motionEvent.getY());
            if (this.mFirst) {
                this.mOriginalMatrix.set(getImageMatrix());
                this.mMatrix.preConcat(getImageMatrix());
                this.mFirst = false;
                this.mOriginalMatrix.getValues(this.mOriginalValues);
            }
            this.mCurMatrix.set(this.mMatrix);
            this.mType = 0;
            this.mRect = getDrawable().getBounds();
            float[] fArr = new float[9];
            this.mCurMatrix.getValues(fArr);
            float f = fArr[2];
            this.mLeft = f;
            this.mTop = fArr[5];
            this.mRight = f + (this.mRect.width() * fArr[0]);
            this.mBottom = this.mTop + (this.mRect.height() * fArr[4]);
            if (this.mScaleLarge) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else {
            if (action != 1) {
                if (action == 2) {
                    int i = this.mType;
                    if (i == 0) {
                        float x = motionEvent.getX() - this.mStartPoint.x;
                        float y = motionEvent.getY() - this.mStartPoint.y;
                        if (Math.abs(x) > 10.0f || Math.abs(y) > 10.0f) {
                            this.mType = 1;
                        }
                    } else if (i == 1 && this.mScaleLarge) {
                        float x2 = motionEvent.getX() - this.mStartPoint.x;
                        float y2 = motionEvent.getY() - this.mStartPoint.y;
                        if (x2 > 0.0f) {
                            if (this.mLeft >= 0.0f) {
                                getParent().requestDisallowInterceptTouchEvent(false);
                                x2 = 0.0f;
                                if (y2 <= 0.0f) {
                                    float f2 = this.mTop;
                                    if (f2 > 0.0f) {
                                        y2 = 0.0f;
                                    } else if (f2 + y2 > 0.0f) {
                                        y2 = -f2;
                                    }
                                    this.mMatrix.set(this.mCurMatrix);
                                    this.mMatrix.postTranslate(x2, y2);
                                    setScaleType(ImageView.ScaleType.MATRIX);
                                    setImageMatrix(this.mMatrix);
                                } else {
                                    float f3 = this.mBottom;
                                    int i2 = this.mMaxHeight;
                                    if (f3 >= i2) {
                                        if (f3 + y2 < i2) {
                                            y2 = i2 - f3;
                                        }
                                    }
                                    this.mMatrix.set(this.mCurMatrix);
                                    this.mMatrix.postTranslate(x2, y2);
                                    setScaleType(ImageView.ScaleType.MATRIX);
                                    setImageMatrix(this.mMatrix);
                                }
                            } else {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                float f4 = this.mLeft;
                                if (f4 + x2 > 0.0f) {
                                    x2 = -f4;
                                }
                                if (y2 <= 0.0f) {
                                }
                            }
                        } else if (this.mRight <= this.mMaxWidth) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                            x2 = 0.0f;
                            if (y2 <= 0.0f) {
                            }
                        } else {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            float f5 = this.mRight;
                            float f6 = f5 + x2;
                            int i3 = this.mMaxWidth;
                            if (f6 < i3) {
                                x2 = i3 - f5;
                            }
                            if (y2 <= 0.0f) {
                            }
                        }
                    } else if (i == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        float fDistance = distance(motionEvent);
                        if (fDistance > 10.0f) {
                            this.mMatrix.set(this.mCurMatrix);
                            float f7 = fDistance / this.mStartDist;
                            Matrix matrix = this.mMatrix;
                            PointF pointF = this.mMidPoint;
                            matrix.postScale(f7, f7, pointF.x, pointF.y);
                            float[] fArr2 = new float[9];
                            this.mMatrix.getValues(fArr2);
                            float f8 = fArr2[0];
                            float[] fArr3 = this.mOriginalValues;
                            float f9 = fArr3[0];
                            if (f8 / f9 < 1.0d || fArr2[4] / fArr3[4] < 1.0d) {
                                this.mScaleSmall = true;
                                this.mScaleLarge = false;
                            } else {
                                this.mScaleSmall = false;
                                this.mScaleLarge = true;
                            }
                            if (f8 / f9 > 5.0f || fArr2[4] / fArr3[4] > 5.0f) {
                                this.mOverMaxScale = true;
                                this.mPreMatrix.set(this.mCurMatrix);
                            } else {
                                this.mOverMaxScale = false;
                            }
                        }
                        setScaleType(ImageView.ScaleType.MATRIX);
                        setImageMatrix(this.mMatrix);
                    }
                } else if (action == 5) {
                    float fDistance2 = distance(motionEvent);
                    this.mStartDist = fDistance2;
                    if (fDistance2 > 10.0f) {
                        this.mCurMatrix.set(this.mMatrix);
                        this.mType = 2;
                        this.mMidPoint = midPoint(motionEvent);
                    }
                } else if (action == 6) {
                }
            } else if (this.mIgnoreUpEvent) {
                this.mIgnoreUpEvent = false;
                return true;
            }
            int i4 = this.mType;
            if (i4 == 1) {
                this.mType = 0;
                return true;
            }
            if (i4 == 2) {
                this.mType = 0;
                this.mIgnoreUpEvent = true;
                getParent().requestDisallowInterceptTouchEvent(false);
                if (this.mScaleSmall) {
                    this.mScaleSmall = false;
                    this.mScaleLarge = false;
                    startScroll(this.mMatrix, this.mOriginalMatrix);
                }
                if (this.mOverMaxScale) {
                    this.mOverMaxScale = false;
                    startScroll(this.mMatrix, this.mPreMatrix);
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final float distance(MotionEvent motionEvent) {
        float x = motionEvent.getX(1) - motionEvent.getX(0);
        float y = motionEvent.getY(1) - motionEvent.getY(0);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    public final PointF midPoint(MotionEvent motionEvent) {
        return new PointF((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f, (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f);
    }

    @Override // com.taobao.uikit.feature.view.TImageView, android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.mScroller.computeScrollOffset()) {
            float[] fArr = {this.mScroller.getCurrZ(), 0.0f, this.mScroller.getCurrX(), 0.0f, this.mScroller.getCurrZ(), this.mScroller.getCurrY(), 0.0f, 0.0f, 0.0f};
            this.mMatrix.getValues(fArr);
            this.mMatrix.setValues(fArr);
            setImageMatrix(this.mMatrix);
            invalidate();
        }
    }

    public final void startScroll(Matrix matrix, Matrix matrix2) {
        if (matrix == null || matrix2 == null) {
            return;
        }
        float[] fArr = new float[9];
        float[] fArr2 = new float[9];
        matrix.getValues(fArr);
        matrix2.getValues(fArr2);
        float f = fArr[2];
        float f2 = fArr2[2];
        float f3 = fArr[5];
        float f4 = fArr2[5];
        float f5 = fArr[0];
        this.mScroller.startScroll(f, f3, f5, f2 - f, f4 - f3, fArr2[0] - f5, 300);
        invalidate();
    }
}
