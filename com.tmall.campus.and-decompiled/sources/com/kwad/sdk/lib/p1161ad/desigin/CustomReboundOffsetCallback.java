package com.kwad.sdk.lib.p1161ad.desigin;

import androidx.annotation.FloatRange;
import androidx.annotation.Keep;
import com.amap.api.maps.model.WeightedLatLng;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public interface CustomReboundOffsetCallback {
    public static final int REBOUND_TYPE_FLING = 2;
    public static final int REBOUND_TYPE_TOUCH = 1;

    void rebound(int i, @FloatRange(from = 0.0d, m28to = WeightedLatLng.DEFAULT_INTENSITY) float f, int i2);
}
