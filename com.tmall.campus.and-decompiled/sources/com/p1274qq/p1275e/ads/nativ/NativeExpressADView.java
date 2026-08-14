package com.p1274qq.p1275e.ads.nativ;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener;
import com.p1274qq.p1275e.comm.p1276pi.AdData;
import com.p1274qq.p1275e.comm.p1276pi.LADI;
import com.p1274qq.p1275e.comm.p1276pi.NFBI;

/* JADX INFO: loaded from: classes6.dex */
public abstract class NativeExpressADView extends FrameLayout implements DownloadConfirmListener, LADI, NFBI {

    /* JADX INFO: renamed from: a */
    private int f64707a;

    /* JADX INFO: renamed from: b */
    private double f64708b;

    /* JADX INFO: renamed from: c */
    private double f64709c;

    public interface ViewBindStatusListener {
        void onAttachedToWindow();

        void onDetachedFromWindow();

        void onFinishTemporaryDetach();

        void onStartTemporaryDetach();
    }

    public NativeExpressADView(Context context) {
        super(context);
        this.f64707a = -1;
        this.f64708b = -1.0d;
        this.f64709c = -1.0d;
    }

    public abstract void destroy();

    public abstract AdData getBoundData();

    public abstract void negativeFeedback();

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iMin;
        int iMin2;
        if (this.f64707a <= 0 || this.f64708b <= 0.0d || this.f64709c <= 0.0d) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824 && mode2 == 1073741824) {
            if (size2 < this.f64707a || size < this.f64708b * ((double) size2)) {
                double d = this.f64709c;
                double d2 = ((double) size2) * d;
                double d3 = size;
                if (d2 < d3) {
                    iMin2 = (int) (d2 + 0.5d);
                    i = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                } else {
                    iMin = (int) ((d3 / d) + 0.5d);
                    i2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                }
            }
        } else if (mode2 == 1073741824) {
            iMin2 = Math.min((int) ((((double) size2) * this.f64709c) + 0.5d), size);
            i = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
        } else {
            iMin = Math.min((int) ((((double) size) / this.f64709c) + 0.5d), size2);
            i2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        }
        View.MeasureSpec.getSize(i);
        View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
        if (mode != Integer.MIN_VALUE || size == getMeasuredWidth()) {
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) ((((double) getMeasuredWidth()) / this.f64709c) + 0.5d), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Integer.MIN_VALUE);
        View.MeasureSpec.getSize(iMakeMeasureSpec2);
        View.MeasureSpec.getSize(iMakeMeasureSpec);
        super.onMeasure(iMakeMeasureSpec2, iMakeMeasureSpec);
    }

    public abstract void preloadVideo();

    public abstract void render();

    @Deprecated
    public abstract void setAdSize(ADSize aDSize);

    public abstract void setMediaListener(NativeExpressMediaListener nativeExpressMediaListener);

    public void setSizeRules(int i, double d, double d2) {
        this.f64707a = i;
        this.f64708b = d;
        this.f64709c = d2;
    }

    public abstract void setViewBindStatusListener(ViewBindStatusListener viewBindStatusListener);
}
