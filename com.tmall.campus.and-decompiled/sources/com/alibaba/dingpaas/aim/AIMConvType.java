package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMConvType {
    CONV_TYPE_UNKNOW(-1),
    CONV_TYPE_SINGLE(1),
    CONV_TYPE_GROUP(2);

    private static final Map<Integer, AIMConvType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMConvType aIMConvType : EnumSet.allOf(AIMConvType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMConvType.value), aIMConvType);
        }
    }

    public static AIMConvType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMConvType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
