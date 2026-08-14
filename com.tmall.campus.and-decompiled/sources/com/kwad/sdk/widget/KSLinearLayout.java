package com.kwad.sdk.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15557al;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class KSLinearLayout extends LinearLayout implements InterfaceC15652k {
    private final C15557al.a baL;
    private C15650i btg;
    private InterfaceC15652k bth;

    /* JADX INFO: renamed from: cb */
    private final AtomicBoolean f59724cb;
    private float mRatio;
    private C15651j mViewRCHelper;

    public KSLinearLayout(@NonNull Context context) {
        super(context);
        this.f59724cb = new AtomicBoolean(true);
        this.mRatio = 0.0f;
        this.baL = new C15557al.a();
        init(context, null);
    }

    public KSLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f59724cb = new AtomicBoolean(true);
        this.mRatio = 0.0f;
        this.baL = new C15557al.a();
        init(context, attributeSet);
    }

    public KSLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f59724cb = new AtomicBoolean(true);
        this.mRatio = 0.0f;
        this.baL = new C15557al.a();
        init(context, attributeSet);
    }

    private void init(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        if (attributeSet != null) {
            int i = C14385R.attr.ksad_ratio;
            int[] iArr = {i};
            Arrays.sort(iArr);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
            this.mRatio = typedArrayObtainStyledAttributes.getFloat(Arrays.binarySearch(iArr, i), 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        C15650i c15650i = new C15650i(this, this);
        this.btg = c15650i;
        c15650i.m71526cG(true);
        C15651j c15651j = new C15651j();
        this.mViewRCHelper = c15651j;
        c15651j.initAttrs(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m71487zP();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m71487zP();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        m71488zQ();
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m71488zQ();
    }

    /* JADX INFO: renamed from: zP */
    private void m71487zP() {
        if (this.f59724cb.getAndSet(false)) {
            m71485ae();
        }
    }

    /* JADX INFO: renamed from: zQ */
    private void m71488zQ() {
        if (this.f59724cb.getAndSet(true)) {
            return;
        }
        m71486af();
    }

    @CallSuper
    /* JADX INFO: renamed from: ae */
    private void m71485ae() {
        this.btg.onAttachedToWindow();
    }

    @CallSuper
    /* JADX INFO: renamed from: af */
    private void m71486af() {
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

    @Override // com.kwad.sdk.widget.InterfaceC15652k
    @CallSuper
    /* JADX INFO: renamed from: H */
    public final void mo65425H(View view) {
        InterfaceC15652k interfaceC15652k = this.bth;
        if (interfaceC15652k != null) {
            interfaceC15652k.mo65425H(view);
        }
    }

    public void setRadius(float f) {
        this.mViewRCHelper.setRadius(f);
        postInvalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.mRatio != 0.0f) {
            i2 = View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i) * this.mRatio), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public void setRatio(float f) {
        this.mRatio = f;
    }

    public final void setRadius(float f, float f2, float f3, float f4) {
        this.mViewRCHelper.setRadius(getRadius(f, f2, 0.0f, 0.0f));
        postInvalidate();
    }

    private static float[] getRadius(float f, float f2, float f3, float f4) {
        return new float[]{f, f, f2, f2, f3, f3, f4, f4};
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
        return super.dispatchTouchEvent(motionEvent);
    }

    @MainThread
    public C15557al.a getTouchCoords() {
        return this.baL;
    }
}
