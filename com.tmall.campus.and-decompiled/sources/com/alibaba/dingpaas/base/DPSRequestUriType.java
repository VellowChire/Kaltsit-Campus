package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSRequestUriType {
    REQUEST_URI_UDP(0),
    REQUEST_URI_HTTP(1),
    REQUEST_URI_QUIC(2),
    REQUEST_URI_TLS(3),
    REQUEST_URI_LWS(4);

    private static final Map<Integer, DPSRequestUriType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSRequestUriType dPSRequestUriType : EnumSet.allOf(DPSRequestUriType.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSRequestUriType.value), dPSRequestUriType);
        }
    }

    public static DPSRequestUriType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSRequestUriType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
