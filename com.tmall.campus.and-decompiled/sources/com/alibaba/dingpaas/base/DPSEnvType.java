package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSEnvType {
    ENV_TYPE_DAILY(0),
    ENV_TYPE_PRE_RELEASE(1),
    ENV_TYPE_ONLINE(2);

    private static final Map<Integer, DPSEnvType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSEnvType dPSEnvType : EnumSet.allOf(DPSEnvType.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSEnvType.value), dPSEnvType);
        }
    }

    public static DPSEnvType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSEnvType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
