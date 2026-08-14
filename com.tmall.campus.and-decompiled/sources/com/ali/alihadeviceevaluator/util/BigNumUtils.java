package com.ali.alihadeviceevaluator.util;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public class BigNumUtils {
    public static double div(double d, double d2, int i) {
        return new BigDecimal(Double.toString(d)).divide(new BigDecimal(Double.toString(d2)), i, 1).doubleValue();
    }

    public static float div(float f, float f2, int i) {
        return new BigDecimal(Float.toString(f)).divide(new BigDecimal(Float.toString(f2)), i, 1).floatValue();
    }
}
