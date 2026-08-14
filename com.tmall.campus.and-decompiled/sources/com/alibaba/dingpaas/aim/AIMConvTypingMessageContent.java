package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMConvTypingMessageContent {
    CONV_TYPING_MESSAGE_TYPE_UNKNOWN(0),
    CONV_TYPING_MESSAGE_TYPE_TEXT(1),
    CONV_TYPING_MESSAGE_TYPE_AUDIO(2);

    private static final Map<Integer, AIMConvTypingMessageContent> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMConvTypingMessageContent aIMConvTypingMessageContent : EnumSet.allOf(AIMConvTypingMessageContent.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMConvTypingMessageContent.value), aIMConvTypingMessageContent);
        }
    }

    public static AIMConvTypingMessageContent forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMConvTypingMessageContent(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
