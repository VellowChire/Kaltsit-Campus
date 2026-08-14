package com.byazt.p464jo;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.jo.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 467, 120})
public class C8545mj {
    /* JADX INFO: renamed from: vf */
    private static Object m39401vf(int i, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Integer.valueOf(i * number.intValue());
        }
        if (number instanceof Long) {
            return Long.valueOf(((long) i) * number.longValue());
        }
        if (number instanceof Float) {
            return Float.valueOf(i * number.floatValue());
        }
        if (number instanceof Double) {
            return Double.valueOf(((double) i) * number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    /* JADX INFO: renamed from: vf */
    private static Object m39402vf(long j, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Long.valueOf(j * ((long) number.intValue()));
        }
        if (number instanceof Long) {
            return Long.valueOf(j * number.longValue());
        }
        if (number instanceof Float) {
            return Float.valueOf(j * number.floatValue());
        }
        if (number instanceof Double) {
            return Double.valueOf(j * number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    /* JADX INFO: renamed from: vf */
    private static Object m39400vf(float f, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Float.valueOf(f * number.intValue());
        }
        if (number instanceof Long) {
            return Float.valueOf(f * number.longValue());
        }
        if (number instanceof Float) {
            return Float.valueOf(f * number.floatValue());
        }
        if (number instanceof Double) {
            return Double.valueOf(((double) f) * number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    /* JADX INFO: renamed from: vf */
    private static Object m39399vf(double d, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Double.valueOf(d * ((double) number.intValue()));
        }
        if (number instanceof Long) {
            return Double.valueOf(d * number.longValue());
        }
        if (number instanceof Float) {
            return Double.valueOf(d * ((double) number.floatValue()));
        }
        if (number instanceof Double) {
            return Double.valueOf(d * number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    /* JADX INFO: renamed from: vf */
    public static Object m39403vf(Number number, Number number2) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return m39401vf(number.intValue(), number2);
        }
        if (number instanceof Long) {
            return m39402vf(number.longValue(), number2);
        }
        if (number instanceof Float) {
            return m39400vf(number.floatValue(), number2);
        }
        if (number instanceof Double) {
            return m39399vf(number.doubleValue(), number2);
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }
}
