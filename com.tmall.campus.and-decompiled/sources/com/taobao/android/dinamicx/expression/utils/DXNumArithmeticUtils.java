package com.taobao.android.dinamicx.expression.utils;

import com.taobao.android.dinamicx.expression.DXNumberUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXNumArithmeticUtils {
    public static long DEFAULT_VALUE = 0;
    public static final int TYPE_ADD = 1;
    public static final int TYPE_DIV = 4;
    public static final int TYPE_MOD = 5;
    public static final int TYPE_MUL = 3;
    public static final int TYPE_SUB = 2;

    public static Object evalWithArgs(Object[] objArr, int i) {
        double dDoubleValue;
        long jLongValue;
        if (objArr != null) {
            try {
                if (objArr.length != 0) {
                    int length = objArr.length;
                    boolean z = false;
                    long j = 0;
                    double d = 0.0d;
                    for (int i2 = 0; i2 < length; i2++) {
                        Object obj = objArr[i2];
                        if (obj instanceof String) {
                            String str = (String) obj;
                            if (!z && !DXNumberUtil.hasDigit(str)) {
                                jLongValue = DXNumberUtil.parseLong(str);
                                dDoubleValue = 0.0d;
                            }
                            dDoubleValue = DXNumberUtil.parseDouble(str);
                            jLongValue = 0;
                            z = true;
                        } else {
                            if (!z && !DXNumberUtil.isFloatPointNum(obj)) {
                                if ((obj instanceof Integer) || (obj instanceof Long)) {
                                    jLongValue = ((Number) obj).longValue();
                                } else {
                                    jLongValue = DEFAULT_VALUE;
                                }
                                dDoubleValue = 0.0d;
                            }
                            dDoubleValue = ((Number) obj).doubleValue();
                            jLongValue = 0;
                            z = true;
                        }
                        if (z) {
                            if (j != 0) {
                                d = j;
                                j = 0;
                            }
                            if (i2 == 0) {
                                d = dDoubleValue;
                            } else if (i == 1) {
                                d += dDoubleValue;
                            } else if (i == 2) {
                                d -= dDoubleValue;
                            } else if (i == 3) {
                                d *= dDoubleValue;
                            } else if (i == 4) {
                                if (dDoubleValue == 0.0d) {
                                    return Long.valueOf(DEFAULT_VALUE);
                                }
                                d /= dDoubleValue;
                            } else if (i == 5) {
                                if (dDoubleValue == 0.0d) {
                                    return Long.valueOf(DEFAULT_VALUE);
                                }
                                d %= dDoubleValue;
                            }
                        } else if (i2 == 0) {
                            j = jLongValue;
                        } else if (i == 1) {
                            j += jLongValue;
                        } else if (i == 2) {
                            j -= jLongValue;
                        } else if (i == 3) {
                            j *= jLongValue;
                        } else if (i == 4) {
                            if (jLongValue == 0) {
                                return Long.valueOf(DEFAULT_VALUE);
                            }
                            j /= jLongValue;
                        } else if (i == 5) {
                            if (jLongValue == 0) {
                                return Long.valueOf(DEFAULT_VALUE);
                            }
                            j %= jLongValue;
                        }
                        if (z && (d == Double.POSITIVE_INFINITY || d == Double.NEGATIVE_INFINITY || Double.NaN == d)) {
                            return Double.valueOf(0.0d);
                        }
                    }
                    if (z) {
                        return Double.valueOf(d);
                    }
                    return Long.valueOf(j);
                }
            } catch (Throwable unused) {
                return Long.valueOf(DEFAULT_VALUE);
            }
        }
        return Long.valueOf(DEFAULT_VALUE);
    }
}
