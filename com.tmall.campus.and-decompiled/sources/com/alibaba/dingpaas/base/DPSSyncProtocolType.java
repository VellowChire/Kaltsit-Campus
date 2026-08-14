package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSSyncProtocolType {
    RELIABLE(0),
    UNRELIABLE(1);

    private static final Map<Integer, DPSSyncProtocolType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSSyncProtocolType dPSSyncProtocolType : EnumSet.allOf(DPSSyncProtocolType.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSSyncProtocolType.value), dPSSyncProtocolType);
        }
    }

    public static DPSSyncProtocolType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSSyncProtocolType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
