package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSNetType {
    NT_NOT_REACHABLE(0),
    NT_WIFI(1),
    NT_WIRE(2),
    NT_2G(3),
    NT_3G(4),
    NT_4G(5),
    NT_5G(6),
    NT_OTHER(100);

    private static final Map<Integer, DPSNetType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSNetType dPSNetType : EnumSet.allOf(DPSNetType.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSNetType.value), dPSNetType);
        }
    }

    public static DPSNetType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSNetType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
