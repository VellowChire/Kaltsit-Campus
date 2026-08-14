package com.alibaba.dingpaas.base;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum DPSBackupRequestRpc {
    SEND_BY_RECEIVERSCOPE(0),
    LIST_USER_MESSAGES(1),
    GET_BY_CIDS(2);

    private static final Map<Integer, DPSBackupRequestRpc> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (DPSBackupRequestRpc dPSBackupRequestRpc : EnumSet.allOf(DPSBackupRequestRpc.class)) {
            ValueToEnumMap.put(Integer.valueOf(dPSBackupRequestRpc.value), dPSBackupRequestRpc);
        }
    }

    public static DPSBackupRequestRpc forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    DPSBackupRequestRpc(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
