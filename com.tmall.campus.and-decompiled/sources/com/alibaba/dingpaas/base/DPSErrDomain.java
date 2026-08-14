package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSErrDomain {
    DPS_ERR_DOMAIN_CLIENT(0),
    DPS_ERR_DOMAIN_SERVER(1),
    DPS_ERR_EXTERNAL(2);

    private static final Map<Integer, DPSErrDomain> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSErrDomain dPSErrDomain : EnumSet.allOf(DPSErrDomain.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSErrDomain.value), dPSErrDomain);
        }
    }

    public static DPSErrDomain forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSErrDomain(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
