package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMMsgImageFileType {
    IMAGE_FILE_TYPE_UNKNOWN(-1),
    IMAGE_FILE_TYPE_WEBP(1),
    IMAGE_FILE_TYPE_PNG(2),
    IMAGE_FILE_TYPE_JPG(3),
    IMAGE_FILE_TYPE_GIF(4);

    private static final Map<Integer, AIMMsgImageFileType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMMsgImageFileType aIMMsgImageFileType : EnumSet.allOf(AIMMsgImageFileType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMMsgImageFileType.value), aIMMsgImageFileType);
        }
    }

    public static AIMMsgImageFileType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMMsgImageFileType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
