package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMGroupMemberRoleType {
    GROUP_MEMBER_ROLE_TYPE_UNKNOW(0),
    GROUP_MEMBER_ROLE_TYPE_OWNER(1),
    GROUP_MEMBER_ROLE_TYPE_ADMIN(2),
    GROUP_MEMBER_ROLE_TYPE_NORMAL(3),
    GROUP_MEMBER_ROLE_TYPE_CUSTOM(100);

    private static final Map<Integer, AIMGroupMemberRoleType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMGroupMemberRoleType aIMGroupMemberRoleType : EnumSet.allOf(AIMGroupMemberRoleType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMGroupMemberRoleType.value), aIMGroupMemberRoleType);
        }
    }

    public static AIMGroupMemberRoleType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMGroupMemberRoleType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
