package com.google.zxing.qrcode.detector;

import com.google.zxing.ResultPoint;

/* JADX INFO: loaded from: classes4.dex */
public final class FinderPattern extends ResultPoint {
    public final int count;
    public final float estimatedModuleSize;

    public float getEstimatedModuleSize() {
        return this.estimatedModuleSize;
    }

    public int getCount() {
        return this.count;
    }
}
