package com.ubix.ssp.p1504ad.p1509e.p1555w.p1561j;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractViewOnClickListenerC23359e;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.j.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23396a extends SurfaceView {

    /* JADX INFO: renamed from: a */
    public int f73264a;

    /* JADX INFO: renamed from: b */
    public int f73265b;

    public C23396a(Context context) {
        super(context);
        this.f73264a = 0;
        this.f73265b = 0;
        getHolder().setFormat(-3);
    }

    public C23396a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f73264a = 0;
        this.f73265b = 0;
        getHolder().setFormat(-3);
    }

    /* JADX INFO: renamed from: a */
    public void m80515a(int i, int i2) {
        try {
            if (this.f73264a == i && this.f73265b == i2) {
                return;
            }
            this.f73264a = i;
            this.f73265b = i2;
            getHolder().setFixedSize(i, i2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f73264a;
        int i4 = this.f73265b;
        int measuredHeight = ((View) getParent().getParent()).getMeasuredHeight();
        C23329t.m80222e("parentWidth width=" + ((View) getParent().getParent()).getMeasuredWidth() + ";height=" + measuredHeight);
        int defaultSize = View.getDefaultSize(i3, i);
        int defaultSize2 = View.getDefaultSize(i4, i2);
        C23329t.m80222e("width=" + defaultSize + ";height=" + defaultSize2);
        if (i3 * i4 == 0) {
            return;
        }
        int i5 = AbstractViewOnClickListenerC23359e.f73143b;
        if (i5 == 1) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2) - 3);
            return;
        }
        if (i5 == 4) {
            float f = defaultSize / defaultSize2;
            float f2 = i3 / i4;
            C23329t.m80222e("videoDelta =" + f2 + "；" + f);
            if (f2 < f) {
                defaultSize = ((i3 * defaultSize2) / i4) + 1;
            } else {
                defaultSize2 = (i4 * defaultSize) / i3;
            }
        }
        C23329t.m80222e("targetWidth=" + defaultSize + ";targetHeight=" + defaultSize2);
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override // android.view.View
    public void setRotation(float f) {
        if (f != getRotation()) {
            super.setRotation(f);
            requestLayout();
        }
    }

    public void setSurfaceViewCallback(SurfaceHolder.Callback callback) {
        getHolder().addCallback(callback);
    }
}
