package com.amap.api.maps.model;

import android.graphics.Bitmap;
import com.autonavi.p229ae.gmap.gloverlay.AVectorCrossAttr;

/* JADX INFO: loaded from: classes2.dex */
public class CrossOverlayOptions {

    /* JADX INFO: renamed from: a */
    AVectorCrossAttr f9228a = null;
    private Bitmap bitmapDescriptor = null;

    public AVectorCrossAttr getAttribute() {
        return this.f9228a;
    }

    public CrossOverlayOptions setAttribute(AVectorCrossAttr aVectorCrossAttr) {
        this.f9228a = aVectorCrossAttr;
        return this;
    }

    public CrossOverlayOptions setRes(Bitmap bitmap) {
        this.bitmapDescriptor = bitmap;
        return this;
    }

    public Bitmap getRes() {
        return this.bitmapDescriptor;
    }
}
