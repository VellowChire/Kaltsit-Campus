package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.amap.api.maps.model.WeightedLatLng;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;

/* JADX INFO: loaded from: classes4.dex */
abstract class DrawingDelegate<S extends BaseProgressIndicatorSpec> {
    protected DrawableWithAnimatedVisibilityChange drawable;
    S spec;

    public abstract void adjustCanvas(@NonNull Canvas canvas, @FloatRange(from = 0.0d, m28to = WeightedLatLng.DEFAULT_INTENSITY) float f);

    public abstract void fillIndicator(@NonNull Canvas canvas, @NonNull Paint paint, @FloatRange(from = 0.0d, m28to = WeightedLatLng.DEFAULT_INTENSITY) float f, @FloatRange(from = 0.0d, m28to = WeightedLatLng.DEFAULT_INTENSITY) float f2, @ColorInt int i);

    public abstract void fillTrack(@NonNull Canvas canvas, @NonNull Paint paint);

    public abstract int getPreferredHeight();

    public abstract int getPreferredWidth();

    public DrawingDelegate(S s) {
        this.spec = s;
    }

    public void registerDrawable(@NonNull DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange) {
        this.drawable = drawableWithAnimatedVisibilityChange;
    }

    public void validateSpecAndAdjustCanvas(@NonNull Canvas canvas, @FloatRange(from = 0.0d, m28to = WeightedLatLng.DEFAULT_INTENSITY) float f) {
        this.spec.validateSpec();
        adjustCanvas(canvas, f);
    }
}
