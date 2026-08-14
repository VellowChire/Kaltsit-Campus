package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSRpcDataType {
    DT_MSGPACK(0),
    DT_JSON(1);

    private static final Map<Integer, DPSRpcDataType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSRpcDataType dPSRpcDataType : EnumSet.allOf(DPSRpcDataType.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSRpcDataType.value), dPSRpcDataType);
        }
    }

    public static DPSRpcDataType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSRpcDataType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
