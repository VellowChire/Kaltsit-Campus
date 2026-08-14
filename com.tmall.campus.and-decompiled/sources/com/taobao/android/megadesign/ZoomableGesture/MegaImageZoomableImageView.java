package com.taobao.android.megadesign.ZoomableGesture;

import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.ImageView;
import com.taobao.android.megadesign.ZoomableGesture.MegaImageZoomableGestureHandler;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class MegaImageZoomableImageView extends ImageView {
    private static final WeakHashMap<Context, WeakReference<MegaImageZoomableImageView>> instanceMap = new WeakHashMap<>();
    float compensateX;
    float compensateY;
    private float mScaleFactor;
    private Matrix matrix;
    MegaImageZoomableGestureHandler megaImageZoomableGestureHandler;
    private MotionEvent onDownMotionEvent;
    private OnZoomEndListener onZoomEndListener;
    private Matrix savedMatrix;
    private ScaleGestureDetector scaleGestureDetector;

    public interface OnZoomEndListener {
        void onZoomEnd(Matrix matrix);
    }

    public MegaImageZoomableImageView(Context context) {
        super(context);
        this.matrix = new Matrix();
        this.savedMatrix = new Matrix();
        this.mScaleFactor = 1.0f;
        this.compensateX = 0.0f;
        this.compensateY = 0.0f;
        init(context);
    }

    public MegaImageZoomableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.matrix = new Matrix();
        this.savedMatrix = new Matrix();
        this.mScaleFactor = 1.0f;
        this.compensateX = 0.0f;
        this.compensateY = 0.0f;
        init(context);
    }

    public MegaImageZoomableImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.matrix = new Matrix();
        this.savedMatrix = new Matrix();
        this.mScaleFactor = 1.0f;
        this.compensateX = 0.0f;
        this.compensateY = 0.0f;
        init(context);
    }

    public static synchronized MegaImageZoomableImageView getInstance(Context context) {
        if (context == null) {
            return null;
        }
        try {
            WeakHashMap<Context, WeakReference<MegaImageZoomableImageView>> weakHashMap = instanceMap;
            WeakReference<MegaImageZoomableImageView> weakReference = weakHashMap.get(context);
            MegaImageZoomableImageView megaImageZoomableImageView = weakReference != null ? weakReference.get() : null;
            if (megaImageZoomableImageView == null) {
                megaImageZoomableImageView = new MegaImageZoomableImageView(context);
                weakHashMap.put(context, new WeakReference<>(megaImageZoomableImageView));
            }
            return megaImageZoomableImageView;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void init(Context context) {
        setScaleType(ImageView.ScaleType.MATRIX);
        this.scaleGestureDetector = new ScaleGestureDetector(context, new ScaleListener());
        this.megaImageZoomableGestureHandler = new MegaImageZoomableGestureHandler();
        setSingleDragMoveListener();
        setDoubleDragMoveListener();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.scaleGestureDetector.onTouchEvent(motionEvent);
        this.megaImageZoomableGestureHandler.onTouch(this, motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 1 && action != 3) {
            if (action == 5 && motionEvent.getPointerCount() == 2) {
                this.savedMatrix.set(this.matrix);
            }
        } else {
            OnZoomEndListener onZoomEndListener = this.onZoomEndListener;
            if (onZoomEndListener != null) {
                onZoomEndListener.onZoomEnd(this.matrix);
            }
        }
        return true;
    }

    private float spacing(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    public void setImageMatrixAndPosition(int[] iArr, Matrix matrix) {
        this.matrix.set(matrix);
        setImageMatrix(this.matrix);
        this.savedMatrix.set(this.matrix);
        this.megaImageZoomableGestureHandler.setOnDownMotionEvent(this.onDownMotionEvent);
        this.compensateX = iArr[0];
        this.compensateY = iArr[1];
    }

    public void freshData() {
        this.matrix = new Matrix();
        this.savedMatrix = new Matrix();
        this.compensateX = 0.0f;
        this.compensateY = 0.0f;
        this.mScaleFactor = 1.0f;
        this.megaImageZoomableGestureHandler.refreshData();
        this.onDownMotionEvent = null;
    }

    public void setOnZoomEndListener(OnZoomEndListener onZoomEndListener) {
        this.onZoomEndListener = onZoomEndListener;
    }

    public class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        private ScaleListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            MegaImageZoomableImageView.this.mScaleFactor *= scaleFactor;
            float focusX = scaleGestureDetector.getFocusX() + MegaImageZoomableImageView.this.compensateX;
            float focusY = scaleGestureDetector.getFocusY() + MegaImageZoomableImageView.this.compensateY;
            if (r2.mScaleFactor >= 0.9d && MegaImageZoomableImageView.this.mScaleFactor <= 3.0d) {
                MegaImageZoomableImageView.this.matrix.postScale(scaleFactor, scaleFactor, focusX, focusY);
                MegaImageZoomableImageView megaImageZoomableImageView = MegaImageZoomableImageView.this;
                megaImageZoomableImageView.setImageMatrix(megaImageZoomableImageView.matrix);
            }
            return true;
        }
    }

    public void setDoubleDragMoveListener() {
        this.megaImageZoomableGestureHandler.setDoubleDragMoveListener(new MegaImageZoomableGestureHandler.DoubleDragMoveListener() { // from class: com.taobao.android.megadesign.ZoomableGesture.MegaImageZoomableImageView.1
            @Override // com.taobao.android.megadesign.ZoomableGesture.MegaImageZoomableGestureHandler.DoubleDragMoveListener
            public void doubleDragMoveEvent(float f, float f2) {
                MegaImageZoomableImageView.this.matrix.postTranslate(f, f2);
                MegaImageZoomableImageView megaImageZoomableImageView = MegaImageZoomableImageView.this;
                megaImageZoomableImageView.setImageMatrix(megaImageZoomableImageView.matrix);
            }
        });
    }

    public void setSingleDragMoveListener() {
        this.megaImageZoomableGestureHandler.setSingleDragMoveListener(new MegaImageZoomableGestureHandler.SingleDragMoveListener() { // from class: com.taobao.android.megadesign.ZoomableGesture.MegaImageZoomableImageView.2
            @Override // com.taobao.android.megadesign.ZoomableGesture.MegaImageZoomableGestureHandler.SingleDragMoveListener
            public void singleDragMoveEvent(float f, float f2) {
                MegaImageZoomableImageView.this.matrix.postTranslate(f, f2);
                MegaImageZoomableImageView megaImageZoomableImageView = MegaImageZoomableImageView.this;
                megaImageZoomableImageView.setImageMatrix(megaImageZoomableImageView.matrix);
            }
        });
    }

    public float getmScaleFactor() {
        return this.mScaleFactor;
    }

    public void setmScaleFactor(float f) {
        this.mScaleFactor = f;
    }

    public float getCompensateX() {
        return this.compensateX;
    }

    public void setCompensateX(float f) {
        this.compensateX = f;
    }

    public float getCompensateY() {
        return this.compensateY;
    }

    public void setCompensateY(float f) {
        this.compensateY = f;
    }

    public void setOnDownMotionEvent(MotionEvent motionEvent) {
        this.onDownMotionEvent = motionEvent;
    }
}
