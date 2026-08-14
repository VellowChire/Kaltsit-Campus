package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMMsgUpdateMode {
    UPDATE_BIZ_TAG(0),
    UPDATE_BIZ_TEXT(1),
    UPDATE_ALL(2);

    private static final Map<Integer, AIMMsgUpdateMode> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMMsgUpdateMode aIMMsgUpdateMode : EnumSet.allOf(AIMMsgUpdateMode.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMMsgUpdateMode.value), aIMMsgUpdateMode);
        }
    }

    public static AIMMsgUpdateMode forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMMsgUpdateMode(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
