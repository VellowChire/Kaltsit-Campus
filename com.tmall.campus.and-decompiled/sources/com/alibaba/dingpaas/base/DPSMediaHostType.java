package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSMediaHostType {
    MEDIA_HOST_TYPE_CDN(0),
    MEDIA_HOST_TYPE_AUTH(1);

    private static final Map<Integer, DPSMediaHostType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSMediaHostType dPSMediaHostType : EnumSet.allOf(DPSMediaHostType.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSMediaHostType.value), dPSMediaHostType);
        }
    }

    public static DPSMediaHostType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSMediaHostType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
