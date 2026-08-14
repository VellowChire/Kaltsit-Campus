package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSConnectionType {
    CONNECTION_TYPE_ACCS(0),
    CONNECTION_TYPE_BIFROST(1),
    CONNECTION_TYPE_DINGTALK_FILE(2);

    private static final Map<Integer, DPSConnectionType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSConnectionType dPSConnectionType : EnumSet.allOf(DPSConnectionType.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSConnectionType.value), dPSConnectionType);
        }
    }

    public static DPSConnectionType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSConnectionType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
