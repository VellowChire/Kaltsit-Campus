package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMImageSizeType {
    IST_DEFAULT(-1),
    IST_ORIGIN(0),
    IST_FUZZY(1),
    IST_THUMB(2),
    IST_BIG(3),
    IST_120X120(100),
    IST_200X200(101),
    IST_1200X1200(102),
    IST_250X10000(103),
    IST_480X480(104),
    IST_640X640(105);

    private static final Map<Integer, AIMImageSizeType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMImageSizeType aIMImageSizeType : EnumSet.allOf(AIMImageSizeType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMImageSizeType.value), aIMImageSizeType);
        }
    }

    public static AIMImageSizeType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMImageSizeType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
