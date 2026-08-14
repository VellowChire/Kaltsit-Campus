package com.taobao.android.dinamicx_v4.animation.util;

import android.animation.TimeInterpolator;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;

/* JADX INFO: loaded from: classes6.dex */
public class DXEasingFactory {
    public static final String EASE_IN = "EaseIn";
    public static final String EASE_IN_OUT = "EaseInOut";
    public static final String EASE_OUT = "EaseOut";
    public static final String FAST_OUT_SLOW_IN_EASING = "FastOutSlowInEasing";
    public static final String LINEAR_EASING = "LinearEasing";

    public static TimeInterpolator fastOutSlowInEasing() {
        return new FastOutSlowInInterpolator();
    }

    public static TimeInterpolator linearEasing() {
        return new LinearInterpolator();
    }

    public static TimeInterpolator easeIn() {
        return cubicBezierEasing(0.42f, 0.0f, 1.0f, 1.0f);
    }

    public static TimeInterpolator easeOut() {
        return cubicBezierEasing(0.0f, 0.0f, 0.58f, 1.0f);
    }

    public static TimeInterpolator easeInOut() {
        return cubicBezierEasing(0.42f, 0.0f, 0.58f, 1.0f);
    }

    public static TimeInterpolator cubicBezierEasing(float f, float f2, float f3, float f4) {
        return PathInterpolatorCompat.create(f, f2, f3, f4);
    }

    public static TimeInterpolator defaultEasing() {
        return fastOutSlowInEasing();
    }

    @NonNull
    public static TimeInterpolator create(@Nullable Object obj) {
        if (obj instanceof String) {
            return createInterpolatorByName((String) obj);
        }
        if (obj instanceof TimeInterpolator) {
            return (TimeInterpolator) obj;
        }
        return defaultEasing();
    }

    @NonNull
    public static TimeInterpolator createInterpolatorByName(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return defaultEasing();
        }
        str.hashCode();
        switch (str) {
        }
        return defaultEasing();
    }
}
