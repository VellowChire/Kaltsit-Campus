package com.tmall.campus.scancode.widget;

import android.graphics.Rect;
import android.hardware.Camera;

/* JADX INFO: loaded from: classes7.dex */
public class ScanRectCalculator {
    public Rect mFinalRect;

    public Rect getScanRect(Camera camera, int i, int i2, int i3, int i4, int i5, int i6) {
        Rect rect;
        if (camera == null) {
            return null;
        }
        Rect rect2 = new Rect(i3, i4, i3 + i5, i4 + i6);
        try {
            Camera.Size previewSize = camera.getParameters().getPreviewSize();
            if (previewSize == null) {
                return null;
            }
            double d = ((double) previewSize.height) / ((double) i);
            double d2 = ((double) previewSize.width) / ((double) i2);
            int i7 = (int) (((double) i5) * 0.05d);
            int i8 = (int) (((double) i6) * 0.05d);
            Rect rect3 = new Rect((int) (((double) (rect2.top - i8)) * d2), (int) (((double) (rect2.left - i7)) * d), (int) (((double) (rect2.bottom + i8)) * d2), (int) (((double) (rect2.right + i7)) * d));
            Rect rect4 = new Rect(Math.max(rect3.left, 0), Math.max(rect3.top, 0), Math.min(rect3.width(), previewSize.width), Math.min(rect3.height(), previewSize.height));
            this.mFinalRect = new Rect(Math.max(rect3.left, 0), Math.max(rect3.top, 0), Math.min(rect3.width(), i), Math.min(rect3.height(), i2));
            Rect rect5 = new Rect((rect4.left / 4) * 4, (rect4.top / 4) * 4, (rect4.right / 4) * 4, (rect4.bottom / 4) * 4);
            int iMax = Math.max(rect5.right, rect5.bottom);
            int iAbs = (Math.abs(rect5.right - rect5.bottom) / 8) * 4;
            if (rect5.right > rect5.bottom) {
                rect = new Rect(rect5.left, rect5.top - iAbs, iMax, iMax);
            } else {
                rect = new Rect(rect5.left - iAbs, rect5.top, iMax, iMax);
            }
            int i9 = rect.left;
            int i10 = rect.top;
            Rect rect6 = new Rect(i9, i10, rect.right + i9, rect.bottom + i10);
            this.mFinalRect = rect6;
            int i11 = previewSize.width;
            int i12 = rect6.left;
            int i13 = rect6.right;
            int i14 = ((i11 - i12) - i13) / 2;
            int i15 = previewSize.height;
            int i16 = rect6.top;
            int i17 = rect6.bottom;
            int i18 = ((i15 - i16) - i17) / 2;
            rect6.left = i12 + i14;
            rect6.right = i13 + i14;
            rect6.top = i16 + i18;
            rect6.bottom = i17 + i18;
            return rect;
        } catch (Exception unused) {
            return null;
        }
    }

    public Rect getScanRegion() {
        int i;
        int i2;
        Rect rect = this.mFinalRect;
        if (rect != null && (i = rect.left) > 0 && (i2 = rect.top) > 0 && rect.right > i && rect.bottom > i2) {
            return rect;
        }
        return null;
    }
}
