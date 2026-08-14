package com.kwad.sdk.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.C15014e;
import com.kwad.sdk.core.view.C15217d;
import com.kwad.sdk.core.view.InterfaceC15218e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15557al;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class KSFrameLayout extends FrameLayout implements InterfaceC15218e, InterfaceC15648g, InterfaceC15652k {
    private C15217d baK;
    private final C15557al.a baL;
    private C15650i btg;
    private InterfaceC15652k bth;
    private View bti;

    /* JADX INFO: renamed from: cb */
    private final AtomicBoolean f59723cb;
    private float mRatio;
    private C15651j mViewRCHelper;
    private boolean widthBasedRatio;

    public KSFrameLayout(@NonNull Context context) {
        super(context);
        this.f59723cb = new AtomicBoolean(true);
        this.mRatio = 0.0f;
        this.baL = new C15557al.a();
        this.baK = new C15217d();
        this.widthBasedRatio = true;
        init(context, null);
    }

    public KSFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f59723cb = new AtomicBoolean(true);
        this.mRatio = 0.0f;
        this.baL = new C15557al.a();
        this.baK = new C15217d();
        this.widthBasedRatio = true;
        init(context, attributeSet);
    }

    public KSFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f59723cb = new AtomicBoolean(true);
        this.mRatio = 0.0f;
        this.baL = new C15557al.a();
        this.baK = new C15217d();
        this.widthBasedRatio = true;
        init(context, attributeSet);
    }

    public KSFrameLayout(@NonNull Context context, View view) {
        super(context);
        this.f59723cb = new AtomicBoolean(true);
        this.mRatio = 0.0f;
        this.baL = new C15557al.a();
        this.baK = new C15217d();
        this.widthBasedRatio = true;
        this.bti = view;
        init(context, null);
    }

    public void init(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        if (attributeSet != null) {
            int i = C14385R.attr.ksad_ratio;
            int[] iArr = {i};
            Arrays.sort(iArr);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
            this.mRatio = typedArrayObtainStyledAttributes.getFloat(Arrays.binarySearch(iArr, i), 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        C15650i c15650i = new C15650i(getPvView(), this);
        this.btg = c15650i;
        c15650i.m71526cG(true);
        C15651j c15651j = new C15651j();
        this.mViewRCHelper = c15651j;
        c15651j.initAttrs(context, attributeSet);
    }

    private View getPvView() {
        View view = this.bti;
        return view == null ? this : view;
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m71483zP();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m71483zP();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        m71484zQ();
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m71484zQ();
    }

    /* JADX INFO: renamed from: zP */
    private void m71483zP() {
        try {
            if (this.f59723cb.getAndSet(false)) {
                mo59080ae();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: zQ */
    private void m71484zQ() {
        try {
            if (this.f59723cb.getAndSet(true)) {
                return;
            }
            mo59666af();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public void setWidthBasedRatio(boolean z) {
        this.widthBasedRatio = z;
    }

    @CallSuper
    /* JADX INFO: renamed from: ae */
    public void mo59080ae() {
        this.btg.onAttachedToWindow();
    }

    @CallSuper
    /* JADX INFO: renamed from: af */
    public void mo59666af() {
        this.btg.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.btg.m71527d(i, i2, i3, i4);
        super.onSizeChanged(i, i2, i3, i4);
        this.btg.m71525XM();
        this.mViewRCHelper.onSizeChanged(i, i2);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        this.mViewRCHelper.beforeDraw(canvas);
        super.draw(canvas);
        this.mViewRCHelper.afterDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.mViewRCHelper.beforeDispatchDraw(canvas);
        try {
            super.dispatchDraw(canvas);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        this.mViewRCHelper.afterDispatchDraw(canvas);
    }

    public void setVisiblePercent(float f) {
        this.btg.setVisiblePercent(f);
    }

    public void setViewVisibleListener(InterfaceC15652k interfaceC15652k) {
        this.bth = interfaceC15652k;
    }

    public float getVisiblePercent() {
        return this.btg.getVisiblePercent();
    }

    @CallSuper
    /* JADX INFO: renamed from: H */
    public void mo65425H(View view) {
        InterfaceC15652k interfaceC15652k = this.bth;
        if (interfaceC15652k != null) {
            interfaceC15652k.mo65425H(view);
        }
    }

    public void setRadius(float f) {
        this.mViewRCHelper.setRadius(f);
        postInvalidate();
    }

    public void setAllCorner(boolean z) {
        this.mViewRCHelper.getCornerConf().setAllCorner(z);
    }

    public final void setRadius(float f, float f2, float f3, float f4) {
        this.mViewRCHelper.setRadius(getRadius(f, f2, f3, f4));
        postInvalidate();
    }

    private static float[] getRadius(float f, float f2, float f3, float f4) {
        return new float[]{f, f, f2, f2, f3, f3, f4, f4};
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.mRatio != 0.0f) {
            if (this.widthBasedRatio) {
                i2 = View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i) * this.mRatio), 1073741824);
            } else {
                i = View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i2) / this.mRatio), 1073741824);
            }
        }
        super.onMeasure(i, i2);
    }

    public void setRatio(float f) {
        this.mRatio = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.baL.m70965H(getWidth(), getHeight());
            this.baL.m70970j(motionEvent.getX(), motionEvent.getY());
        } else if (action == 1) {
            this.baL.m70971k(motionEvent.getX(), motionEvent.getY());
        }
        C15014e.m68448j(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15648g
    @MainThread
    public C15557al.a getTouchCoords() {
        return this.baL;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.baK.m69459j(this, z);
    }

    @Override // com.kwad.sdk.core.view.InterfaceC15218e
    @NonNull
    public C15217d getWindowFocusChangeHelper() {
        return this.baK;
    }
}
