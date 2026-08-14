package com.taobao.android.dinamic_v35.view;

import android.content.Context;
import com.taobao.android.dinamicx.view.DXNativeScrollerIndicator;

/* JADX INFO: loaded from: classes6.dex */
public class DXNanoScrollerIndicator extends DXNativeScrollerIndicator {
    public static final double DEFAULT_INDICATOR_RATIO = 0.5d;
    private boolean flag;
    private double indicatorRatio;

    public void setIndicatorRatio(double d) {
        this.indicatorRatio = d;
    }

    public DXNanoScrollerIndicator(Context context) {
        super(context);
        this.indicatorRatio = 0.5d;
        this.flag = false;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.flag) {
            return;
        }
        refreshScrollIndicator(0.0d);
        setRadii((float) (((double) getMeasuredHeight()) * 0.5d));
        this.flag = true;
    }

    public void refreshScrollIndicator(double d) {
        super.refreshScrollIndicator(d, this.indicatorRatio, getMeasuredWidth(), getMeasuredHeight());
    }
}
