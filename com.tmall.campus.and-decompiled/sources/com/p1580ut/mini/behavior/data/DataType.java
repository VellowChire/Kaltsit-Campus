package com.p1580ut.mini.behavior.data;

import android.text.TextUtils;
import com.anythink.core.common.p115b.C4541e;

/* JADX INFO: loaded from: classes8.dex */
public enum DataType {
    Begin("b"),
    Event(C4541e.f11120a);

    private final String value;

    DataType(String str) {
        this.value = str;
    }

    public static DataType getDataType(String str) {
        if (TextUtils.isEmpty(str)) {
            return Event;
        }
        for (DataType dataType : values()) {
            if (dataType.getValue().equals(str)) {
                return dataType;
            }
        }
        return Event;
    }

    public String getValue() {
        return this.value;
    }
}
