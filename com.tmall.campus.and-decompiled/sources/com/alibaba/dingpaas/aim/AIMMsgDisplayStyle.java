package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMMsgDisplayStyle {
    DISPLAY_STYLE_UNKNOWN(0),
    DISPLAY_STYLE_USER(1),
    DISPLAY_STYLE_SYSTEM(2);

    private static final Map<Integer, AIMMsgDisplayStyle> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMMsgDisplayStyle aIMMsgDisplayStyle : EnumSet.allOf(AIMMsgDisplayStyle.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMMsgDisplayStyle.value), aIMMsgDisplayStyle);
        }
    }

    public static AIMMsgDisplayStyle forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMMsgDisplayStyle(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
