package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMFileAuthType {
    NO_AUTH(1),
    STRICT_AUTH(2);

    private static final Map<Integer, AIMFileAuthType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMFileAuthType aIMFileAuthType : EnumSet.allOf(AIMFileAuthType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMFileAuthType.value), aIMFileAuthType);
        }
    }

    public static AIMFileAuthType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMFileAuthType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
