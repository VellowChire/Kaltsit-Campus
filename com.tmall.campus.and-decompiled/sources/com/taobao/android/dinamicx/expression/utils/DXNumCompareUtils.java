package com.taobao.android.dinamicx.expression.utils;

import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.DXNumberUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXNumCompareUtils {
    public static final Object DEFAULT_VALUE = null;
    public static final int TYPE_GREATER = 1;
    public static final int TYPE_GREATER_EQUAL = 3;
    public static final int TYPE_LESS = 2;
    public static final int TYPE_LESS_EQUAL = 4;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0066 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:3:0x0002, B:6:0x0008, B:8:0x0016, B:11:0x001b, B:13:0x0021, B:31:0x0062, B:33:0x0066, B:36:0x006b, B:39:0x0073, B:40:0x0074, B:69:0x00d1, B:74:0x00db, B:79:0x00e5, B:84:0x00ef, B:95:0x0104, B:100:0x010e, B:105:0x0118, B:110:0x0122, B:42:0x007c, B:44:0x0080, B:47:0x008b, B:48:0x0092, B:49:0x0099, B:51:0x009d, B:54:0x00a8, B:55:0x00a9, B:57:0x00b2, B:58:0x00b9, B:18:0x002e, B:20:0x0032, B:22:0x003b, B:24:0x0044, B:26:0x0048, B:28:0x0051, B:30:0x005b, B:112:0x0127), top: B:116:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:3:0x0002, B:6:0x0008, B:8:0x0016, B:11:0x001b, B:13:0x0021, B:31:0x0062, B:33:0x0066, B:36:0x006b, B:39:0x0073, B:40:0x0074, B:69:0x00d1, B:74:0x00db, B:79:0x00e5, B:84:0x00ef, B:95:0x0104, B:100:0x010e, B:105:0x0118, B:110:0x0122, B:42:0x007c, B:44:0x0080, B:47:0x008b, B:48:0x0092, B:49:0x0099, B:51:0x009d, B:54:0x00a8, B:55:0x00a9, B:57:0x00b2, B:58:0x00b9, B:18:0x002e, B:20:0x0032, B:22:0x003b, B:24:0x0044, B:26:0x0048, B:28:0x0051, B:30:0x005b, B:112:0x0127), top: B:116:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:3:0x0002, B:6:0x0008, B:8:0x0016, B:11:0x001b, B:13:0x0021, B:31:0x0062, B:33:0x0066, B:36:0x006b, B:39:0x0073, B:40:0x0074, B:69:0x00d1, B:74:0x00db, B:79:0x00e5, B:84:0x00ef, B:95:0x0104, B:100:0x010e, B:105:0x0118, B:110:0x0122, B:42:0x007c, B:44:0x0080, B:47:0x008b, B:48:0x0092, B:49:0x0099, B:51:0x009d, B:54:0x00a8, B:55:0x00a9, B:57:0x00b2, B:58:0x00b9, B:18:0x002e, B:20:0x0032, B:22:0x003b, B:24:0x0044, B:26:0x0048, B:28:0x0051, B:30:0x005b, B:112:0x0127), top: B:116:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object evalWithArgs(Object[] objArr, int i) {
        long jLongValue;
        boolean z;
        double d;
        double dDoubleValue;
        if (objArr != null) {
            try {
                if (objArr.length == 2) {
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    double dDoubleValue2 = 0.0d;
                    long jLongValue2 = 0;
                    if ((obj instanceof Integer) || (obj instanceof Long)) {
                        jLongValue = ((Number) obj).longValue();
                    } else {
                        if (DXNumberUtil.isFloatPointNum(obj)) {
                            dDoubleValue = ((Number) obj).doubleValue();
                        } else if ((obj instanceof String) && !DXNumberUtil.hasDigit((String) obj)) {
                            jLongValue = DXNumberUtil.parseLong((String) obj);
                        } else if ((obj instanceof String) && DXNumberUtil.hasDigit((String) obj)) {
                            dDoubleValue = DXNumberUtil.parseDouble((String) obj);
                        } else {
                            z = false;
                            d = 0.0d;
                            jLongValue = 0;
                            if (!(obj2 instanceof Integer) && !(obj2 instanceof Long)) {
                                if (DXNumberUtil.isFloatPointNum(obj2)) {
                                    if (!z) {
                                        d = jLongValue;
                                    }
                                    dDoubleValue2 = ((Number) obj2).doubleValue();
                                } else if (!(obj2 instanceof String) || DXNumberUtil.hasDigit((String) obj2)) {
                                    if ((obj2 instanceof String) && DXNumberUtil.hasDigit((String) obj2)) {
                                        if (!z) {
                                            d = jLongValue;
                                        }
                                        dDoubleValue2 = DXNumberUtil.parseDouble((String) obj2);
                                    }
                                } else if (!z) {
                                    jLongValue2 = DXNumberUtil.parseLong((String) obj2);
                                } else {
                                    dDoubleValue2 = DXNumberUtil.parseDouble((String) obj2);
                                }
                                z = true;
                            } else if (z) {
                                jLongValue2 = ((Number) obj2).longValue();
                            } else {
                                dDoubleValue2 = ((Number) obj2).doubleValue();
                            }
                            if (z) {
                                if (i == 1) {
                                    return Boolean.valueOf(d > dDoubleValue2);
                                }
                                if (i == 2) {
                                    return Boolean.valueOf(d < dDoubleValue2);
                                }
                                if (i == 3) {
                                    return Boolean.valueOf(d >= dDoubleValue2);
                                }
                                if (i == 4) {
                                    return Boolean.valueOf(d <= dDoubleValue2);
                                }
                            } else {
                                if (i == 1) {
                                    return Boolean.valueOf(jLongValue > jLongValue2);
                                }
                                if (i == 2) {
                                    return Boolean.valueOf(jLongValue < jLongValue2);
                                }
                                if (i == 3) {
                                    return Boolean.valueOf(jLongValue >= jLongValue2);
                                }
                                if (i == 4) {
                                    return Boolean.valueOf(jLongValue <= jLongValue2);
                                }
                            }
                            return DEFAULT_VALUE;
                        }
                        z = true;
                        d = dDoubleValue;
                        jLongValue = 0;
                        if (!(obj2 instanceof Integer)) {
                            if (z) {
                            }
                        }
                        if (z) {
                        }
                        return DEFAULT_VALUE;
                    }
                    z = false;
                    d = 0.0d;
                    if (!(obj2 instanceof Integer)) {
                    }
                    if (z) {
                    }
                    return DEFAULT_VALUE;
                }
            } catch (Throwable th) {
                DXExceptionUtil.printStack(th);
                return DEFAULT_VALUE;
            }
        }
        return DEFAULT_VALUE;
    }
}
