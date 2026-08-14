package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMGroupSilencedStatus {
    GROUP_SILENCE_STATUS_NORMAL(0),
    GROUP_SILENCE_STATUS_IN_WHITELIST(1),
    GROUP_SILENCE_STATUS_IN_BLACKLIST(2);

    private static final Map<Integer, AIMGroupSilencedStatus> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMGroupSilencedStatus aIMGroupSilencedStatus : EnumSet.allOf(AIMGroupSilencedStatus.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMGroupSilencedStatus.value), aIMGroupSilencedStatus);
        }
    }

    public static AIMGroupSilencedStatus forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMGroupSilencedStatus(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
