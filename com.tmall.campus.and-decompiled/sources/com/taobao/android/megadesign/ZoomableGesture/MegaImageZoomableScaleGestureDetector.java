package com.taobao.android.megadesign.ZoomableGesture;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.taobao.android.megadesign.ZoomableGesture.MegaImageZoomableImageView;
import com.taobao.android.megadesign.p1456dx.view.Utils;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class MegaImageZoomableScaleGestureDetector {
    private static final WeakHashMap<Context, WeakReference<View>> overlayViewInstanceMap = new WeakHashMap<>();
    private Context mContext;
    private ImageView mImageView;
    private MotionEvent onDownMotionEvent;
    private ViewGroup parentLayout;
    ScaleGestureDetector scaleGestureDetector;
    private MegaImageZoomableImageView megaImageZoomableImageView = null;
    private View overlayView = null;
    private boolean parentHasView = false;
    private MegaImageZoomableScaleGestureListener megaImageZoomableScaleGestureListener = new MegaImageZoomableScaleGestureListener();

    public MegaImageZoomableScaleGestureDetector(Context context, ImageView imageView) {
        this.scaleGestureDetector = new ScaleGestureDetector(context, this.megaImageZoomableScaleGestureListener);
        this.mContext = context;
        init(imageView, (FrameLayout) ((Activity) context).getWindow().getDecorView());
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.scaleGestureDetector.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 0) {
            this.onDownMotionEvent = MotionEvent.obtain(motionEvent);
        }
        if (this.megaImageZoomableScaleGestureListener.getStatus() == 1) {
            megaImagezoomableImageViewInit();
            this.megaImageZoomableScaleGestureListener.setStatus(2);
        }
        MegaImageZoomableImageView megaImageZoomableImageView = this.megaImageZoomableImageView;
        if (megaImageZoomableImageView != null && megaImageZoomableImageView.getVisibility() == 0) {
            this.megaImageZoomableImageView.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void init(ImageView imageView, ViewGroup viewGroup) {
        this.mImageView = imageView;
        this.parentLayout = viewGroup;
    }

    public void megaImagezoomableImageViewInit() {
        if (this.mImageView == null || this.parentLayout == null) {
            return;
        }
        megaImagezoomableImageViewSettings();
        if (!this.parentHasView && this.overlayView.getParent() == null && this.megaImageZoomableImageView.getParent() == null) {
            this.parentLayout.addView(this.overlayView);
            this.parentLayout.addView(this.megaImageZoomableImageView);
            this.parentHasView = true;
        }
    }

    public void megaImagezoomableImageViewSettings() {
        if (this.mImageView.getContext() == null) {
            this.megaImageZoomableImageView = MegaImageZoomableImageView.getInstance(this.mContext);
            this.overlayView = getOverViewInstance(this.mContext);
        } else {
            this.megaImageZoomableImageView = MegaImageZoomableImageView.getInstance(this.mImageView.getContext());
            this.overlayView = getOverViewInstance(this.mImageView.getContext());
        }
        MegaImageZoomableImageView megaImageZoomableImageView = this.megaImageZoomableImageView;
        if (megaImageZoomableImageView == null || this.overlayView == null) {
            return;
        }
        megaImageZoomableImageView.setOnDownMotionEvent(this.onDownMotionEvent);
        this.megaImageZoomableImageView.setImageDrawable(this.mImageView.getDrawable());
        this.megaImageZoomableImageView.setVisibility(0);
        this.overlayView.setVisibility(0);
        setZoomEndListener();
        int[] iArr = new int[2];
        this.mImageView.getLocationInWindow(iArr);
        this.megaImageZoomableImageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        Matrix initialMatrix = setInitialMatrix(iArr);
        this.mImageView.setVisibility(4);
        this.megaImageZoomableImageView.setImageMatrixAndPosition(iArr, initialMatrix);
        Utils.INSTANCE.utExposure("zoomableImageView", null);
    }

    public Matrix setInitialMatrix(int[] iArr) {
        float fAbs;
        int i;
        int width = this.mImageView.getWidth();
        int height = this.mImageView.getHeight();
        int intrinsicWidth = this.mImageView.getDrawable().getIntrinsicWidth();
        int intrinsicHeight = this.mImageView.getDrawable().getIntrinsicHeight();
        ImageView.ScaleType scaleType = this.mImageView.getScaleType();
        Matrix matrix = new Matrix();
        float fAbs2 = iArr[0];
        float f = iArr[1];
        switch (C200572.$SwitchMap$android$widget$ImageView$ScaleType[scaleType.ordinal()]) {
            case 1:
                float f2 = width;
                float f3 = intrinsicWidth;
                float f4 = height;
                float f5 = intrinsicHeight;
                float fMax = Math.max(f2 / f3, f4 / f5);
                matrix.postScale(fMax, fMax);
                fAbs2 = (Math.abs(f2 - (f3 * fMax)) / 2.0f) + iArr[0];
                fAbs = Math.abs(f4 - (fMax * f5)) / 2.0f;
                i = iArr[1];
                f = fAbs + i;
                break;
            case 2:
                float fMin = Math.min(Math.min(width / intrinsicWidth, height / intrinsicHeight), 1.0f);
                matrix.postScale(fMin, fMin);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                if (scaleType == ImageView.ScaleType.FIT_XY) {
                    matrix.postScale(width / intrinsicWidth, height / intrinsicHeight);
                } else {
                    float f6 = width;
                    float f7 = intrinsicWidth;
                    float f8 = height;
                    float f9 = intrinsicHeight;
                    float fMin2 = Math.min(f6 / f7, f8 / f9);
                    matrix.postScale(fMin2, fMin2);
                    fAbs2 = (Math.abs(f6 - (f7 * fMin2)) / 2.0f) + iArr[0];
                    fAbs = Math.abs(f8 - (fMin2 * f9)) / 2.0f;
                    i = iArr[1];
                    f = fAbs + i;
                }
                break;
        }
        matrix.postTranslate(fAbs2, f);
        return matrix;
    }

    /* JADX INFO: renamed from: com.taobao.android.megadesign.ZoomableGesture.MegaImageZoomableScaleGestureDetector$2 */
    public static /* synthetic */ class C200572 {
        static final /* synthetic */ int[] $SwitchMap$android$widget$ImageView$ScaleType;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            $SwitchMap$android$widget$ImageView$ScaleType = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public void setZoomEndListener() {
        this.megaImageZoomableImageView.setOnZoomEndListener(new MegaImageZoomableImageView.OnZoomEndListener() { // from class: com.taobao.android.megadesign.ZoomableGesture.MegaImageZoomableScaleGestureDetector.1
            @Override // com.taobao.android.megadesign.ZoomableGesture.MegaImageZoomableImageView.OnZoomEndListener
            public void onZoomEnd(Matrix matrix) {
                MegaImageZoomableScaleGestureDetector.this.megaImageZoomableImageView.setVisibility(8);
                MegaImageZoomableScaleGestureDetector.this.overlayView.setVisibility(8);
                MegaImageZoomableScaleGestureDetector.this.mImageView.setVisibility(0);
                MegaImageZoomableScaleGestureDetector.this.megaImageZoomableImageView.freshData();
                MegaImageZoomableScaleGestureDetector.this.megaImageZoomableScaleGestureListener.setStatus(0);
                MegaImageZoomableScaleGestureDetector.this.parentLayout.removeView(MegaImageZoomableScaleGestureDetector.this.overlayView);
                MegaImageZoomableScaleGestureDetector.this.parentLayout.removeView(MegaImageZoomableScaleGestureDetector.this.megaImageZoomableImageView);
                MegaImageZoomableScaleGestureDetector.this.parentHasView = false;
                MegaImageZoomableScaleGestureDetector.this.onDownMotionEvent = null;
            }
        });
    }

    public static synchronized View getOverViewInstance(Context context) {
        if (context == null) {
            return null;
        }
        try {
            WeakHashMap<Context, WeakReference<View>> weakHashMap = overlayViewInstanceMap;
            WeakReference<View> weakReference = weakHashMap.get(context);
            View view = weakReference != null ? weakReference.get() : null;
            if (view == null) {
                view = new View(context);
                view.setBackgroundColor(-1727131367);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(250L);
                objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                objectAnimatorOfFloat.start();
                weakHashMap.put(context, new WeakReference<>(view));
            }
            return view;
        } catch (Throwable th) {
            throw th;
        }
    }

    public ViewGroup getParentLayout() {
        return this.parentLayout;
    }

    public void setParentLayout(ViewGroup viewGroup) {
        this.parentLayout = viewGroup;
    }

    public ImageView getmImageView() {
        return this.mImageView;
    }

    public void setmImageView(ImageView imageView) {
        this.mImageView = imageView;
    }
}
