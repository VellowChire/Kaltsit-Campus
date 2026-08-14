package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMMsgStructElementType {
    ELEMENT_TYPE_UNKNOWN(0),
    ELEMENT_TYPE_TEXT(1),
    ELEMENT_TYPE_UID(2),
    ELEMENT_TYPE_AT(3);

    private static final Map<Integer, AIMMsgStructElementType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMMsgStructElementType aIMMsgStructElementType : EnumSet.allOf(AIMMsgStructElementType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMMsgStructElementType.value), aIMMsgStructElementType);
        }
    }

    public static AIMMsgStructElementType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMMsgStructElementType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
