package com.p1580ut.mini.behavior.data;

import android.text.TextUtils;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes8.dex */
public enum LogicalType {
    AND(DinamicConstant.AND_PREFIX),
    OR(DinamicConstant.OR_PREFIX);

    private final String value;

    LogicalType(String str) {
        this.value = str;
    }

    public static LogicalType getLogicalType(String str) {
        if (TextUtils.isEmpty(str)) {
            return AND;
        }
        for (LogicalType logicalType : values()) {
            if (logicalType.getValue().equals(str)) {
                return logicalType;
            }
        }
        return AND;
    }

    public String getValue() {
        return this.value;
    }

    public static boolean isLogicalType(String str) {
        return AND.getValue().equals(str) || OR.getValue().equals(str);
    }
}
