package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMMediaAuthScene {
    MAC_UNKNOWN(0),
    MAC_GROUP_AVATOR(1),
    MAC_MSG(2);

    private static final Map<Integer, AIMMediaAuthScene> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMMediaAuthScene aIMMediaAuthScene : EnumSet.allOf(AIMMediaAuthScene.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMMediaAuthScene.value), aIMMediaAuthScene);
        }
    }

    public static AIMMediaAuthScene forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMMediaAuthScene(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
