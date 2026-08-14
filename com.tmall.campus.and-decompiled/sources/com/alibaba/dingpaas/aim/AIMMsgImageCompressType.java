package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMMsgImageCompressType {
    IMAGE_COMPRESS_TYPE_UNKNOWN(-1),
    IMAGE_COMPRESS_TYPE_COMPRESS(0),
    IMAGE_COMPRESS_TYPE_ORIGINAL(1);

    private static final Map<Integer, AIMMsgImageCompressType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMMsgImageCompressType aIMMsgImageCompressType : EnumSet.allOf(AIMMsgImageCompressType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMMsgImageCompressType.value), aIMMsgImageCompressType);
        }
    }

    public static AIMMsgImageCompressType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMMsgImageCompressType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
