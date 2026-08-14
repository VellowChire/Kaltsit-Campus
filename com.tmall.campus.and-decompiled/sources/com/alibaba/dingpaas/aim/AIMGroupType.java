package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMGroupType {
    GROUP_TYPE_UNKNOW(-1),
    GROUP_TYPE_NORMAL(1),
    GROUP_TYPE_GIG(2);

    private static final Map<Integer, AIMGroupType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMGroupType aIMGroupType : EnumSet.allOf(AIMGroupType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMGroupType.value), aIMGroupType);
        }
    }

    public static AIMGroupType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMGroupType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
