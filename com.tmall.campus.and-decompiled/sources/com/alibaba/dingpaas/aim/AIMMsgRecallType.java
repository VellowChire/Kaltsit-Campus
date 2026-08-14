package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMMsgRecallType {
    RECALL_TYPE_UNKNOWN(-1),
    RECALL_TYPE_SENDER(0),
    RECALL_TYPE_GROUP_OWNER(1),
    RECALL_TYPE_SYSTEM(2),
    RECALL_TYPE_SECURITY(3),
    RECALL_TYPE_CUSTOM(101);

    private static final Map<Integer, AIMMsgRecallType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMMsgRecallType aIMMsgRecallType : EnumSet.allOf(AIMMsgRecallType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMMsgRecallType.value), aIMMsgRecallType);
        }
    }

    public static AIMMsgRecallType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMMsgRecallType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
