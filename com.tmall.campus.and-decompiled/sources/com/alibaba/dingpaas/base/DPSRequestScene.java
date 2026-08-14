package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSRequestScene {
    SCENE_MAIN_ADDRESS(0),
    SCENE_BACKUP_ADDRESS(1);

    private static final Map<Integer, DPSRequestScene> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSRequestScene dPSRequestScene : EnumSet.allOf(DPSRequestScene.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSRequestScene.value), dPSRequestScene);
        }
    }

    public static DPSRequestScene forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSRequestScene(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
