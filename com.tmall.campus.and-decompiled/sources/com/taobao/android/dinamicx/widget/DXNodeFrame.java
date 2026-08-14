package com.taobao.android.dinamicx.widget;

/* JADX INFO: loaded from: classes6.dex */
public class DXNodeFrame {
    int bottom;
    int left;
    int measuredHeight;
    int measuredWidth;
    int right;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    int f79122top;
    int oldWidthMeasureSpec = Integer.MIN_VALUE;
    int oldHeightMeasureSpec = Integer.MIN_VALUE;

    public DXNodeFrame deepClone() {
        DXNodeFrame dXNodeFrame = new DXNodeFrame();
        dXNodeFrame.bottom = this.bottom;
        dXNodeFrame.left = this.left;
        dXNodeFrame.f79122top = this.f79122top;
        dXNodeFrame.right = this.right;
        dXNodeFrame.measuredHeight = this.measuredHeight;
        dXNodeFrame.measuredWidth = this.measuredWidth;
        dXNodeFrame.oldHeightMeasureSpec = this.oldHeightMeasureSpec;
        dXNodeFrame.oldWidthMeasureSpec = this.oldWidthMeasureSpec;
        return dXNodeFrame;
    }
}
