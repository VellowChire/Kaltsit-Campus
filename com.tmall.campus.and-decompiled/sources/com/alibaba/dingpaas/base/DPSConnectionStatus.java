package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSConnectionStatus {
    CS_UNCONNECTED(0),
    CS_CONNECTING(1),
    CS_CONNECTED(2),
    CS_AUTHING(3),
    CS_AUTHED(4);

    private static final Map<Integer, DPSConnectionStatus> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSConnectionStatus dPSConnectionStatus : EnumSet.allOf(DPSConnectionStatus.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSConnectionStatus.value), dPSConnectionStatus);
        }
    }

    public static DPSConnectionStatus forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSConnectionStatus(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
