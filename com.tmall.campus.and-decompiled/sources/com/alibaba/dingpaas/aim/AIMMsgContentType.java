package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMMsgContentType {
    CONTENT_TYPE_UNKNOW(-1),
    CONTENT_TYPE_TEXT(1),
    CONTENT_TYPE_IMAGE(2),
    CONTENT_TYPE_AUDIO(3),
    CONTENT_TYPE_VIDEO(4),
    CONTENT_TYPE_GEO(5),
    CONTENT_TYPE_STRUCT(6),
    CONTENT_TYPE_LINK(7),
    CONTENT_TYPE_AT(8),
    CONTENT_TYPE_FILE(9),
    CONTENT_TYPE_REPLY(10),
    CONTENT_TYPE_COMBINE_FORWARD(11),
    CONTENT_TYPE_CUSTOM(101);

    private static final Map<Integer, AIMMsgContentType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMMsgContentType aIMMsgContentType : EnumSet.allOf(AIMMsgContentType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMMsgContentType.value), aIMMsgContentType);
        }
    }

    public static AIMMsgContentType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMMsgContentType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
