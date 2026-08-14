package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMConvStatus {
    CONV_STATUS_UNKNOW(-1),
    CONV_STATUS_HIDE(0),
    CONV_STATUS_NORMAL(1),
    CONV_STATUS_OFFLINE(2),
    CONV_STATUS_KICKED(3),
    CONV_STATUS_DISMISSED(4);

    private static final Map<Integer, AIMConvStatus> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMConvStatus aIMConvStatus : EnumSet.allOf(AIMConvStatus.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMConvStatus.value), aIMConvStatus);
        }
    }

    public static AIMConvStatus forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMConvStatus(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
