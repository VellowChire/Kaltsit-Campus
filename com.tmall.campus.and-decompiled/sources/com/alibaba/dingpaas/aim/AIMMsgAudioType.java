package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMMsgAudioType {
    AUDIO_TYPE_UNKNOWN(-1),
    AUDIO_TYPE_OPUS(0),
    AUDIO_TYPE_OGG(1),
    AUDIO_TYPE_AMR(2);

    private static final Map<Integer, AIMMsgAudioType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMMsgAudioType aIMMsgAudioType : EnumSet.allOf(AIMMsgAudioType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMMsgAudioType.value), aIMMsgAudioType);
        }
    }

    public static AIMMsgAudioType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMMsgAudioType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
