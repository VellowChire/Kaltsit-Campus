package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMConvTypingCommand {
    CONV_TYPING_COMMAND_UNKNOWN(-1),
    CONV_TYPING_COMMAND_TYPING(0),
    CONV_TYPING_COMMAND_CANCEL(1);

    private static final Map<Integer, AIMConvTypingCommand> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMConvTypingCommand aIMConvTypingCommand : EnumSet.allOf(AIMConvTypingCommand.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMConvTypingCommand.value), aIMConvTypingCommand);
        }
    }

    public static AIMConvTypingCommand forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMConvTypingCommand(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
