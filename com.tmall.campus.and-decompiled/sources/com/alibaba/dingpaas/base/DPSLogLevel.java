package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSLogLevel {
    DPS_LOG_LEVEL_DEBUG(0),
    DPS_LOG_LEVEL_INFO(1),
    DPS_LOG_LEVEL_WARNING(2),
    DPS_LOG_LEVEL_ERROR(3),
    DPS_LOG_LEVEL_FATAL(4);

    private static final Map<Integer, DPSLogLevel> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSLogLevel dPSLogLevel : EnumSet.allOf(DPSLogLevel.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSLogLevel.value), dPSLogLevel);
        }
    }

    public static DPSLogLevel forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSLogLevel(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
