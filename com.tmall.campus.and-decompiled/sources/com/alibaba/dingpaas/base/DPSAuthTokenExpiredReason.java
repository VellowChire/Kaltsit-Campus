package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSAuthTokenExpiredReason {
    UNKNOWN(0),
    NO_LOCAL_TOKEN(1),
    LOCAL_TOKEN_EXPIRED(2),
    UID_TOKEN_NOT_MATCH(3),
    EMPTY_REFRESH_TOKEN(4),
    REFRESH_TOKEN_FAILED(5),
    REFRESH_TOKEN_EXPIRED(6);

    private static final Map<Integer, DPSAuthTokenExpiredReason> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSAuthTokenExpiredReason dPSAuthTokenExpiredReason : EnumSet.allOf(DPSAuthTokenExpiredReason.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSAuthTokenExpiredReason.value), dPSAuthTokenExpiredReason);
        }
    }

    public static DPSAuthTokenExpiredReason forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSAuthTokenExpiredReason(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
