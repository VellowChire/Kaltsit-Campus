package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMMsgSourceType {
    SOURCE_TYPE_UNKNOWN(-1),
    SOURCE_TYPE_SEND(0),
    SOURCE_TYPE_PULL_ONLINE(1),
    SOURCE_TYPE_RECV_ONLINE(2),
    SOURCE_TYPE_RECV_OFFLINE(3);

    private static final Map<Integer, AIMMsgSourceType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMMsgSourceType aIMMsgSourceType : EnumSet.allOf(AIMMsgSourceType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMMsgSourceType.value), aIMMsgSourceType);
        }
    }

    public static AIMMsgSourceType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMMsgSourceType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
